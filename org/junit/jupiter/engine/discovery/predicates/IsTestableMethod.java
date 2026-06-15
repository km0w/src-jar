/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.discovery.predicates;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import org.junit.platform.commons.util.AnnotationUtils;
import org.junit.platform.commons.util.ReflectionUtils;

abstract class IsTestableMethod
implements Predicate<Method> {
    private final Class<? extends Annotation> annotationType;
    private final boolean mustReturnVoid;

    IsTestableMethod(Class<? extends Annotation> annotationType, boolean mustReturnVoid) {
        this.annotationType = annotationType;
        this.mustReturnVoid = mustReturnVoid;
    }

    @Override
    public boolean test(Method candidate) {
        if (ReflectionUtils.isStatic(candidate)) {
            return false;
        }
        if (ReflectionUtils.isPrivate(candidate)) {
            return false;
        }
        if (ReflectionUtils.isAbstract(candidate)) {
            return false;
        }
        if (ReflectionUtils.returnsVoid(candidate) != this.mustReturnVoid) {
            return false;
        }
        return AnnotationUtils.isAnnotated(candidate, this.annotationType);
    }
}

