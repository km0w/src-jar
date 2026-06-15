/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.provider;

import org.apiguardian.api.API;
import org.junit.platform.commons.util.Preconditions;

@API(status=API.Status.STABLE, since="5.7")
public interface Arguments {
    public Object[] get();

    public static Arguments of(Object ... arguments) {
        Preconditions.notNull(arguments, "argument array must not be null");
        return () -> arguments;
    }

    public static Arguments arguments(Object ... arguments) {
        return Arguments.of(arguments);
    }
}

