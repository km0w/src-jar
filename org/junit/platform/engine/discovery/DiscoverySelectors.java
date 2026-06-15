/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.discovery;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import org.apiguardian.api.API;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.util.CollectionUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ReflectionUtils;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.discovery.ClassSelector;
import org.junit.platform.engine.discovery.ClasspathResourceSelector;
import org.junit.platform.engine.discovery.ClasspathRootSelector;
import org.junit.platform.engine.discovery.DirectorySelector;
import org.junit.platform.engine.discovery.FilePosition;
import org.junit.platform.engine.discovery.FileSelector;
import org.junit.platform.engine.discovery.IterationSelector;
import org.junit.platform.engine.discovery.MethodSelector;
import org.junit.platform.engine.discovery.ModuleSelector;
import org.junit.platform.engine.discovery.NestedClassSelector;
import org.junit.platform.engine.discovery.NestedMethodSelector;
import org.junit.platform.engine.discovery.PackageSelector;
import org.junit.platform.engine.discovery.UniqueIdSelector;
import org.junit.platform.engine.discovery.UriSelector;

@API(status=API.Status.STABLE, since="1.0")
public final class DiscoverySelectors {
    private DiscoverySelectors() {
    }

    public static UriSelector selectUri(String uri) {
        Preconditions.notBlank(uri, "URI must not be null or blank");
        try {
            return new UriSelector(new URI(uri));
        }
        catch (URISyntaxException ex) {
            throw new PreconditionViolationException("Failed to create a java.net.URI from: " + uri, ex);
        }
    }

    public static UriSelector selectUri(URI uri) {
        Preconditions.notNull(uri, "URI must not be null");
        return new UriSelector(uri);
    }

    public static FileSelector selectFile(String path) {
        return DiscoverySelectors.selectFile(path, null);
    }

    public static FileSelector selectFile(File file) {
        return DiscoverySelectors.selectFile(file, null);
    }

    public static FileSelector selectFile(String path, FilePosition position) {
        Preconditions.notBlank(path, "File path must not be null or blank");
        return new FileSelector(path, position);
    }

    public static FileSelector selectFile(File file, FilePosition position) {
        Preconditions.notNull(file, "File must not be null");
        Preconditions.condition(file.isFile(), () -> String.format("The supplied java.io.File [%s] must represent an existing file", file));
        try {
            return new FileSelector(file.getCanonicalPath(), position);
        }
        catch (IOException ex) {
            throw new PreconditionViolationException("Failed to retrieve canonical path for file: " + file, ex);
        }
    }

    public static DirectorySelector selectDirectory(String path) {
        Preconditions.notBlank(path, "Directory path must not be null or blank");
        return new DirectorySelector(path);
    }

    public static DirectorySelector selectDirectory(File directory) {
        Preconditions.notNull(directory, "Directory must not be null");
        Preconditions.condition(directory.isDirectory(), () -> String.format("The supplied java.io.File [%s] must represent an existing directory", directory));
        try {
            return new DirectorySelector(directory.getCanonicalPath());
        }
        catch (IOException ex) {
            throw new PreconditionViolationException("Failed to retrieve canonical path for directory: " + directory, ex);
        }
    }

    public static List<ClasspathRootSelector> selectClasspathRoots(Set<Path> classpathRoots) {
        Preconditions.notNull(classpathRoots, "classpathRoots must not be null");
        return classpathRoots.stream().filter(x$0 -> Files.exists(x$0, new LinkOption[0])).map(Path::toUri).map(ClasspathRootSelector::new).collect(CollectionUtils.toUnmodifiableList());
    }

    public static ClasspathResourceSelector selectClasspathResource(String classpathResourceName) {
        return DiscoverySelectors.selectClasspathResource(classpathResourceName, null);
    }

    public static ClasspathResourceSelector selectClasspathResource(String classpathResourceName, FilePosition position) {
        Preconditions.notBlank(classpathResourceName, "Classpath resource name must not be null or blank");
        return new ClasspathResourceSelector(classpathResourceName, position);
    }

    @API(status=API.Status.STABLE, since="1.10")
    public static ModuleSelector selectModule(String moduleName) {
        Preconditions.notBlank(moduleName, "Module name must not be null or blank");
        return new ModuleSelector(moduleName.trim());
    }

    @API(status=API.Status.STABLE, since="1.10")
    public static List<ModuleSelector> selectModules(Set<String> moduleNames) {
        Preconditions.notNull(moduleNames, "Module names must not be null");
        Preconditions.containsNoNullElements(moduleNames, "Individual module name must not be null");
        return moduleNames.stream().map(DiscoverySelectors::selectModule).collect(CollectionUtils.toUnmodifiableList());
    }

    public static PackageSelector selectPackage(String packageName) {
        Preconditions.notNull(packageName, "Package name must not be null");
        Preconditions.condition(packageName.isEmpty() || !packageName.trim().isEmpty(), "Package name must not contain only whitespace");
        return new PackageSelector(packageName.trim());
    }

    public static ClassSelector selectClass(Class<?> clazz) {
        Preconditions.notNull(clazz, "Class must not be null");
        return new ClassSelector(clazz);
    }

    public static ClassSelector selectClass(String className) {
        return DiscoverySelectors.selectClass(null, className);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static ClassSelector selectClass(ClassLoader classLoader, String className) {
        Preconditions.notBlank(className, "Class name must not be null or blank");
        return new ClassSelector(classLoader, className);
    }

    public static MethodSelector selectMethod(String fullyQualifiedMethodName) throws PreconditionViolationException {
        return DiscoverySelectors.selectMethod((ClassLoader)null, fullyQualifiedMethodName);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static MethodSelector selectMethod(ClassLoader classLoader, String fullyQualifiedMethodName) throws PreconditionViolationException {
        String[] methodParts = ReflectionUtils.parseFullyQualifiedMethodName(fullyQualifiedMethodName);
        return DiscoverySelectors.selectMethod(classLoader, methodParts[0], methodParts[1], methodParts[2]);
    }

    public static MethodSelector selectMethod(String className, String methodName) {
        return DiscoverySelectors.selectMethod((ClassLoader)null, className, methodName);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static MethodSelector selectMethod(ClassLoader classLoader, String className, String methodName) {
        return DiscoverySelectors.selectMethod(classLoader, className, methodName, "");
    }

    public static MethodSelector selectMethod(String className, String methodName, String parameterTypeNames) {
        return DiscoverySelectors.selectMethod((ClassLoader)null, className, methodName, parameterTypeNames);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static MethodSelector selectMethod(ClassLoader classLoader, String className, String methodName, String parameterTypeNames) {
        Preconditions.notBlank(className, "Class name must not be null or blank");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypeNames, "Parameter type names must not be null");
        return new MethodSelector(classLoader, className, methodName, parameterTypeNames.trim());
    }

    public static MethodSelector selectMethod(Class<?> javaClass, String methodName) {
        return DiscoverySelectors.selectMethod(javaClass, methodName, "");
    }

    public static MethodSelector selectMethod(Class<?> javaClass, String methodName, String parameterTypeNames) {
        Preconditions.notNull(javaClass, "Class must not be null");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypeNames, "Parameter type names must not be null");
        return new MethodSelector(javaClass, methodName, parameterTypeNames.trim());
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static MethodSelector selectMethod(String className, String methodName, Class<?> ... parameterTypes) {
        Preconditions.notBlank(className, "Class name must not be null or blank");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypes, "Parameter types array must not be null");
        Preconditions.containsNoNullElements(parameterTypes, "Parameter types array must not contain null elements");
        return new MethodSelector((ClassLoader)null, className, methodName, parameterTypes);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static MethodSelector selectMethod(Class<?> javaClass, String methodName, Class<?> ... parameterTypes) {
        Preconditions.notNull(javaClass, "Class must not be null");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypes, "Parameter types array must not be null");
        Preconditions.containsNoNullElements(parameterTypes, "Parameter types array must not contain null elements");
        return new MethodSelector(javaClass, methodName, parameterTypes);
    }

    public static MethodSelector selectMethod(Class<?> javaClass, Method method) {
        Preconditions.notNull(javaClass, "Class must not be null");
        Preconditions.notNull(method, "Method must not be null");
        return new MethodSelector(javaClass, method);
    }

    @API(status=API.Status.STABLE, since="1.6")
    public static NestedClassSelector selectNestedClass(List<Class<?>> enclosingClasses, Class<?> nestedClass) {
        Preconditions.notEmpty(enclosingClasses, "Enclosing classes must not be null or empty");
        Preconditions.notNull(nestedClass, "Nested class must not be null");
        return new NestedClassSelector(enclosingClasses, nestedClass);
    }

    @API(status=API.Status.STABLE, since="1.6")
    public static NestedClassSelector selectNestedClass(List<String> enclosingClassNames, String nestedClassName) {
        return DiscoverySelectors.selectNestedClass(null, enclosingClassNames, nestedClassName);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static NestedClassSelector selectNestedClass(ClassLoader classLoader, List<String> enclosingClassNames, String nestedClassName) {
        Preconditions.notEmpty(enclosingClassNames, "Enclosing class names must not be null or empty");
        Preconditions.notBlank(nestedClassName, "Nested class name must not be null or blank");
        return new NestedClassSelector(classLoader, enclosingClassNames, nestedClassName);
    }

    @API(status=API.Status.STABLE, since="1.6")
    public static NestedMethodSelector selectNestedMethod(List<String> enclosingClassNames, String nestedClassName, String methodName) {
        return DiscoverySelectors.selectNestedMethod((ClassLoader)null, enclosingClassNames, nestedClassName, methodName);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static NestedMethodSelector selectNestedMethod(ClassLoader classLoader, List<String> enclosingClassNames, String nestedClassName, String methodName) throws PreconditionViolationException {
        Preconditions.notEmpty(enclosingClassNames, "Enclosing class names must not be null or empty");
        Preconditions.notBlank(nestedClassName, "Nested class name must not be null or blank");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        return new NestedMethodSelector(classLoader, enclosingClassNames, nestedClassName, methodName, "");
    }

    @API(status=API.Status.STABLE, since="1.6")
    public static NestedMethodSelector selectNestedMethod(List<String> enclosingClassNames, String nestedClassName, String methodName, String parameterTypeNames) {
        return DiscoverySelectors.selectNestedMethod((ClassLoader)null, enclosingClassNames, nestedClassName, methodName, parameterTypeNames);
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static NestedMethodSelector selectNestedMethod(ClassLoader classLoader, List<String> enclosingClassNames, String nestedClassName, String methodName, String parameterTypeNames) {
        Preconditions.notEmpty(enclosingClassNames, "Enclosing class names must not be null or empty");
        Preconditions.notBlank(nestedClassName, "Nested class name must not be null or blank");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypeNames, "Parameter types must not be null");
        return new NestedMethodSelector(classLoader, enclosingClassNames, nestedClassName, methodName, parameterTypeNames.trim());
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static NestedMethodSelector selectNestedMethod(List<String> enclosingClassNames, String nestedClassName, String methodName, Class<?> ... parameterTypes) {
        Preconditions.notEmpty(enclosingClassNames, "Enclosing class names must not be null or empty");
        Preconditions.notBlank(nestedClassName, "Nested class name must not be null or blank");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypes, "Parameter types array must not be null");
        Preconditions.containsNoNullElements(parameterTypes, "Parameter types array must not contain null elements");
        return new NestedMethodSelector((ClassLoader)null, enclosingClassNames, nestedClassName, methodName, parameterTypes);
    }

    @API(status=API.Status.STABLE, since="1.6")
    public static NestedMethodSelector selectNestedMethod(List<Class<?>> enclosingClasses, Class<?> nestedClass, String methodName) {
        return DiscoverySelectors.selectNestedMethod(enclosingClasses, nestedClass, methodName, "");
    }

    @API(status=API.Status.STABLE, since="1.6")
    public static NestedMethodSelector selectNestedMethod(List<Class<?>> enclosingClasses, Class<?> nestedClass, String methodName, String parameterTypeNames) {
        Preconditions.notEmpty(enclosingClasses, "Enclosing classes must not be null or empty");
        Preconditions.notNull(nestedClass, "Nested class must not be null");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypeNames, "Parameter types must not be null");
        return new NestedMethodSelector(enclosingClasses, nestedClass, methodName, parameterTypeNames.trim());
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static NestedMethodSelector selectNestedMethod(List<Class<?>> enclosingClasses, Class<?> nestedClass, String methodName, Class<?> ... parameterTypes) {
        Preconditions.notEmpty(enclosingClasses, "Enclosing classes must not be null or empty");
        Preconditions.notNull(nestedClass, "Nested class must not be null");
        Preconditions.notBlank(methodName, "Method name must not be null or blank");
        Preconditions.notNull(parameterTypes, "Parameter types array must not be null");
        Preconditions.containsNoNullElements(parameterTypes, "Parameter types array must not contain null elements");
        return new NestedMethodSelector(enclosingClasses, nestedClass, methodName, parameterTypes);
    }

    @API(status=API.Status.STABLE, since="1.6")
    public static NestedMethodSelector selectNestedMethod(List<Class<?>> enclosingClasses, Class<?> nestedClass, Method method) {
        Preconditions.notEmpty(enclosingClasses, "Enclosing classes must not be null or empty");
        Preconditions.notNull(nestedClass, "Nested class must not be null");
        Preconditions.notNull(method, "Method must not be null");
        return new NestedMethodSelector(enclosingClasses, nestedClass, method);
    }

    public static UniqueIdSelector selectUniqueId(UniqueId uniqueId) {
        Preconditions.notNull(uniqueId, "UniqueId must not be null");
        return new UniqueIdSelector(uniqueId);
    }

    public static UniqueIdSelector selectUniqueId(String uniqueId) {
        Preconditions.notBlank(uniqueId, "Unique ID must not be null or blank");
        return new UniqueIdSelector(UniqueId.parse(uniqueId));
    }

    @API(status=API.Status.EXPERIMENTAL, since="1.9")
    public static IterationSelector selectIteration(DiscoverySelector parentSelector, int ... iterationIndices) {
        Preconditions.notNull(parentSelector, "Parent selector must not be null");
        Preconditions.notEmpty(iterationIndices, "iteration indices must not be empty");
        return new IterationSelector(parentSelector, iterationIndices);
    }
}

