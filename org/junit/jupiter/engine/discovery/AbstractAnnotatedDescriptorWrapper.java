/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.discovery;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.util.List;
import java.util.Optional;
import org.junit.platform.commons.util.AnnotationUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.engine.TestDescriptor;

abstract class AbstractAnnotatedDescriptorWrapper<E extends AnnotatedElement> {
    private final TestDescriptor testDescriptor;
    private final E annotatedElement;

    AbstractAnnotatedDescriptorWrapper(TestDescriptor testDescriptor, E annotatedElement) {
        this.testDescriptor = testDescriptor;
        this.annotatedElement = annotatedElement;
    }

    E getAnnotatedElement() {
        return this.annotatedElement;
    }

    TestDescriptor getTestDescriptor() {
        return this.testDescriptor;
    }

    public final String getDisplayName() {
        return this.testDescriptor.getDisplayName();
    }

    public final boolean isAnnotated(Class<? extends Annotation> annotationType) {
        Preconditions.notNull(annotationType, "annotationType must not be null");
        return AnnotationUtils.isAnnotated(this.getAnnotatedElement(), annotationType);
    }

    public final <A extends Annotation> Optional<A> findAnnotation(Class<A> annotationType) {
        Preconditions.notNull(annotationType, "annotationType must not be null");
        return AnnotationUtils.findAnnotation(this.getAnnotatedElement(), annotationType);
    }

    public final <A extends Annotation> List<A> findRepeatableAnnotations(Class<A> annotationType) {
        Preconditions.notNull(annotationType, "annotationType must not be null");
        return AnnotationUtils.findRepeatableAnnotations(this.getAnnotatedElement(), annotationType);
    }
}

