/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.function;

import org.apiguardian.api.API;

@FunctionalInterface
@API(status=API.Status.STABLE, since="5.0")
public interface ThrowingConsumer<T> {
    public void accept(T var1) throws Throwable;
}

