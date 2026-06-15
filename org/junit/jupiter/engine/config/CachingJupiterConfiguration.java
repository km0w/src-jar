/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.config;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.apiguardian.api.API;
import org.junit.jupiter.api.ClassOrderer;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.jupiter.api.io.CleanupMode;
import org.junit.jupiter.api.io.TempDirFactory;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.engine.config.JupiterConfiguration;

@API(status=API.Status.INTERNAL, since="5.4")
public class CachingJupiterConfiguration
implements JupiterConfiguration {
    private final ConcurrentHashMap<String, Object> cache = new ConcurrentHashMap();
    private final JupiterConfiguration delegate;

    public CachingJupiterConfiguration(JupiterConfiguration delegate) {
        this.delegate = delegate;
    }

    @Override
    public Optional<String> getRawConfigurationParameter(String key) {
        return this.delegate.getRawConfigurationParameter(key);
    }

    @Override
    public <T> Optional<T> getRawConfigurationParameter(String key, Function<String, T> transformer) {
        return this.delegate.getRawConfigurationParameter(key, transformer);
    }

    @Override
    public boolean isParallelExecutionEnabled() {
        return (Boolean)this.cache.computeIfAbsent("junit.jupiter.execution.parallel.enabled", key -> this.delegate.isParallelExecutionEnabled());
    }

    @Override
    public boolean isExtensionAutoDetectionEnabled() {
        return (Boolean)this.cache.computeIfAbsent("junit.jupiter.extensions.autodetection.enabled", key -> this.delegate.isExtensionAutoDetectionEnabled());
    }

    @Override
    public ExecutionMode getDefaultExecutionMode() {
        return (ExecutionMode)((Object)this.cache.computeIfAbsent("junit.jupiter.execution.parallel.mode.default", key -> this.delegate.getDefaultExecutionMode()));
    }

    @Override
    public ExecutionMode getDefaultClassesExecutionMode() {
        return (ExecutionMode)((Object)this.cache.computeIfAbsent("junit.jupiter.execution.parallel.mode.classes.default", key -> this.delegate.getDefaultClassesExecutionMode()));
    }

    @Override
    public TestInstance.Lifecycle getDefaultTestInstanceLifecycle() {
        return (TestInstance.Lifecycle)((Object)this.cache.computeIfAbsent("junit.jupiter.testinstance.lifecycle.default", key -> this.delegate.getDefaultTestInstanceLifecycle()));
    }

    @Override
    public Predicate<ExecutionCondition> getExecutionConditionFilter() {
        return (Predicate)this.cache.computeIfAbsent("junit.jupiter.conditions.deactivate", key -> this.delegate.getExecutionConditionFilter());
    }

    @Override
    public DisplayNameGenerator getDefaultDisplayNameGenerator() {
        return (DisplayNameGenerator)this.cache.computeIfAbsent("junit.jupiter.displayname.generator.default", key -> this.delegate.getDefaultDisplayNameGenerator());
    }

    @Override
    public Optional<MethodOrderer> getDefaultTestMethodOrderer() {
        return (Optional)this.cache.computeIfAbsent("junit.jupiter.testmethod.order.default", key -> this.delegate.getDefaultTestMethodOrderer());
    }

    @Override
    public Optional<ClassOrderer> getDefaultTestClassOrderer() {
        return (Optional)this.cache.computeIfAbsent("junit.jupiter.testclass.order.default", key -> this.delegate.getDefaultTestClassOrderer());
    }

    @Override
    public CleanupMode getDefaultTempDirCleanupMode() {
        return (CleanupMode)((Object)this.cache.computeIfAbsent("junit.jupiter.tempdir.cleanup.mode.default", key -> this.delegate.getDefaultTempDirCleanupMode()));
    }

    @Override
    public Supplier<TempDirFactory> getDefaultTempDirFactorySupplier() {
        return (Supplier)this.cache.computeIfAbsent("junit.jupiter.tempdir.factory.default", key -> this.delegate.getDefaultTempDirFactorySupplier());
    }
}

