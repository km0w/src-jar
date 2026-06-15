/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.commons.support;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.function.Try;
import org.junit.platform.commons.support.HierarchyTraversalMode;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ReflectionUtils;

@API(status=API.Status.MAINTAINED, since="1.0")
public final class ReflectionSupport {
    private ReflectionSupport() {
    }

    @API(status=API.Status.DEPRECATED, since="1.4")
    @Deprecated
    public static Optional<Class<?>> loadClass(String name) {
        return ReflectionUtils.loadClass(name);
    }

    @API(status=API.Status.MAINTAINED, since="1.4")
    public static Try<Class<?>> tryToLoadClass(String name) {
        return ReflectionUtils.tryToLoadClass(name);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static Try<Class<?>> tryToLoadClass(String name, ClassLoader classLoader) {
        return ReflectionUtils.tryToLoadClass(name, classLoader);
    }

    public static List<Class<?>> findAllClassesInClasspathRoot(URI root, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        return ReflectionUtils.findAllClassesInClasspathRoot(root, classFilter, classNameFilter);
    }

    @API(status=API.Status.MAINTAINED, since="1.10")
    public static Stream<Class<?>> streamAllClassesInClasspathRoot(URI root, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        return ReflectionUtils.streamAllClassesInClasspathRoot(root, classFilter, classNameFilter);
    }

    public static List<Class<?>> findAllClassesInPackage(String basePackageName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        return ReflectionUtils.findAllClassesInPackage(basePackageName, classFilter, classNameFilter);
    }

    @API(status=API.Status.MAINTAINED, since="1.10")
    public static Stream<Class<?>> streamAllClassesInPackage(String basePackageName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        return ReflectionUtils.streamAllClassesInPackage(basePackageName, classFilter, classNameFilter);
    }

    public static List<Class<?>> findAllClassesInModule(String moduleName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        return ReflectionUtils.findAllClassesInModule(moduleName, classFilter, classNameFilter);
    }

    @API(status=API.Status.MAINTAINED, since="1.10")
    public static Stream<Class<?>> streamAllClassesInModule(String moduleName, Predicate<Class<?>> classFilter, Predicate<String> classNameFilter) {
        return ReflectionUtils.streamAllClassesInModule(moduleName, classFilter, classNameFilter);
    }

    public static <T> T newInstance(Class<T> clazz, Object ... args2) {
        return ReflectionUtils.newInstance(clazz, args2);
    }

    public static Object invokeMethod(Method method, Object target, Object ... args2) {
        return ReflectionUtils.invokeMethod(method, target, args2);
    }

    @API(status=API.Status.MAINTAINED, since="1.4")
    public static List<Field> findFields(Class<?> clazz, Predicate<Field> predicate, HierarchyTraversalMode traversalMode) {
        Preconditions.notNull(traversalMode, "HierarchyTraversalMode must not be null");
        return ReflectionUtils.findFields(clazz, predicate, ReflectionUtils.HierarchyTraversalMode.valueOf(traversalMode.name()));
    }

    @API(status=API.Status.MAINTAINED, since="1.10")
    public static Stream<Field> streamFields(Class<?> clazz, Predicate<Field> predicate, HierarchyTraversalMode traversalMode) {
        Preconditions.notNull(traversalMode, "HierarchyTraversalMode must not be null");
        return ReflectionUtils.streamFields(clazz, predicate, ReflectionUtils.HierarchyTraversalMode.valueOf(traversalMode.name()));
    }

    @API(status=API.Status.MAINTAINED, since="1.4")
    public static Try<Object> tryToReadFieldValue(Field field, Object instance) {
        return ReflectionUtils.tryToReadFieldValue(field, instance);
    }

    public static Optional<Method> findMethod(Class<?> clazz, String methodName, String parameterTypeNames) {
        return ReflectionUtils.findMethod(clazz, methodName, parameterTypeNames);
    }

    public static Optional<Method> findMethod(Class<?> clazz, String methodName, Class<?> ... parameterTypes) {
        return ReflectionUtils.findMethod(clazz, methodName, parameterTypes);
    }

    public static List<Method> findMethods(Class<?> clazz, Predicate<Method> predicate, HierarchyTraversalMode traversalMode) {
        Preconditions.notNull(traversalMode, "HierarchyTraversalMode must not be null");
        return ReflectionUtils.findMethods(clazz, predicate, ReflectionUtils.HierarchyTraversalMode.valueOf(traversalMode.name()));
    }

    @API(status=API.Status.MAINTAINED, since="1.10")
    public static Stream<Method> streamMethods(Class<?> clazz, Predicate<Method> predicate, HierarchyTraversalMode traversalMode) {
        Preconditions.notNull(traversalMode, "HierarchyTraversalMode must not be null");
        return ReflectionUtils.streamMethods(clazz, predicate, ReflectionUtils.HierarchyTraversalMode.valueOf(traversalMode.name()));
    }

    public static List<Class<?>> findNestedClasses(Class<?> clazz, Predicate<Class<?>> predicate) throws JUnitException {
        return ReflectionUtils.findNestedClasses(clazz, predicate);
    }

    @API(status=API.Status.MAINTAINED, since="1.10")
    public static Stream<Class<?>> streamNestedClasses(Class<?> clazz, Predicate<Class<?>> predicate) throws JUnitException {
        return ReflectionUtils.streamNestedClasses(clazz, predicate);
    }
}

