/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.provider;

import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.Arguments;

@API(status=API.Status.STABLE, since="5.7")
public interface ArgumentsProvider {
    public Stream<? extends Arguments> provideArguments(ExtensionContext var1) throws Exception;
}

