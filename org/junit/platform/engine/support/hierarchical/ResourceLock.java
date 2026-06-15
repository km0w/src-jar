/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.hierarchical;

import org.apiguardian.api.API;

@API(status=API.Status.STABLE, since="1.10")
public interface ResourceLock
extends AutoCloseable {
    public ResourceLock acquire() throws InterruptedException;

    public void release();

    @Override
    default public void close() {
        this.release();
    }
}

