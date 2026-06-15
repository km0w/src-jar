/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.descriptor;

import java.util.Optional;
import org.junit.jupiter.api.extension.TestInstanceFactoryContext;
import org.junit.platform.commons.util.ToStringBuilder;

class DefaultTestInstanceFactoryContext
implements TestInstanceFactoryContext {
    private final Class<?> testClass;
    private final Optional<Object> outerInstance;

    DefaultTestInstanceFactoryContext(Class<?> testClass, Optional<Object> outerInstance) {
        this.testClass = testClass;
        this.outerInstance = outerInstance;
    }

    @Override
    public Class<?> getTestClass() {
        return this.testClass;
    }

    @Override
    public Optional<Object> getOuterInstance() {
        return this.outerInstance;
    }

    public String toString() {
        return new ToStringBuilder(this).append("testClass", this.testClass).append("outerInstance", this.outerInstance).toString();
    }
}

