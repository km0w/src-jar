/*
 * Decompiled with CFR 0.152.
 */
package org.junit.platform.engine.support.hierarchical;

import org.junit.platform.engine.EngineExecutionListener;
import org.junit.platform.engine.support.hierarchical.HierarchicalTestExecutorService;
import org.junit.platform.engine.support.hierarchical.NodeExecutionAdvisor;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;

class NodeTestTaskContext {
    private final EngineExecutionListener listener;
    private final HierarchicalTestExecutorService executorService;
    private final ThrowableCollector.Factory throwableCollectorFactory;
    private final NodeExecutionAdvisor executionAdvisor;

    public NodeTestTaskContext(EngineExecutionListener listener, HierarchicalTestExecutorService executorService, ThrowableCollector.Factory throwableCollectorFactory, NodeExecutionAdvisor executionAdvisor) {
        this.listener = listener;
        this.executorService = executorService;
        this.throwableCollectorFactory = throwableCollectorFactory;
        this.executionAdvisor = executionAdvisor;
    }

    NodeTestTaskContext withListener(EngineExecutionListener listener) {
        if (this.listener == listener) {
            return this;
        }
        return new NodeTestTaskContext(listener, this.executorService, this.throwableCollectorFactory, this.executionAdvisor);
    }

    EngineExecutionListener getListener() {
        return this.listener;
    }

    HierarchicalTestExecutorService getExecutorService() {
        return this.executorService;
    }

    ThrowableCollector.Factory getThrowableCollectorFactory() {
        return this.throwableCollectorFactory;
    }

    NodeExecutionAdvisor getExecutionAdvisor() {
        return this.executionAdvisor;
    }
}

