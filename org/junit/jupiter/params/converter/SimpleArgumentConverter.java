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
import org.junit.jupiter.params.converter.ArgumentConverter;

@API(status=API.Status.STABLE, since="5.7")
public abstract class SimpleArgumentConverter
implements ArgumentConverter {
    @Override
    public final Object convert(Object source2, ParameterContext context) throws ArgumentConversionException {
        return this.convert(source2, context.getParameter().getType());
    }

    protected abstract Object convert(Object var1, Class<?> var2) throws ArgumentConversionException;
}

