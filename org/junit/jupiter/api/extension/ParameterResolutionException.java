/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import org.apiguardian.api.API;
import org.junit.platform.commons.JUnitException;

@API(status=API.Status.STABLE, since="5.0")
public class ParameterResolutionException
extends JUnitException {
    private static final long serialVersionUID = 1L;

    public ParameterResolutionException(String message) {
        super(message);
    }

    public ParameterResolutionException(String message, Throwable cause) {
        super(message, cause);
    }
}

