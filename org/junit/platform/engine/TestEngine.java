/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine;

import java.util.Optional;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ModuleUtils;
import org.junit.platform.commons.util.PackageUtils;
import org.junit.platform.engine.EngineDiscoveryRequest;
import org.junit.platform.engine.ExecutionRequest;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.UniqueId;

@API(status=API.Status.STABLE, since="1.0")
public interface TestEngine {
    public String getId();

    public TestDescriptor discover(EngineDiscoveryRequest var1, UniqueId var2);

    public void execute(ExecutionRequest var1);

    default public Optional<String> getGroupId() {
        return Optional.empty();
    }

    default public Optional<String> getArtifactId() {
        Optional<String> moduleName = ModuleUtils.getModuleName(this.getClass());
        if (moduleName.isPresent()) {
            return moduleName;
        }
        return PackageUtils.getAttribute(this.getClass(), Package::getImplementationTitle);
    }

    default public Optional<String> getVersion() {
        Optional<String> standalone = PackageUtils.getAttribute(this.getClass(), "Engine-Version-" + this.getId());
        if (standalone.isPresent()) {
            return standalone;
        }
        String fallback = "DEVELOPMENT";
        Optional<String> moduleVersion = ModuleUtils.getModuleVersion(this.getClass());
        if (moduleVersion.isPresent()) {
            return moduleVersion;
        }
        return Optional.of(PackageUtils.getAttribute(this.getClass(), Package::getImplementationVersion).orElse(fallback));
    }
}

