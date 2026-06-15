/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.converter;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.params.converter.ArgumentConversionException;

@API(status=API.Status.STABLE, since="5.7")
public interface ArgumentConverter {
    public Object convert(Object var1, ParameterContext var2) throws ArgumentConversionException;
}

