/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.io;

import org.apiguardian.api.API;

@API(status=API.Status.EXPERIMENTAL, since="5.9")
public enum CleanupMode {
    DEFAULT,
    ALWAYS,
    ON_SUCCESS,
    NEVER;

}

