/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.extension;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.platform.commons.util.ToStringBuilder;

class DefaultRepetitionInfo
implements RepetitionInfo {
    final int currentRepetition;
    final int totalRepetitions;
    final AtomicInteger failureCount;
    final int failureThreshold;

    DefaultRepetitionInfo(int currentRepetition, int totalRepetitions, AtomicInteger failureCount, int failureThreshold) {
        this.currentRepetition = currentRepetition;
        this.totalRepetitions = totalRepetitions;
        this.failureCount = failureCount;
        this.failureThreshold = failureThreshold;
    }

    @Override
    public int getCurrentRepetition() {
        return this.currentRepetition;
    }

    @Override
    public int getTotalRepetitions() {
        return this.totalRepetitions;
    }

    @Override
    public int getFailureCount() {
        return this.failureCount.get();
    }

    @Override
    public int getFailureThreshold() {
        return this.failureThreshold;
    }

    public String toString() {
        return new ToStringBuilder(this).append("currentRepetition", this.currentRepetition).append("totalRepetitions", this.totalRepetitions).append("failureCount", this.failureCount).append("failureThreshold", this.failureThreshold).toString();
    }
}

