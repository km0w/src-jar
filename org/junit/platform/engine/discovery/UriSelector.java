/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.discovery;

import java.net.URI;
import java.util.Objects;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.DiscoverySelector;

@API(status=API.Status.STABLE, since="1.0")
public class UriSelector
implements DiscoverySelector {
    private final URI uri;

    UriSelector(URI uri) {
        this.uri = uri;
    }

    public URI getUri() {
        return this.uri;
    }

    @API(status=API.Status.STABLE, since="1.3")
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        UriSelector that = (UriSelector)o;
        return Objects.equals(this.uri, that.uri);
    }

    @API(status=API.Status.STABLE, since="1.3")
    public int hashCode() {
        return this.uri.hashCode();
    }

    public String toString() {
        return new ToStringBuilder(this).append("uri", this.uri).toString();
    }
}

