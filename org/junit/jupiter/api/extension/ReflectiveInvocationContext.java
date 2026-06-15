/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.lang.reflect.Executable;
import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="5.10")
public interface ReflectiveInvocationContext<T extends Executable> {
    public Class<?> getTargetClass();

    public T getExecutable();

    public List<Object> getArguments();

    public Optional<Object> getTarget();
}

