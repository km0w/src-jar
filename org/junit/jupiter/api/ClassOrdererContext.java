/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api;

import java.util.List;
import java.util.Optional;
import org.apiguardian.api.API;
import org.junit.jupiter.api.ClassDescriptor;

@API(status=API.Status.STABLE, since="5.10")
public interface ClassOrdererContext {
    public List<? extends ClassDescriptor> getClassDescriptors();

    public Optional<String> getConfigurationParameter(String var1);
}

