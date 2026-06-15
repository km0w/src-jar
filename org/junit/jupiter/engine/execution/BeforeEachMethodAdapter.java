/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.execution;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.engine.extension.ExtensionRegistry;

@FunctionalInterface
@API(status=API.Status.INTERNAL, since="5.0")
public interface BeforeEachMethodAdapter
extends Extension {
    public void invokeBeforeEachMethod(ExtensionContext var1, ExtensionRegistry var2) throws Throwable;
}

