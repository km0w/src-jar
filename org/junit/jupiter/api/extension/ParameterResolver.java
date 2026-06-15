/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolutionException;

@API(status=API.Status.STABLE, since="5.0")
public interface ParameterResolver
extends Extension {
    public boolean supportsParameter(ParameterContext var1, ExtensionContext var2) throws ParameterResolutionException;

    public Object resolveParameter(ParameterContext var1, ExtensionContext var2) throws ParameterResolutionException;
}

