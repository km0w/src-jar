/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.discovery;

import java.util.List;
import org.apiguardian.api.API;
import org.junit.platform.engine.DiscoveryFilter;
import org.junit.platform.engine.discovery.ExcludePackageNameFilter;
import org.junit.platform.engine.discovery.IncludePackageNameFilter;

@API(status=API.Status.STABLE, since="1.0")
public interface PackageNameFilter
extends DiscoveryFilter<String> {
    public static PackageNameFilter includePackageNames(String ... names) {
        return new IncludePackageNameFilter(names);
    }

    public static PackageNameFilter includePackageNames(List<String> names) {
        return PackageNameFilter.includePackageNames(names.toArray(new String[0]));
    }

    public static PackageNameFilter excludePackageNames(String ... names) {
        return new ExcludePackageNameFilter(names);
    }

    public static PackageNameFilter excludePackageNames(List<String> names) {
        return PackageNameFilter.excludePackageNames(names.toArray(new String[0]));
    }
}

