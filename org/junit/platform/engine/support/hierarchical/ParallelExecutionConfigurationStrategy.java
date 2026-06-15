/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.hierarchical;

import org.apiguardian.api.API;
import org.junit.platform.engine.ConfigurationParameters;
import org.junit.platform.engine.support.hierarchical.ParallelExecutionConfiguration;

@API(status=API.Status.STABLE, since="1.10")
public interface ParallelExecutionConfigurationStrategy {
    public ParallelExecutionConfiguration createConfiguration(ConfigurationParameters var1);
}

