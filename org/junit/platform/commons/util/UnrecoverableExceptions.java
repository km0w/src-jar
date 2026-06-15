/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.util;

import org.apiguardian.api.API;
import org.junit.platform.commons.util.ExceptionUtils;

@API(status=API.Status.INTERNAL, since="1.7")
public final class UnrecoverableExceptions {
    private UnrecoverableExceptions() {
    }

    public static void rethrowIfUnrecoverable(Throwable exception) {
        if (exception instanceof OutOfMemoryError) {
            ExceptionUtils.throwAsUncheckedException(exception);
        }
    }
}

