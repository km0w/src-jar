/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.descriptor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.ToStringBuilder;
import org.junit.platform.engine.TestSource;

@API(status=API.Status.STABLE, since="1.0")
public class CompositeTestSource
implements TestSource {
    private static final long serialVersionUID = 1L;
    private final List<TestSource> sources;

    public static CompositeTestSource from(Collection<? extends TestSource> sources) {
        return new CompositeTestSource(sources);
    }

    private CompositeTestSource(Collection<? extends TestSource> sources) {
        Preconditions.notEmpty(sources, "TestSource collection must not be null or empty");
        Preconditions.containsNoNullElements(sources, "individual TestSources must not be null");
        this.sources = Collections.unmodifiableList(new ArrayList<TestSource>(sources));
    }

    public final List<TestSource> getSources() {
        return this.sources;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        CompositeTestSource that = (CompositeTestSource)obj;
        return this.sources.equals(that.sources);
    }

    public int hashCode() {
        return this.sources.hashCode();
    }

    public String toString() {
        return new ToStringBuilder(this).append("sources", this.sources).toString();
    }
}

