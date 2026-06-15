/*
 * Decompiled with CFR 0.152.
 */
package org.junit.platform.engine.support.hierarchical;

import java.util.concurrent.ForkJoinPool;
import java.util.function.Predicate;
import org.junit.platform.engine.support.hierarchical.ParallelExecutionConfiguration;

class DefaultParallelExecutionConfiguration
implements ParallelExecutionConfiguration {
    private final int parallelism;
    private final int minimumRunnable;
    private final int maxPoolSize;
    private final int corePoolSize;
    private final int keepAliveSeconds;
    private final Predicate<? super ForkJoinPool> saturate;

    DefaultParallelExecutionConfiguration(int parallelism, int minimumRunnable, int maxPoolSize, int corePoolSize, int keepAliveSeconds, Predicate<? super ForkJoinPool> saturate) {
        this.parallelism = parallelism;
        this.minimumRunnable = minimumRunnable;
        this.maxPoolSize = maxPoolSize;
        this.corePoolSize = corePoolSize;
        this.keepAliveSeconds = keepAliveSeconds;
        this.saturate = saturate;
    }

    @Override
    public int getParallelism() {
        return this.parallelism;
    }

    @Override
    public int getMinimumRunnable() {
        return this.minimumRunnable;
    }

    @Override
    public int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    @Override
    public int getCorePoolSize() {
        return this.corePoolSize;
    }

    @Override
    public int getKeepAliveSeconds() {
        return this.keepAliveSeconds;
    }

    @Override
    public Predicate<? super ForkJoinPool> getSaturatePredicate() {
        return this.saturate;
    }
}

