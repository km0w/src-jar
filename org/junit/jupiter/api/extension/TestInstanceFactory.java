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
import org.junit.jupiter.api.extension.TestInstantiationException;

@FunctionalInterface
@API(status=API.Status.STABLE, since="5.7")
public interface TestInstanceFactory
extends Extension {
    public Object createTestInstance(TestInstanceFactoryContext var1, ExtensionContext var2) throws TestInstantiationException;
}

