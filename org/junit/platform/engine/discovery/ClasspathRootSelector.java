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
public class ClasspathRootSelector
implements DiscoverySelector {
    private final URI classpathRoot;

    ClasspathRootSelector(URI classpathRoot) {
        this.classpathRoot = classpathRoot;
    }

    public URI getClasspathRoot() {
        return this.classpathRoot;
    }

    @API(status=API.Status.STABLE, since="1.3")
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        ClasspathRootSelector that = (ClasspathRootSelector)o;
        return Objects.equals(this.classpathRoot, that.classpathRoot);
    }

    @API(status=API.Status.STABLE, since="1.3")
    public int hashCode() {
        return this.classpathRoot.hashCode();
    }

    public String toString() {
        return new ToStringBuilder(this).append("classpathRoot", this.classpathRoot).toString();
    }
}

