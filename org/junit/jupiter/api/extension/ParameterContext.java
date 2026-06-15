/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Executable;
import java.lang.reflect.Parameter;
import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.AnnotatedElementContext;

@API(status=API.Status.STABLE, since="5.0")
public interface ParameterContext
extends AnnotatedElementContext {
    public Parameter getParameter();

    public int getIndex();

    default public Executable getDeclaringExecutable() {
        return this.getParameter().getDeclaringExecutable();
    }

    public Optional<Object> getTarget();

    @Override
    @API(status=API.Status.EXPERIMENTAL, since="5.10")
    default public AnnotatedElement getAnnotatedElement() {
        return this.getParameter();
    }

    @Override
    @API(status=API.Status.STABLE, since="5.10")
    default public boolean isAnnotated(Class<? extends Annotation> annotationType) {
        return AnnotatedElementContext.super.isAnnotated(annotationType);
    }

    @Override
    @API(status=API.Status.STABLE, since="5.10")
    default public <A extends Annotation> Optional<A> findAnnotation(Class<A> annotationType) {
        return AnnotatedElementContext.super.findAnnotation(annotationType);
    }

    @Override
    @API(status=API.Status.STABLE, since="5.10")
    default public <A extends Annotation> List<A> findRepeatableAnnotations(Class<A> annotationType) {
        return AnnotatedElementContext.super.findRepeatableAnnotations(annotationType);
    }
}

