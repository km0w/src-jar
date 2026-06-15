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
import org.junit.jupiter.api.extension.TestInstanceFactoryContext;

@FunctionalInterface
@API(status=API.Status.EXPERIMENTAL, since="5.9")
public interface TestInstancePreConstructCallback
extends Extension {
    public void preConstructTestInstance(TestInstanceFactoryContext var1, ExtensionContext var2) throws Exception;
}

