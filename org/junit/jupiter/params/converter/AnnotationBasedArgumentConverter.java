/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.converter;

import java.lang.annotation.Annotation;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.params.converter.ArgumentConversionException;
import org.junit.jupiter.params.converter.ArgumentConverter;
import org.junit.jupiter.params.support.AnnotationConsumer;
import org.junit.platform.commons.util.Preconditions;

@API(status=API.Status.EXPERIMENTAL, since="5.10")
public abstract class AnnotationBasedArgumentConverter<A extends Annotation>
implements ArgumentConverter,
AnnotationConsumer<A> {
    private A annotation;

    @Override
    public final void accept(A annotation) {
        Preconditions.notNull(annotation, "annotation must not be null");
        this.annotation = annotation;
    }

    @Override
    public final Object convert(Object source2, ParameterContext context) throws ArgumentConversionException {
        return this.convert(source2, context.getParameter().getType(), this.annotation);
    }

    protected abstract Object convert(Object var1, Class<?> var2, A var3) throws ArgumentConversionException;
}

