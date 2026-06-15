/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.logging;

import java.util.function.Supplier;
import org.apiguardian.api.API;

@API(status=API.Status.INTERNAL, since="1.0")
public interface Logger {
    public void error(Supplier<String> var1);

    public void error(Throwable var1, Supplier<String> var2);

    public void warn(Supplier<String> var1);

    public void warn(Throwable var1, Supplier<String> var2);

    public void info(Supplier<String> var1);

    public void info(Throwable var1, Supplier<String> var2);

    public void config(Supplier<String> var1);

    public void config(Throwable var1, Supplier<String> var2);

    public void debug(Supplier<String> var1);

    public void debug(Throwable var1, Supplier<String> var2);

    public void trace(Supplier<String> var1);

    public void trace(Throwable var1, Supplier<String> var2);
}

