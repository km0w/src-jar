/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine;

import org.apiguardian.api.API;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.SelectorResolutionResult;
import org.junit.platform.engine.UniqueId;

@API(status=API.Status.STABLE, since="1.10")
public interface EngineDiscoveryListener {
    public static final EngineDiscoveryListener NOOP = new EngineDiscoveryListener(){};

    default public void selectorProcessed(UniqueId engineId, DiscoverySelector selector, SelectorResolutionResult result2) {
    }
}

