/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.filter;

import java.util.ArrayList;
import java.util.function.Predicate;
import org.apiguardian.api.API;
import org.junit.platform.commons.util.ClassFilter;
import org.junit.platform.engine.DiscoveryFilter;
import org.junit.platform.engine.EngineDiscoveryRequest;
import org.junit.platform.engine.Filter;
import org.junit.platform.engine.discovery.ClassNameFilter;
import org.junit.platform.engine.discovery.PackageNameFilter;

@Deprecated
@API(status=API.Status.DEPRECATED, since="1.5")
public final class ClasspathScanningSupport {
    private ClasspathScanningSupport() {
    }

    @Deprecated
    public static Predicate<String> buildClassNamePredicate(EngineDiscoveryRequest request) {
        ArrayList<DiscoveryFilter<String>> filters = new ArrayList<DiscoveryFilter<String>>();
        filters.addAll(request.getFiltersByType(ClassNameFilter.class));
        filters.addAll(request.getFiltersByType(PackageNameFilter.class));
        return Filter.composeFilters(filters).toPredicate();
    }

    @Deprecated
    public static ClassFilter buildClassFilter(EngineDiscoveryRequest request, Predicate<Class<?>> classPredicate) {
        return ClassFilter.of(ClasspathScanningSupport.buildClassNamePredicate(request), classPredicate);
    }
}

