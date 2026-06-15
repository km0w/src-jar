/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.hierarchical;

import java.util.List;
import java.util.concurrent.Future;
import org.apiguardian.api.API;
import org.junit.platform.engine.support.hierarchical.Node;
import org.junit.platform.engine.support.hierarchical.ResourceLock;

@API(status=API.Status.STABLE, since="1.10")
public interface HierarchicalTestExecutorService
extends AutoCloseable {
    public Future<Void> submit(TestTask var1);

    public void invokeAll(List<? extends TestTask> var1);

    @Override
    public void close();

    public static interface TestTask {
        public Node.ExecutionMode getExecutionMode();

        public ResourceLock getResourceLock();

        public void execute();
    }
}

