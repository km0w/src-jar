/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.descriptor;

import java.lang.reflect.Method;
import java.util.Objects;
import org.apiguardian.api.API;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.util.ClassUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ReflectionUtils;
import org.junit.platform.commons.util.StringUtils;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.TestSource;

@API(status=API.Status.STABLE, since="1.0")
public class MethodSource
implements TestSource {
    private static final long serialVersionUID = 1L;
    private final String className;
    private final String methodName;
    private final String methodParameterTypes;
    private Class<?> javaClass;
    private transient Method javaMethod;

    public static MethodSource from(String className, String methodName) {
        return new MethodSource(className, methodName);
    }

    public static MethodSource from(String className, String methodName, String methodParameterTypes) {
        return new MethodSource(className, methodName, methodParameterTypes);
    }

    @API(status=API.Status.STABLE, since="1.5")
    public static MethodSource from(String className, String methodName, Class<?> ... methodParameterTypes) {
        return new MethodSource(className, methodName, ClassUtils.nullSafeToString(methodParameterTypes));
    }

    public static MethodSource from(Method testMethod) {
        return new MethodSource(testMethod);
    }

    @API(status=API.Status.STABLE, since="1.3")
    public static MethodSource from(Class<?> testClass, Method testMethod) {
        return new MethodSource(testClass, testMethod);
    }

    private MethodSource(String className, String methodName) {
        this(className, methodName, null);
    }

    private MethodSource(String className, String methodName, String methodParameterTypes) {
        Preconditions.notBlank(className, "Class name must not be null or blank");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        this.className = className;
        this.methodName = methodName;
        this.methodParameterTypes = methodParameterTypes;
    }

    private MethodSource(Method testMethod) {
        this(Preconditions.notNull(testMethod, "Method must not be null").getDeclaringClass(), testMethod);
    }

    private MethodSource(Class<?> testClass, Method testMethod) {
        Preconditions.notNull(testClass, "Class must not be null");
        Preconditions.notNull(testMethod, "Method must not be null");
        this.className = testClass.getName();
        this.methodName = testMethod.getName();
        this.methodParameterTypes = ClassUtils.nullSafeToString(testMethod.getParameterTypes());
        this.javaClass = testClass;
        this.javaMethod = testMethod;
    }

    public String getClassName() {
        return this.className;
    }

    public final String getMethodName() {
        return this.methodName;
    }

    public final String getMethodParameterTypes() {
        return this.methodParameterTypes;
    }

    @API(status=API.Status.STABLE, since="1.7")
    public final Class<?> getJavaClass() {
        this.lazyLoadJavaClass();
        return this.javaClass;
    }

    @API(status=API.Status.STABLE, since="1.7")
    public final Method getJavaMethod() {
        this.lazyLoadJavaMethod();
        return this.javaMethod;
    }

    private void lazyLoadJavaClass() {
        if (this.javaClass == null) {
            this.javaClass = ReflectionUtils.tryToLoadClass(this.className).getOrThrow(cause -> new PreconditionViolationException("Could not load class with name: " + this.className, (Throwable)cause));
        }
    }

    private void lazyLoadJavaMethod() {
        this.lazyLoadJavaClass();
        if (this.javaMethod == null) {
            this.javaMethod = StringUtils.isNotBlank(this.methodParameterTypes) ? ReflectionUtils.findMethod(this.javaClass, this.methodName, this.methodParameterTypes).orElseThrow(() -> new PreconditionViolationException(String.format("Could not find method with name [%s] and parameter types [%s] in class [%s].", this.methodName, this.methodParameterTypes, this.javaClass.getName()))) : ReflectionUtils.findMethod(this.javaClass, this.methodName, new Class[0]).orElseThrow(() -> new PreconditionViolationException(String.format("Could not find method with name [%s] in class [%s].", this.methodName, this.javaClass.getName())));
        }
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        MethodSource that = (MethodSource)o;
        return Objects.equals(this.className, that.className) && Objects.equals(this.methodName, that.methodName) && Objects.equals(this.methodParameterTypes, that.methodParameterTypes);
    }

    public int hashCode() {
        return Objects.hash(this.className, this.methodName, this.methodParameterTypes);
    }

    public String toString() {
        return new ToStringBuilder(this).append("className", this.className).append("methodName", this.methodName).append("methodParameterTypes", this.methodParameterTypes).toString();
    }
}

