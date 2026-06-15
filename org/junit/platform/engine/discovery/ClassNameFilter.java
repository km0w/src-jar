/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.discovery;

import org.apiguardian.api.API;
import org.junit.platform.engine.DiscoveryFilter;
import org.junit.platform.engine.discovery.ExcludeClassNameFilter;
import org.junit.platform.engine.discovery.IncludeClassNameFilter;

@API(status=API.Status.STABLE, since="1.0")
public interface ClassNameFilter
extends DiscoveryFilter<String> {
    public static final String STANDARD_INCLUDE_PATTERN = "^(Test.*|.+[.$]Test.*|.*Tests?)$";

    public static ClassNameFilter includeClassNamePatterns(String ... patterns) {
        return new IncludeClassNameFilter(patterns);
    }

    public static ClassNameFilter excludeClassNamePatterns(String ... patterns) {
        return new ExcludeClassNameFilter(patterns);
    }
}

