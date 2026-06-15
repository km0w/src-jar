/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.discovery.predicates;

import org.apiguardian.api.API;
import org.junit.jupiter.api.TestFactory;
import org.junit.jupiter.engine.discovery.predicates.IsTestableMethod;

@API(status=API.Status.INTERNAL, since="5.0")
public class IsTestFactoryMethod
extends IsTestableMethod {
    public IsTestFactoryMethod() {
        super(TestFactory.class, false);
    }
}

