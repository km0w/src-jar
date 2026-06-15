/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.execution;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.TestInstances;
import org.junit.jupiter.engine.extension.ExtensionRegistrar;
import org.junit.jupiter.engine.extension.ExtensionRegistry;
import org.junit.jupiter.engine.extension.MutableExtensionRegistry;
import org.junit.platform.engine.support.hierarchical.ThrowableCollector;

@FunctionalInterface
@API(status=API.Status.INTERNAL, since="5.0")
public interface TestInstancesProvider {
    default public TestInstances getTestInstances(MutableExtensionRegistry extensionRegistry, ThrowableCollector throwableCollector) {
        return this.getTestInstances(extensionRegistry, extensionRegistry, throwableCollector);
    }

    public TestInstances getTestInstances(ExtensionRegistry var1, ExtensionRegistrar var2, ThrowableCollector var3);
}

