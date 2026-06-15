/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.util;

import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ReflectionUtils;

@API(status=API.Status.INTERNAL, since="1.6")
public final class RuntimeUtils {
    private RuntimeUtils() {
    }

    public static boolean isDebugMode() {
        return RuntimeUtils.getInputArguments().map(args2 -> args2.stream().anyMatch(arg -> arg.startsWith("-agentlib:jdwp") || arg.startsWith("-Xrunjdwp"))).orElse(false);
    }

    static Optional<List<String>> getInputArguments() {
        Optional<Class<?>> managementFactoryClass = ReflectionUtils.tryToLoadClass("java.lang.management.ManagementFactory").toOptional();
        if (!managementFactoryClass.isPresent()) {
            return Optional.empty();
        }
        try {
            Object bean = managementFactoryClass.get().getMethod("getRuntimeMXBean", new Class[0]).invoke(null, new Object[0]);
            Class<?> mx = ReflectionUtils.tryToLoadClass("java.lang.management.RuntimeMXBean").get();
            List args2 = (List)mx.getMethod("getInputArguments", new Class[0]).invoke(bean, new Object[0]);
            return Optional.of(args2);
        }
        catch (Exception e2) {
            return Optional.empty();
        }
    }
}

