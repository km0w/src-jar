/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.hierarchical;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import org.apiguardian.api.API;
import org.junit.platform.engine.support.hierarchical.HierarchicalTestExecutorService;

@API(status=API.Status.STABLE, since="1.10")
public class SameThreadHierarchicalTestExecutorService
implements HierarchicalTestExecutorService {
    @Override
    public Future<Void> submit(HierarchicalTestExecutorService.TestTask testTask) {
        testTask.execute();
        return CompletableFuture.completedFuture(null);
    }

    @Override
    public void invokeAll(List<? extends HierarchicalTestExecutorService.TestTask> tasks) {
        tasks.forEach(HierarchicalTestExecutorService.TestTask::execute);
    }

    @Override
    public void close() {
    }
}

