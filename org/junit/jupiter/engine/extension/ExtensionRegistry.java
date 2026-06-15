/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.extension;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.Extension;

@API(status=API.Status.INTERNAL, since="5.0")
public interface ExtensionRegistry {
    public <E extends Extension> Stream<E> stream(Class<E> var1);

    default public <E extends Extension> List<E> getExtensions(Class<E> extensionType) {
        return this.stream(extensionType).collect(Collectors.toCollection(ArrayList::new));
    }
}

