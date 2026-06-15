/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.parallel;

import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="5.10")
public class Resources {
    public static final String SYSTEM_PROPERTIES = "java.lang.System.properties";
    public static final String SYSTEM_OUT = "java.lang.System.out";
    public static final String SYSTEM_ERR = "java.lang.System.err";
    @API(status=API.Status.STABLE, since="5.10")
    public static final String LOCALE = "java.util.Locale.default";
    @API(status=API.Status.STABLE, since="5.10")
    public static final String TIME_ZONE = "java.util.TimeZone.default";
    @API(status=API.Status.STABLE, since="5.10")
    public static final String GLOBAL = "org.junit.platform.engine.support.hierarchical.ExclusiveResource.GLOBAL_KEY";

    private Resources() {
    }
}

