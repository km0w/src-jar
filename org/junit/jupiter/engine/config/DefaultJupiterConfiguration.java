/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.config;

import java.util.Optional;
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
import org.junit.jupiter.engine.config.EnumConfigurationParameterConverter;
import org.junit.jupiter.engine.config.InstantiatingConfigurationParameterConverter;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.platform.commons.util.ClassNamePatternFilterUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.engine.ConfigurationParameters;

@API(status=API.Status.INTERNAL, since="5.4")
public class DefaultJupiterConfiguration
implements JupiterConfiguration {
    private static final EnumConfigurationParameterConverter<ExecutionMode> executionModeConverter = new EnumConfigurationParameterConverter<ExecutionMode>(ExecutionMode.class, "parallel execution mode");
    private static final EnumConfigurationParameterConverter<TestInstance.Lifecycle> lifecycleConverter = new EnumConfigurationParameterConverter<TestInstance.Lifecycle>(TestInstance.Lifecycle.class, "test instance lifecycle mode");
    private static final InstantiatingConfigurationParameterConverter<DisplayNameGenerator> displayNameGeneratorConverter = new InstantiatingConfigurationParameterConverter<DisplayNameGenerator>(DisplayNameGenerator.class, "display name generator");
    private static final InstantiatingConfigurationParameterConverter<MethodOrderer> methodOrdererConverter = new InstantiatingConfigurationParameterConverter<MethodOrderer>(MethodOrderer.class, "method orderer");
    private static final InstantiatingConfigurationParameterConverter<ClassOrderer> classOrdererConverter = new InstantiatingConfigurationParameterConverter<ClassOrderer>(ClassOrderer.class, "class orderer");
    private static final EnumConfigurationParameterConverter<CleanupMode> cleanupModeConverter = new EnumConfigurationParameterConverter<CleanupMode>(CleanupMode.class, "cleanup mode");
    private static final InstantiatingConfigurationParameterConverter<TempDirFactory> tempDirFactoryConverter = new InstantiatingConfigurationParameterConverter<TempDirFactory>(TempDirFactory.class, "temp dir factory");
    private final ConfigurationParameters configurationParameters;

    public DefaultJupiterConfiguration(ConfigurationParameters configurationParameters) {
        this.configurationParameters = Preconditions.notNull(configurationParameters, "ConfigurationParameters must not be null");
    }

    @Override
    public Optional<String> getRawConfigurationParameter(String key) {
        return this.configurationParameters.get(key);
    }

    @Override
    public <T> Optional<T> getRawConfigurationParameter(String key, Function<String, T> transformer) {
        return this.configurationParameters.get(key, transformer);
    }

    @Override
    public boolean isParallelExecutionEnabled() {
        return this.configurationParameters.getBoolean("junit.jupiter.execution.parallel.enabled").orElse(false);
    }

    @Override
    public boolean isExtensionAutoDetectionEnabled() {
        return this.configurationParameters.getBoolean("junit.jupiter.extensions.autodetection.enabled").orElse(false);
    }

    @Override
    public ExecutionMode getDefaultExecutionMode() {
        return executionModeConverter.get(this.configurationParameters, "junit.jupiter.execution.parallel.mode.default", ExecutionMode.SAME_THREAD);
    }

    @Override
    public ExecutionMode getDefaultClassesExecutionMode() {
        return executionModeConverter.get(this.configurationParameters, "junit.jupiter.execution.parallel.mode.classes.default", this.getDefaultExecutionMode());
    }

    @Override
    public TestInstance.Lifecycle getDefaultTestInstanceLifecycle() {
        return lifecycleConverter.get(this.configurationParameters, "junit.jupiter.testinstance.lifecycle.default", TestInstance.Lifecycle.PER_METHOD);
    }

    @Override
    public Predicate<ExecutionCondition> getExecutionConditionFilter() {
        return ClassNamePatternFilterUtils.excludeMatchingClasses(this.configurationParameters.get("junit.jupiter.conditions.deactivate").orElse(null));
    }

    @Override
    public DisplayNameGenerator getDefaultDisplayNameGenerator() {
        return displayNameGeneratorConverter.get(this.configurationParameters, "junit.jupiter.displayname.generator.default").orElseGet(() -> DisplayNameGenerator.getDisplayNameGenerator(DisplayNameGenerator.Standard.class));
    }

    @Override
    public Optional<MethodOrderer> getDefaultTestMethodOrderer() {
        return methodOrdererConverter.get(this.configurationParameters, "junit.jupiter.testmethod.order.default");
    }

    @Override
    public Optional<ClassOrderer> getDefaultTestClassOrderer() {
        return classOrdererConverter.get(this.configurationParameters, "junit.jupiter.testclass.order.default");
    }

    @Override
    public CleanupMode getDefaultTempDirCleanupMode() {
        return cleanupModeConverter.get(this.configurationParameters, "junit.jupiter.tempdir.cleanup.mode.default", CleanupMode.ALWAYS);
    }

    @Override
    public Supplier<TempDirFactory> getDefaultTempDirFactorySupplier() {
        Supplier<Optional<TempDirFactory>> supplier = tempDirFactoryConverter.supply(this.configurationParameters, "junit.jupiter.tempdir.factory.default");
        return () -> ((Optional)supplier.get()).orElse(TempDirFactory.Standard.INSTANCE);
    }
}

