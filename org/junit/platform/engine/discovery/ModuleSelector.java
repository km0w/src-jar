/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.discovery;

import java.util.Objects;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.DiscoverySelector;

@API(status=API.Status.STABLE, since="1.1")
public class ModuleSelector
implements DiscoverySelector {
    private final String moduleName;

    ModuleSelector(String moduleName) {
        this.moduleName = moduleName;
    }

    public String getModuleName() {
        return this.moduleName;
    }

    @API(status=API.Status.STABLE, since="1.3")
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        ModuleSelector that = (ModuleSelector)o;
        return Objects.equals(this.moduleName, that.moduleName);
    }

    @API(status=API.Status.STABLE, since="1.3")
    public int hashCode() {
        return this.moduleName.hashCode();
    }

    public String toString() {
        return new ToStringBuilder(this).append("moduleName", this.moduleName).toString();
    }
}

