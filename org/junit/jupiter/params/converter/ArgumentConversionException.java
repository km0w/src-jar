/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.converter;

import org.apiguardian.api.API;
import org.junit.platform.commons.JUnitException;

@API(status=API.Status.STABLE, since="5.7")
public class ArgumentConversionException
extends JUnitException {
    private static final long serialVersionUID = 1L;

    public ArgumentConversionException(String message) {
        super(message);
    }

    public ArgumentConversionException(String message, Throwable cause) {
        super(message, cause);
    }
}

