/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.discovery;

import org.junit.jupiter.api.ClassDescriptor;
import org.junit.jupiter.engine.descriptor.ClassBasedTestDescriptor;
import org.junit.jupiter.engine.discovery.AbstractAnnotatedDescriptorWrapper;
import org.junit.platform.commons.util.ToStringBuilder;

class DefaultClassDescriptor
extends AbstractAnnotatedDescriptorWrapper<Class<?>>
implements ClassDescriptor {
    DefaultClassDescriptor(ClassBasedTestDescriptor testDescriptor) {
        super(testDescriptor, testDescriptor.getTestClass());
    }

    @Override
    public final Class<?> getTestClass() {
        return (Class)this.getAnnotatedElement();
    }

    public String toString() {
        return new ToStringBuilder(this).append("class", this.getTestClass().toGenericString()).toString();
    }
}

