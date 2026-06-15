/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.util;

import org.apiguardian.api.API;
import org.junit.platform.commons.JUnitException;

@API(status=API.Status.DEPRECATED, since="1.5")
@Deprecated
public class PreconditionViolationException
extends JUnitException {
    private static final long serialVersionUID = 1L;

    public PreconditionViolationException(String message) {
        super(message);
    }

    public PreconditionViolationException(String message, Throwable cause) {
        super(message, cause);
    }
}

