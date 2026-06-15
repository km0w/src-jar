/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;

@FunctionalInterface
@API(status=API.Status.STABLE, since="5.0")
public interface ExecutionCondition
extends Extension {
    public ConditionEvaluationResult evaluateExecutionCondition(ExtensionContext var1);
}

