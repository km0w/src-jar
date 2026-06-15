/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.store;

import java.util.Comparator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ExceptionUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ReflectionUtils;
import org.junit.platform.commons.util.UnrecoverableExceptions;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;
import org.junit.platform.engine.support.store.NamespacedHierarchicalStoreException;

@API(status=API.Status.EXPERIMENTAL, since="5.10")
public final class NamespacedHierarchicalStore<N>
implements AutoCloseable {
    private final AtomicInteger insertOrderSequence = new AtomicInteger();
    private final ConcurrentMap<CompositeKey<N>, StoredValue> storedValues = new ConcurrentHashMap<CompositeKey<N>, StoredValue>(4);
    private final NamespacedHierarchicalStore<N> parentStore;
    private final CloseAction<N> closeAction;

    public NamespacedHierarchicalStore(NamespacedHierarchicalStore<N> parentStore) {
        this(parentStore, null);
    }

    public NamespacedHierarchicalStore(NamespacedHierarchicalStore<N> parentStore, CloseAction<N> closeAction) {
        this.parentStore = parentStore;
        this.closeAction = closeAction;
    }

    public NamespacedHierarchicalStore<N> newChild() {
        return new NamespacedHierarchicalStore<N>(this, this.closeAction);
    }

    @Override
    public void close() {
        if (this.closeAction == null) {
            return;
        }
        ThrowableCollector throwableCollector = new ThrowableCollector(__ -> false);
        this.storedValues.entrySet().stream().map(e2 -> ((StoredValue)e2.getValue()).evaluateSafely((CompositeKey)e2.getKey())).filter(it -> it != null && ((EvaluatedValue)it).value != null).sorted(EvaluatedValue.REVERSE_INSERT_ORDER).forEach(it -> throwableCollector.execute(() -> ((EvaluatedValue)it).close(this.closeAction)));
        throwableCollector.assertEmpty();
    }

    public Object get(N namespace, Object key) {
        StoredValue storedValue = this.getStoredValue(new CompositeKey(namespace, key));
        return StoredValue.evaluateIfNotNull(storedValue);
    }

    public <T> T get(N namespace, Object key, Class<T> requiredType) throws NamespacedHierarchicalStoreException {
        Object value = this.get(namespace, key);
        return this.castToRequiredType(key, value, requiredType);
    }

    public <K, V> Object getOrComputeIfAbsent(N namespace, K key, Function<K, V> defaultCreator) {
        Preconditions.notNull(defaultCreator, "defaultCreator must not be null");
        CompositeKey compositeKey = new CompositeKey(namespace, key);
        StoredValue storedValue = this.getStoredValue(compositeKey);
        if (storedValue == null) {
            storedValue = this.storedValues.computeIfAbsent(compositeKey, __ -> this.storedValue(new MemoizingSupplier(() -> defaultCreator.apply(key))));
        }
        return storedValue.evaluate();
    }

    public <K, V> V getOrComputeIfAbsent(N namespace, K key, Function<K, V> defaultCreator, Class<V> requiredType) throws NamespacedHierarchicalStoreException {
        Object value = this.getOrComputeIfAbsent(namespace, key, defaultCreator);
        return this.castToRequiredType(key, value, requiredType);
    }

    public Object put(N namespace, Object key, Object value) throws NamespacedHierarchicalStoreException {
        StoredValue oldValue = this.storedValues.put(new CompositeKey(namespace, key), this.storedValue(() -> value));
        return StoredValue.evaluateIfNotNull(oldValue);
    }

    public Object remove(N namespace, Object key) {
        StoredValue previous = (StoredValue)this.storedValues.remove(new CompositeKey(namespace, key));
        return StoredValue.evaluateIfNotNull(previous);
    }

    public <T> T remove(N namespace, Object key, Class<T> requiredType) throws NamespacedHierarchicalStoreException {
        Object value = this.remove(namespace, key);
        return this.castToRequiredType(key, value, requiredType);
    }

    private StoredValue storedValue(Supplier<Object> value) {
        return new StoredValue(this.insertOrderSequence.getAndIncrement(), value);
    }

    private StoredValue getStoredValue(CompositeKey<N> compositeKey) {
        StoredValue storedValue = (StoredValue)this.storedValues.get(compositeKey);
        if (storedValue != null) {
            return storedValue;
        }
        if (this.parentStore != null) {
            return super.getStoredValue(compositeKey);
        }
        return null;
    }

    private <T> T castToRequiredType(Object key, Object value, Class<T> requiredType) {
        Preconditions.notNull(requiredType, "requiredType must not be null");
        if (value == null) {
            return null;
        }
        if (ReflectionUtils.isAssignableTo(value, requiredType)) {
            if (requiredType.isPrimitive()) {
                return (T)ReflectionUtils.getWrapperType(requiredType).cast(value);
            }
            return requiredType.cast(value);
        }
        throw new NamespacedHierarchicalStoreException(String.format("Object stored under key [%s] is not of required type [%s]", key, requiredType.getName()));
    }

    @FunctionalInterface
    public static interface CloseAction<N> {
        public void close(N var1, Object var2, Object var3) throws Throwable;
    }

    private static class EvaluatedValue<N> {
        private static final Comparator<EvaluatedValue<?>> REVERSE_INSERT_ORDER = Comparator.comparing(it -> it.order).reversed();
        private final CompositeKey<N> compositeKey;
        private final int order;
        private final Object value;

        private EvaluatedValue(CompositeKey<N> compositeKey, int order, Object value) {
            this.compositeKey = compositeKey;
            this.order = order;
            this.value = value;
        }

        private void close(CloseAction<N> closeAction) throws Throwable {
            closeAction.close(((CompositeKey)this.compositeKey).namespace, ((CompositeKey)this.compositeKey).key, this.value);
        }
    }

    private static class CompositeKey<N> {
        private final N namespace;
        private final Object key;

        private CompositeKey(N namespace, Object key) {
            this.namespace = Preconditions.notNull(namespace, "namespace must not be null");
            this.key = Preconditions.notNull(key, "key must not be null");
        }

        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            CompositeKey that = (CompositeKey)o;
            return this.namespace.equals(that.namespace) && this.key.equals(that.key);
        }

        public int hashCode() {
            return Objects.hash(this.namespace, this.key);
        }
    }

    private static class StoredValue {
        private final int order;
        private final Supplier<Object> supplier;

        StoredValue(int order, Supplier<Object> supplier) {
            this.order = order;
            this.supplier = supplier;
        }

        private <N> EvaluatedValue<N> evaluateSafely(CompositeKey<N> compositeKey) {
            try {
                return new EvaluatedValue(compositeKey, this.order, this.evaluate());
            }
            catch (Throwable t) {
                UnrecoverableExceptions.rethrowIfUnrecoverable(t);
                return null;
            }
        }

        private Object evaluate() {
            return this.supplier.get();
        }

        static Object evaluateIfNotNull(StoredValue value) {
            return value != null ? value.evaluate() : null;
        }
    }

    private static class MemoizingSupplier
    implements Supplier<Object> {
        private static final Object NO_VALUE_SET = new Object();
        private final Supplier<Object> delegate;
        private volatile Object value = NO_VALUE_SET;

        private MemoizingSupplier(Supplier<Object> delegate) {
            this.delegate = delegate;
        }

        @Override
        public Object get() {
            if (this.value == NO_VALUE_SET) {
                this.computeValue();
            }
            if (this.value instanceof Failure) {
                ExceptionUtils.throwAsUncheckedException(((Failure)this.value).throwable);
            }
            return this.value;
        }

        private synchronized void computeValue() {
            try {
                if (this.value == NO_VALUE_SET) {
                    this.value = this.delegate.get();
                }
            }
            catch (Throwable t) {
                this.value = new Failure(t);
                UnrecoverableExceptions.rethrowIfUnrecoverable(t);
            }
        }

        private static class Failure {
            private final Throwable throwable;

            public Failure(Throwable throwable) {
                this.throwable = throwable;
            }
        }
    }
}

