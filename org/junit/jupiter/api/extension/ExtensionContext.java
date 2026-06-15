/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import org.apiguardian.api.API;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExecutableInvoker;
import org.junit.jupiter.api.extension.TestInstances;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.platform.commons.support.ReflectionSupport;
import org.junit.platform.commons.util.Preconditions;

@API(status=API.Status.STABLE, since="5.0")
public interface ExtensionContext {
    public Optional<ExtensionContext> getParent();

    public ExtensionContext getRoot();

    public String getUniqueId();

    public String getDisplayName();

    public Set<String> getTags();

    public Optional<AnnotatedElement> getElement();

    public Optional<Class<?>> getTestClass();

    default public Class<?> getRequiredTestClass() {
        return Preconditions.notNull((Class)this.getTestClass().orElse(null), "Illegal state: required test class is not present in the current ExtensionContext");
    }

    @API(status=API.Status.STABLE, since="5.1")
    public Optional<TestInstance.Lifecycle> getTestInstanceLifecycle();

    public Optional<Object> getTestInstance();

    default public Object getRequiredTestInstance() {
        return Preconditions.notNull(this.getTestInstance().orElse(null), "Illegal state: required test instance is not present in the current ExtensionContext");
    }

    @API(status=API.Status.STABLE, since="5.7")
    public Optional<TestInstances> getTestInstances();

    @API(status=API.Status.STABLE, since="5.7")
    default public TestInstances getRequiredTestInstances() {
        return Preconditions.notNull((TestInstances)this.getTestInstances().orElse(null), "Illegal state: required test instances are not present in the current ExtensionContext");
    }

    public Optional<Method> getTestMethod();

    default public Method getRequiredTestMethod() {
        return Preconditions.notNull((Method)this.getTestMethod().orElse(null), "Illegal state: required test method is not present in the current ExtensionContext");
    }

    public Optional<Throwable> getExecutionException();

    @API(status=API.Status.STABLE, since="5.1")
    public Optional<String> getConfigurationParameter(String var1);

    @API(status=API.Status.STABLE, since="5.10")
    public <T> Optional<T> getConfigurationParameter(String var1, Function<String, T> var2);

    public void publishReportEntry(Map<String, String> var1);

    default public void publishReportEntry(String key, String value) {
        this.publishReportEntry(Collections.singletonMap(key, value));
    }

    @API(status=API.Status.STABLE, since="5.3")
    default public void publishReportEntry(String value) {
        this.publishReportEntry("value", value);
    }

    public Store getStore(Namespace var1);

    @API(status=API.Status.STABLE, since="5.8.1")
    public ExecutionMode getExecutionMode();

    @API(status=API.Status.EXPERIMENTAL, since="5.9")
    public ExecutableInvoker getExecutableInvoker();

    public static class Namespace {
        public static final Namespace GLOBAL = Namespace.create(new Object());
        private final List<Object> parts;

        public static Namespace create(Object ... parts) {
            Preconditions.notEmpty(parts, "parts array must not be null or empty");
            Preconditions.containsNoNullElements(parts, "individual parts must not be null");
            return new Namespace(new ArrayList<Object>(Arrays.asList(parts)));
        }

        private Namespace(List<Object> parts) {
            this.parts = parts;
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            Namespace that = (Namespace)o;
            return this.parts.equals(that.parts);
        }

        public int hashCode() {
            return this.parts.hashCode();
        }

        @API(status=API.Status.STABLE, since="5.10")
        public Namespace append(Object ... parts) {
            Preconditions.notEmpty(parts, "parts array must not be null or empty");
            Preconditions.containsNoNullElements(parts, "individual parts must not be null");
            ArrayList<Object> newParts = new ArrayList<Object>(this.parts.size() + parts.length);
            newParts.addAll(this.parts);
            Collections.addAll(newParts, parts);
            return new Namespace(newParts);
        }
    }

    public static interface Store {
        public Object get(Object var1);

        public <V> V get(Object var1, Class<V> var2);

        @API(status=API.Status.STABLE, since="5.5")
        default public <V> V getOrDefault(Object key, Class<V> requiredType, V defaultValue) {
            V value = this.get(key, requiredType);
            return value != null ? value : defaultValue;
        }

        @API(status=API.Status.STABLE, since="5.1")
        default public <V> V getOrComputeIfAbsent(Class<V> type) {
            return (V)this.getOrComputeIfAbsent(type, x$0 -> ReflectionSupport.newInstance(x$0, new Object[0]), type);
        }

        public <K, V> Object getOrComputeIfAbsent(K var1, Function<K, V> var2);

        public <K, V> V getOrComputeIfAbsent(K var1, Function<K, V> var2, Class<V> var3);

        public void put(Object var1, Object var2);

        public Object remove(Object var1);

        public <V> V remove(Object var1, Class<V> var2);

        @API(status=API.Status.STABLE, since="5.1")
        public static interface CloseableResource {
            public void close() throws Throwable;
        }
    }
}

