/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine;

import java.util.List;
import org.apiguardian.api.API;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.DiscoveryFilter;
import org.junit.platform.engine.DiscoverySelector;
import org.junit.platform.engine.EngineDiscoveryListener;

@API(status=API.Status.STABLE, since="1.0")
public interface EngineDiscoveryRequest {
    public <T extends DiscoverySelector> List<T> getSelectorsByType(Class<T> var1);

    public <T extends DiscoveryFilter<?>> List<T> getFiltersByType(Class<T> var1);

    public ConfigurationParameters getConfigurationParameters();

    @API(status=API.Status.STABLE, since="1.10")
    default public EngineDiscoveryListener getDiscoveryListener() {
        return EngineDiscoveryListener.NOOP;
    }
}

