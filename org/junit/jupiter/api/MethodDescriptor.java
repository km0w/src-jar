/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="5.7")
public interface MethodDescriptor {
    public Method getMethod();

    @API(status=API.Status.STABLE, since="5.10")
    public String getDisplayName();

    public boolean isAnnotated(Class<? extends Annotation> var1);

    public <A extends Annotation> Optional<A> findAnnotation(Class<A> var1);

    public <A extends Annotation> List<A> findRepeatableAnnotations(Class<A> var1);
}

