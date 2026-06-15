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
import org.junit.platform.engine.UniqueId;

@API(status=API.Status.STABLE, since="1.0")
public class UniqueIdSelector
implements DiscoverySelector {
    private final UniqueId uniqueId;

    UniqueIdSelector(UniqueId uniqueId) {
        this.uniqueId = uniqueId;
    }

    public UniqueId getUniqueId() {
        return this.uniqueId;
    }

    @API(status=API.Status.STABLE, since="1.3")
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UniqueIdSelector that = (UniqueIdSelector)o;
        return Objects.equals(this.uniqueId, that.uniqueId);
    }

    @API(status=API.Status.STABLE, since="1.3")
    public int hashCode() {
        return this.uniqueId.hashCode();
    }

    public String toString() {
        return new ToStringBuilder(this).append("uniqueId", this.uniqueId).toString();
    }
}

