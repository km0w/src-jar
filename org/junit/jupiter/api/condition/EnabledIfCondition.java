/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api.condition;

import org.junit.jupiter.api.condition.EnabledIf;
import org.junit.jupiter.api.condition.MethodBasedCondition;

class EnabledIfCondition
extends MethodBasedCondition<EnabledIf> {
    EnabledIfCondition() {
        super(EnabledIf.class, EnabledIf::value, EnabledIf::disabledReason);
    }

    @Override
    protected boolean isEnabled(boolean methodResult) {
        return methodResult;
    }
}

