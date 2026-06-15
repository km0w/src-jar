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

@API(status=API.Status.INTERNAL, since="5.4")
public interface JupiterConfiguration {
    public static final String DEACTIVATE_CONDITIONS_PATTERN_PROPERTY_NAME = "junit.jupiter.conditions.deactivate";
    public static final String PARALLEL_EXECUTION_ENABLED_PROPERTY_NAME = "junit.jupiter.execution.parallel.enabled";
    public static final String DEFAULT_EXECUTION_MODE_PROPERTY_NAME = "junit.jupiter.execution.parallel.mode.default";
    public static final String DEFAULT_CLASSES_EXECUTION_MODE_PROPERTY_NAME = "junit.jupiter.execution.parallel.mode.classes.default";
    public static final String EXTENSIONS_AUTODETECTION_ENABLED_PROPERTY_NAME = "junit.jupiter.extensions.autodetection.enabled";
    public static final String DEFAULT_TEST_INSTANCE_LIFECYCLE_PROPERTY_NAME = "junit.jupiter.testinstance.lifecycle.default";
    public static final String DEFAULT_DISPLAY_NAME_GENERATOR_PROPERTY_NAME = "junit.jupiter.displayname.generator.default";
    public static final String DEFAULT_TEST_METHOD_ORDER_PROPERTY_NAME = "junit.jupiter.testmethod.order.default";
    public static final String DEFAULT_TEST_CLASS_ORDER_PROPERTY_NAME = "junit.jupiter.testclass.order.default";

    public Optional<String> getRawConfigurationParameter(String var1);

    public <T> Optional<T> getRawConfigurationParameter(String var1, Function<String, T> var2);

    public boolean isParallelExecutionEnabled();

    public boolean isExtensionAutoDetectionEnabled();

    public ExecutionMode getDefaultExecutionMode();

    public ExecutionMode getDefaultClassesExecutionMode();

    public TestInstance.Lifecycle getDefaultTestInstanceLifecycle();

    public Predicate<ExecutionCondition> getExecutionConditionFilter();

    public DisplayNameGenerator getDefaultDisplayNameGenerator();

    public Optional<MethodOrderer> getDefaultTestMethodOrderer();

    public Optional<ClassOrderer> getDefaultTestClassOrderer();

    public CleanupMode getDefaultTempDirCleanupMode();

    public Supplier<TempDirFactory> getDefaultTempDirFactorySupplier();
}

