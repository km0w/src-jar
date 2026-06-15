/*
 * Decompiled with CFR 0.152.
 */
package org.junit.platform.engine.support.hierarchical;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.UnrecoverableExceptions;
import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.hierarchical.EngineExecutionContext;
import org.junit.platform.engine.support.hierarchical.ExclusiveResource;
import org.junit.platform.engine.support.hierarchical.HierarchicalTestExecutorService;
import org.junit.platform.engine.support.hierarchical.Node;
import org.junit.platform.engine.support.hierarchical.NodeTestTaskContext;
import org.junit.platform.engine.support.hierarchical.NodeUtils;
import org.junit.platform.engine.support.hierarchical.ResourceLock;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;

class NodeTestTask<C extends EngineExecutionContext>
implements HierarchicalTestExecutorService.TestTask {
    private static final Logger logger = LoggerFactory.getLogger(NodeTestTask.class);
    private static final Runnable NOOP = () -> {};
    private final NodeTestTaskContext taskContext;
    private final TestDescriptor testDescriptor;
    private final Node<C> node;
    private final Runnable finalizer;
    private C parentContext;
    private C context;
    private Node.SkipResult skipResult;
    private boolean started;
    private ThrowableCollector throwableCollector;

    NodeTestTask(NodeTestTaskContext taskContext, TestDescriptor testDescriptor) {
        this(taskContext, testDescriptor, NOOP);
    }

    NodeTestTask(NodeTestTaskContext taskContext, TestDescriptor testDescriptor, Runnable finalizer) {
        this.taskContext = taskContext;
        this.testDescriptor = testDescriptor;
        this.node = NodeUtils.asNode(testDescriptor);
        this.finalizer = finalizer;
    }

    @Override
    public ResourceLock getResourceLock() {
        return this.taskContext.getExecutionAdvisor().getResourceLock(this.testDescriptor);
    }

    @Override
    public Node.ExecutionMode getExecutionMode() {
        return this.taskContext.getExecutionAdvisor().getForcedExecutionMode(this.testDescriptor).orElse(this.node.getExecutionMode());
    }

    void setParentContext(C parentContext) {
        this.parentContext = parentContext;
    }

    @Override
    public void execute() {
        try {
            this.throwableCollector = this.taskContext.getThrowableCollectorFactory().create();
            this.prepare();
            if (this.throwableCollector.isEmpty()) {
                this.checkWhetherSkipped();
            }
            if (this.throwableCollector.isEmpty() && !this.skipResult.isSkipped()) {
                this.executeRecursively();
            }
            if (this.context != null) {
                this.cleanUp();
            }
            this.reportCompletion();
        }
        finally {
            if (Thread.interrupted()) {
                logger.debug(() -> String.format("Execution of TestDescriptor with display name [%s] and unique ID [%s] failed to clear the 'interrupted status' flag for the current thread. JUnit has cleared the flag, but you may wish to investigate why the flag was not cleared by user code.", this.testDescriptor.getDisplayName(), this.testDescriptor.getUniqueId()));
            }
            this.finalizer.run();
        }
        this.context = null;
    }

    private void prepare() {
        this.throwableCollector.execute(() -> {
            this.context = this.node.prepare(this.parentContext);
        });
        this.parentContext = null;
    }

    private void checkWhetherSkipped() {
        this.throwableCollector.execute(() -> {
            this.skipResult = this.node.shouldBeSkipped(this.context);
        });
    }

    private void executeRecursively() {
        this.taskContext.getListener().executionStarted(this.testDescriptor);
        this.started = true;
        this.throwableCollector.execute(() -> this.node.around((EngineExecutionContext)this.context, ctx -> {
            this.context = ctx;
            this.throwableCollector.execute(() -> {
                List children2 = this.testDescriptor.getChildren().stream().map(descriptor -> new NodeTestTask<C>(this.taskContext, (TestDescriptor)descriptor)).collect(Collectors.toCollection(ArrayList::new));
                this.context = this.node.before(this.context);
                DefaultDynamicTestExecutor dynamicTestExecutor = new DefaultDynamicTestExecutor();
                this.context = this.node.execute(this.context, dynamicTestExecutor);
                if (!children2.isEmpty()) {
                    children2.forEach(child -> child.setParentContext(this.context));
                    this.taskContext.getExecutorService().invokeAll(children2);
                }
                this.throwableCollector.execute(dynamicTestExecutor::awaitFinished);
            });
            this.throwableCollector.execute(() -> this.node.after(this.context));
        }));
    }

    private void cleanUp() {
        this.throwableCollector.execute(() -> this.node.cleanUp(this.context));
    }

    private void reportCompletion() {
        if (this.throwableCollector.isEmpty() && this.skipResult.isSkipped()) {
            try {
                this.node.nodeSkipped(this.context, this.testDescriptor, this.skipResult);
            }
            catch (Throwable throwable) {
                UnrecoverableExceptions.rethrowIfUnrecoverable(throwable);
                logger.debug(throwable, () -> String.format("Failed to invoke nodeSkipped() on Node %s", this.testDescriptor.getUniqueId()));
            }
            this.taskContext.getListener().executionSkipped(this.testDescriptor, this.skipResult.getReason().orElse("<unknown>"));
            return;
        }
        if (!this.started) {
            this.taskContext.getListener().executionStarted(this.testDescriptor);
        }
        try {
            this.node.nodeFinished(this.context, this.testDescriptor, this.throwableCollector.toTestExecutionResult());
        }
        catch (Throwable throwable) {
            UnrecoverableExceptions.rethrowIfUnrecoverable(throwable);
            logger.debug(throwable, () -> String.format("Failed to invoke nodeFinished() on Node %s", this.testDescriptor.getUniqueId()));
        }
        this.taskContext.getListener().executionFinished(this.testDescriptor, this.throwableCollector.toTestExecutionResult());
        this.throwableCollector = null;
    }

    private class DefaultDynamicTestExecutor
    implements Node.DynamicTestExecutor {
        private final Map<UniqueId, DynamicTaskState> unfinishedTasks = new ConcurrentHashMap<UniqueId, DynamicTaskState>();

        private DefaultDynamicTestExecutor() {
        }

        @Override
        public void execute(TestDescriptor testDescriptor) {
            this.execute(testDescriptor, NodeTestTask.this.taskContext.getListener());
        }

        @Override
        public Future<?> execute(TestDescriptor testDescriptor, EngineExecutionListener executionListener) {
            Preconditions.notNull(testDescriptor, "testDescriptor must not be null");
            Preconditions.notNull(executionListener, "executionListener must not be null");
            executionListener.dynamicTestRegistered(testDescriptor);
            Set<ExclusiveResource> exclusiveResources = NodeUtils.asNode(testDescriptor).getExclusiveResources();
            if (!exclusiveResources.isEmpty()) {
                executionListener.executionStarted(testDescriptor);
                String message = "Dynamic test descriptors must not declare exclusive resources: " + exclusiveResources;
                executionListener.executionFinished(testDescriptor, TestExecutionResult.failed(new JUnitException(message)));
                return CompletableFuture.completedFuture(null);
            }
            UniqueId uniqueId = testDescriptor.getUniqueId();
            NodeTestTask<EngineExecutionContext> nodeTestTask = new NodeTestTask<EngineExecutionContext>(NodeTestTask.this.taskContext.withListener(executionListener), testDescriptor, () -> this.unfinishedTasks.remove(uniqueId));
            nodeTestTask.setParentContext(NodeTestTask.this.context);
            this.unfinishedTasks.put(uniqueId, DynamicTaskState.unscheduled());
            Future<Void> future = NodeTestTask.this.taskContext.getExecutorService().submit(nodeTestTask);
            this.unfinishedTasks.computeIfPresent(uniqueId, (__, state) -> DynamicTaskState.scheduled(future));
            return future;
        }

        @Override
        public void awaitFinished() throws InterruptedException {
            for (DynamicTaskState state : this.unfinishedTasks.values()) {
                try {
                    state.awaitFinished();
                }
                catch (CancellationException cancellationException) {
                }
                catch (ExecutionException e2) {
                    ExceptionUtils.throwAsUncheckedException(e2.getCause());
                }
            }
        }
    }

    @FunctionalInterface
    private static interface DynamicTaskState {
        public static final DynamicTaskState UNSCHEDULED = () -> {};

        public static DynamicTaskState unscheduled() {
            return UNSCHEDULED;
        }

        public static DynamicTaskState scheduled(Future<Void> future) {
            return future::get;
        }

        public void awaitFinished() throws CancellationException, ExecutionException, InterruptedException;
    }
}

