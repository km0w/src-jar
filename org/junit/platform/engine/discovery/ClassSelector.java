/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.discovery;

import java.util.Objects;
import org.apiguardian.api.API;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.function.Try;
import org.junit.platform.commons.util.ReflectionUtils;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.DiscoverySelector;

@API(status=API.Status.STABLE, since="1.0")
public class ClassSelector
implements DiscoverySelector {
    private final ClassLoader classLoader;
    private final String className;
    private Class<?> javaClass;

    ClassSelector(ClassLoader classLoader, String className) {
        this.className = className;
        this.classLoader = classLoader;
    }

    ClassSelector(Class<?> javaClass) {
        this.className = javaClass.getName();
        this.classLoader = javaClass.getClassLoader();
        this.javaClass = javaClass;
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public ClassLoader getClassLoader() {
        return this.classLoader;
    }

    public String getClassName() {
        return this.className;
    }

    public Class<?> getJavaClass() {
        if (this.javaClass == null) {
            Try<Class<?>> tryToLoadClass = this.classLoader == null ? ReflectionUtils.tryToLoadClass(this.className) : ReflectionUtils.tryToLoadClass(this.className, this.classLoader);
            this.javaClass = tryToLoadClass.getOrThrow(cause -> new PreconditionViolationException("Could not load class with name: " + this.className, (Throwable)cause));
        }
        return this.javaClass;
    }

    @API(status=API.Status.STABLE, since="1.3")
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        ClassSelector that = (ClassSelector)o;
        return Objects.equals(this.className, that.className);
    }

    @API(status=API.Status.STABLE, since="1.3")
    public int hashCode() {
        return this.className.hashCode();
    }

    public String toString() {
        return new ToStringBuilder(this).append("className", this.className).append("classLoader", this.classLoader).toString();
    }
}

