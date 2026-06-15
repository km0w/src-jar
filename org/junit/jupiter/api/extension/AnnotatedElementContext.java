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
import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;
import org.junit.platform.commons.support.AnnotationSupport;

@API(status=API.Status.EXPERIMENTAL, since="5.10")
public interface AnnotatedElementContext {
    public AnnotatedElement getAnnotatedElement();

    default public boolean isAnnotated(Class<? extends Annotation> annotationType) {
        return AnnotationSupport.isAnnotated(this.getAnnotatedElement(), annotationType);
    }

    default public <A extends Annotation> Optional<A> findAnnotation(Class<A> annotationType) {
        return AnnotationSupport.findAnnotation(this.getAnnotatedElement(), annotationType);
    }

    default public <A extends Annotation> List<A> findRepeatableAnnotations(Class<A> annotationType) {
        return AnnotationSupport.findRepeatableAnnotations(this.getAnnotatedElement(), annotationType);
    }
}

