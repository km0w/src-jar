/*
 * Decompiled with CFR 0.152.
 */
package org.junit.platform.engine.support.descriptor;

import java.net.URI;
import java.util.Objects;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.support.descriptor.UriSource;

class DefaultUriSource
implements UriSource {
    private static final long serialVersionUID = 1L;
    private final URI uri;

    DefaultUriSource(URI uri) {
        this.uri = Preconditions.notNull(uri, "URI must not be null");
    }

    @Override
    public URI getUri() {
        return this.uri;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        DefaultUriSource that = (DefaultUriSource)o;
        return Objects.equals(this.uri, that.uri);
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    public String toString() {
        return new ToStringBuilder(this).append("uri", this.uri).toString();
    }
}

