/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.discovery;

import java.lang.reflect.Method;
import org.junit.jupiter.api.MethodDescriptor;
import org.junit.jupiter.engine.descriptor.MethodBasedTestDescriptor;
import org.junit.jupiter.engine.discovery.AbstractAnnotatedDescriptorWrapper;
import org.junit.platform.commons.util.ToStringBuilder;

class DefaultMethodDescriptor
extends AbstractAnnotatedDescriptorWrapper<Method>
implements MethodDescriptor {
    DefaultMethodDescriptor(MethodBasedTestDescriptor testDescriptor) {
        super(testDescriptor, testDescriptor.getTestMethod());
    }

    @Override
    public final Method getMethod() {
        return (Method)this.getAnnotatedElement();
    }

    public String toString() {
        return new ToStringBuilder(this).append("method", this.getMethod().toGenericString()).toString();
    }
}

