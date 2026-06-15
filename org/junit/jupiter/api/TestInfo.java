/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import java.lang.reflect.Method;
import java.util.Optional;
import java.util.Set;
import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="5.0")
public interface TestInfo {
    public String getDisplayName();

    public Set<String> getTags();

    public Optional<Class<?>> getTestClass();

    public Optional<Method> getTestMethod();
}

