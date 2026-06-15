/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.hierarchical;

import java.math.BigDecimal;
import java.util.Locale;
import org.apiguardian.api.API;
import org.junit.platform.commons.JUnitException;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ReflectionUtils;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.support.hierarchical.DefaultParallelExecutionConfiguration;
import org.junit.platform.engine.support.hierarchical.ParallelExecutionConfiguration;
import org.junit.platform.engine.support.hierarchical.ParallelExecutionConfigurationStrategy;

@API(status=API.Status.STABLE, since="1.10")
public enum DefaultParallelExecutionConfigurationStrategy implements ParallelExecutionConfigurationStrategy
{
    FIXED{

        @Override
        public ParallelExecutionConfiguration createConfiguration(ConfigurationParameters configurationParameters) {
            int parallelism = configurationParameters.get(DefaultParallelExecutionConfigurationStrategy.CONFIG_FIXED_PARALLELISM_PROPERTY_NAME, Integer::valueOf).orElseThrow(() -> new JUnitException(String.format("Configuration parameter '%s' must be set", DefaultParallelExecutionConfigurationStrategy.CONFIG_FIXED_PARALLELISM_PROPERTY_NAME)));
            int maxPoolSize = configurationParameters.get(DefaultParallelExecutionConfigurationStrategy.CONFIG_FIXED_MAX_POOL_SIZE_PROPERTY_NAME, Integer::valueOf).orElse(parallelism + 256);
            boolean saturate = configurationParameters.get(DefaultParallelExecutionConfigurationStrategy.CONFIG_FIXED_SATURATE_PROPERTY_NAME, Boolean::valueOf).orElse(true);
            return new DefaultParallelExecutionConfiguration(parallelism, parallelism, maxPoolSize, parallelism, 30, __ -> saturate);
        }
    }
    ,
    DYNAMIC{

        @Override
        public ParallelExecutionConfiguration createConfiguration(ConfigurationParameters configurationParameters) {
            BigDecimal factor = configurationParameters.get(DefaultParallelExecutionConfigurationStrategy.CONFIG_DYNAMIC_FACTOR_PROPERTY_NAME, BigDecimal::new).orElse(BigDecimal.ONE);
            Preconditions.condition(factor.compareTo(BigDecimal.ZERO) > 0, () -> String.format("Factor '%s' specified via configuration parameter '%s' must be greater than 0", factor, DefaultParallelExecutionConfigurationStrategy.CONFIG_DYNAMIC_FACTOR_PROPERTY_NAME));
            int parallelism = Math.max(1, factor.multiply(BigDecimal.valueOf(Runtime.getRuntime().availableProcessors())).intValue());
            int maxPoolSize = configurationParameters.get(DefaultParallelExecutionConfigurationStrategy.CONFIG_DYNAMIC_MAX_POOL_SIZE_FACTOR_PROPERTY_NAME, BigDecimal::new).map(maxPoolSizeFactor -> {
                Preconditions.condition(maxPoolSizeFactor.compareTo(BigDecimal.ONE) >= 0, () -> String.format("Factor '%s' specified via configuration parameter '%s' must be greater than or equal to 1", factor, DefaultParallelExecutionConfigurationStrategy.CONFIG_DYNAMIC_FACTOR_PROPERTY_NAME));
                return maxPoolSizeFactor.multiply(BigDecimal.valueOf(parallelism)).intValue();
            }).orElseGet(() -> 256 + parallelism);
            boolean saturate = configurationParameters.get(DefaultParallelExecutionConfigurationStrategy.CONFIG_DYNAMIC_SATURATE_PROPERTY_NAME, Boolean::valueOf).orElse(true);
            return new DefaultParallelExecutionConfiguration(parallelism, parallelism, maxPoolSize, parallelism, 30, __ -> saturate);
        }
    }
    ,
    CUSTOM{

        @Override
        public ParallelExecutionConfiguration createConfiguration(ConfigurationParameters configurationParameters) {
            String className = configurationParameters.get(DefaultParallelExecutionConfigurationStrategy.CONFIG_CUSTOM_CLASS_PROPERTY_NAME).orElseThrow(() -> new JUnitException("custom.class must be set"));
            return ReflectionUtils.tryToLoadClass(className).andThenTry(strategyClass -> {
                Preconditions.condition(ParallelExecutionConfigurationStrategy.class.isAssignableFrom((Class<?>)strategyClass), "custom.class does not implement " + ParallelExecutionConfigurationStrategy.class);
                return (ParallelExecutionConfigurationStrategy)ReflectionUtils.newInstance(strategyClass, new Object[0]);
            }).andThenTry(strategy -> strategy.createConfiguration(configurationParameters)).getOrThrow(cause -> new JUnitException("Could not create configuration for strategy class: " + className, (Throwable)cause));
        }
    };

    private static final int KEEP_ALIVE_SECONDS = 30;
    public static final String CONFIG_STRATEGY_PROPERTY_NAME = "strategy";
    public static final String CONFIG_FIXED_PARALLELISM_PROPERTY_NAME = "fixed.parallelism";
    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static final String CONFIG_FIXED_MAX_POOL_SIZE_PROPERTY_NAME = "fixed.max-pool-size";
    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static final String CONFIG_FIXED_SATURATE_PROPERTY_NAME = "fixed.saturate";
    public static final String CONFIG_DYNAMIC_FACTOR_PROPERTY_NAME = "dynamic.factor";
    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static final String CONFIG_DYNAMIC_MAX_POOL_SIZE_FACTOR_PROPERTY_NAME = "dynamic.max-pool-size-factor";
    @API(status=API.Status.EXPERIMENTAL, since="1.10")
    public static final String CONFIG_DYNAMIC_SATURATE_PROPERTY_NAME = "dynamic.saturate";
    public static final String CONFIG_CUSTOM_CLASS_PROPERTY_NAME = "custom.class";

    static ParallelExecutionConfigurationStrategy getStrategy(ConfigurationParameters configurationParameters) {
        return DefaultParallelExecutionConfigurationStrategy.valueOf(configurationParameters.get(CONFIG_STRATEGY_PROPERTY_NAME).orElse("dynamic").toUpperCase(Locale.ROOT));
    }
}

