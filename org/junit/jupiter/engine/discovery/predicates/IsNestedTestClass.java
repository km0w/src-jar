/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.discovery.predicates;

import java.util.function.Predicate;
import org.apiguardian.api.API;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.engine.discovery.predicates.IsInnerClass;
import org.junit.platform.commons.util.AnnotationUtils;

@API(status=API.Status.INTERNAL, since="5.0")
public class IsNestedTestClass
implements Predicate<Class<?>> {
    private static final IsInnerClass isInnerClass = new IsInnerClass();

    @Override
    public boolean test(Class<?> candidate) {
        if (!isInnerClass.test(candidate)) {
            return false;
        }
        return AnnotationUtils.isAnnotated(candidate, Nested.class);
    }
}

