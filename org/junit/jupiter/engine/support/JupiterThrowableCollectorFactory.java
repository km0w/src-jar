/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.support;

import org.apiguardian.api.API;
import org.junit.jupiter.engine.support.OpenTest4JAndJUnit4AwareThrowableCollector;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;

@API(status=API.Status.INTERNAL, since="5.4")
public class JupiterThrowableCollectorFactory {
    public static ThrowableCollector createThrowableCollector() {
        return new OpenTest4JAndJUnit4AwareThrowableCollector();
    }
}

