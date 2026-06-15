/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api.condition;

import org.junit.jupiter.api.condition.DisabledIf;
import org.junit.jupiter.api.condition.MethodBasedCondition;

class DisabledIfCondition
extends MethodBasedCondition<DisabledIf> {
    DisabledIfCondition() {
        super(DisabledIf.class, DisabledIf::value, DisabledIf::disabledReason);
    }

    @Override
    protected boolean isEnabled(boolean methodResult) {
        return !methodResult;
    }
}

