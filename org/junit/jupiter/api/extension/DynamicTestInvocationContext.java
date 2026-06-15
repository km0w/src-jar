/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import org.apiguardian.api.API;
import org.junit.jupiter.api.function.Executable;

@API(status=API.Status.EXPERIMENTAL, since="5.8")
public interface DynamicTestInvocationContext {
    public Executable getExecutable();
}

