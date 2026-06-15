/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.descriptor;

import org.apiguardian.api.API;
import org.junit.jupiter.engine.descriptor.DynamicDescendantFilter;

@API(status=API.Status.INTERNAL, since="5.1")
public interface Filterable {
    public DynamicDescendantFilter getDynamicDescendantFilter();
}

