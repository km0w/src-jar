/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons;

import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="1.5")
public class JUnitException
extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public JUnitException(String message) {
        super(message);
    }

    public JUnitException(String message, Throwable cause) {
        super(message, cause);
    }
}

