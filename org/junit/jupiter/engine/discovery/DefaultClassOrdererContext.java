/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.discovery;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.ClassDescriptor;
import org.junit.jupiter.api.ClassOrdererContext;
import org.junit.jupiter.engine.config.JupiterConfiguration;

class DefaultClassOrdererContext
implements ClassOrdererContext {
    private final List<? extends ClassDescriptor> classDescriptors;
    private final JupiterConfiguration configuration;

    DefaultClassOrdererContext(List<? extends ClassDescriptor> classDescriptors, JupiterConfiguration configuration) {
        this.classDescriptors = classDescriptors;
        this.configuration = configuration;
    }

    @Override
    public List<? extends ClassDescriptor> getClassDescriptors() {
        return this.classDescriptors;
    }

    @Override
    public Optional<String> getConfigurationParameter(String key) {
        return this.configuration.getRawConfigurationParameter(key);
    }
}

