/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.hierarchical;

import java.util.concurrent.ForkJoinPool;
import java.util.function.Predicate;
import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="1.10")
public interface ParallelExecutionConfiguration {
    public int getParallelism();

    public int getMinimumRunnable();

    public int getMaxPoolSize();

    public int getCorePoolSize();

    public int getKeepAliveSeconds();

    @API(status=API.Status.EXPERIMENTAL, since="1.9")
    default public Predicate<? super ForkJoinPool> getSaturatePredicate() {
        return null;
    }
}

