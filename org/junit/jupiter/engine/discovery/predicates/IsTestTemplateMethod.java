/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.discovery.predicates;

import org.apiguardian.api.API;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.engine.discovery.predicates.IsTestableMethod;

@API(status=API.Status.INTERNAL, since="5.0")
public class IsTestTemplateMethod
extends IsTestableMethod {
    public IsTestTemplateMethod() {
        super(TestTemplate.class, true);
    }
}

