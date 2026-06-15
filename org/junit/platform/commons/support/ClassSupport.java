/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.support;

import java.util.function.Function;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ClassUtils;

@API(status=API.Status.MAINTAINED, since="1.1")
public final class ClassSupport {
    private ClassSupport() {
    }

    public static String nullSafeToString(Class<?> ... classes) {
        return ClassUtils.nullSafeToString(classes);
    }

    public static String nullSafeToString(Function<? super Class<?>, ? extends String> mapper, Class<?> ... classes) {
        return ClassUtils.nullSafeToString(mapper, classes);
    }
}

