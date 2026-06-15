/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.descriptor;

import org.junit.jupiter.api.extension.DynamicTestInvocationContext;
import org.junit.jupiter.api.function.Executable;

class DefaultDynamicTestInvocationContext
implements DynamicTestInvocationContext {
    private final Executable executable;

    DefaultDynamicTestInvocationContext(Executable executable) {
        this.executable = executable;
    }

    @Override
    public Executable getExecutable() {
        return this.executable;
    }
}

