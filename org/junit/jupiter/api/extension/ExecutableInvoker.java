/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.apiguardian.api.API;

@API(status=API.Status.EXPERIMENTAL, since="5.9")
public interface ExecutableInvoker {
    default public Object invoke(Method method) {
        return this.invoke(method, null);
    }

    public Object invoke(Method var1, Object var2);

    default public <T> T invoke(Constructor<T> constructor) {
        return this.invoke(constructor, null);
    }

    public <T> T invoke(Constructor<T> var1, Object var2);
}

