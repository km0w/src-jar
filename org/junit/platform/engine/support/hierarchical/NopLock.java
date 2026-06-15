/*
 * Decompiled with CFR 0.152.
 */
package org.junit.platform.engine.support.hierarchical;

import org.junit.platform.engine.support.hierarchical.ResourceLock;

class NopLock
implements ResourceLock {
    static final ResourceLock INSTANCE = new NopLock();

    private NopLock() {
    }

    @Override
    public ResourceLock acquire() {
        return this;
    }

    @Override
    public void release() {
    }
}

