/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="5.0")
public interface RepetitionInfo {
    public int getCurrentRepetition();

    public int getTotalRepetitions();

    @API(status=API.Status.EXPERIMENTAL, since="5.10")
    public int getFailureCount();

    @API(status=API.Status.EXPERIMENTAL, since="5.10")
    public int getFailureThreshold();
}

