/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.util.Optional;
import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="5.7")
public interface TestInstanceFactoryContext {
    public Class<?> getTestClass();

    public Optional<Object> getOuterInstance();
}

