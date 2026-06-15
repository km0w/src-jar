/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.provider;

import java.lang.annotation.Annotation;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.ArgumentsProvider;
import org.junit.jupiter.params.support.AnnotationConsumer;
import org.junit.platform.commons.util.Preconditions;

@API(status=API.Status.EXPERIMENTAL, since="5.10")
public abstract class AnnotationBasedArgumentsProvider<A extends Annotation>
implements ArgumentsProvider,
AnnotationConsumer<A> {
    private A annotation;

    @Override
    public final void accept(A annotation) {
        Preconditions.notNull(annotation, "annotation must not be null");
        this.annotation = annotation;
    }

    @Override
    public final Stream<? extends Arguments> provideArguments(ExtensionContext context) {
        return this.provideArguments(context, this.annotation);
    }

    protected abstract Stream<? extends Arguments> provideArguments(ExtensionContext var1, A var2);
}

