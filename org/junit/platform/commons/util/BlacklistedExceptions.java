/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.util;

import org.apiguardian.api.API;
import org.junit.platform.commons.util.UnrecoverableExceptions;

@Deprecated
@API(status=API.Status.DEPRECATED, since="1.7")
public final class BlacklistedExceptions {
    private BlacklistedExceptions() {
    }

    @Deprecated
    public static void rethrowIfBlacklisted(Throwable exception) {
        UnrecoverableExceptions.rethrowIfUnrecoverable(exception);
    }
}

