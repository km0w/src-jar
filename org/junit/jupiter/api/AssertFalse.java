/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api;

import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import org.junit.jupiter.api.AssertionFailureBuilder;

class AssertFalse {
    private AssertFalse() {
    }

    static void assertFalse(boolean condition) {
        AssertFalse.assertFalse(condition, (String)null);
    }

    static void assertFalse(boolean condition, String message) {
        if (condition) {
            AssertFalse.failNotFalse(message);
        }
    }

    static void assertFalse(boolean condition, Supplier<String> messageSupplier) {
        if (condition) {
            AssertFalse.failNotFalse(messageSupplier);
        }
    }

    static void assertFalse(BooleanSupplier booleanSupplier) {
        AssertFalse.assertFalse(booleanSupplier.getAsBoolean(), (String)null);
    }

    static void assertFalse(BooleanSupplier booleanSupplier, String message) {
        AssertFalse.assertFalse(booleanSupplier.getAsBoolean(), message);
    }

    static void assertFalse(BooleanSupplier booleanSupplier, Supplier<String> messageSupplier) {
        AssertFalse.assertFalse(booleanSupplier.getAsBoolean(), messageSupplier);
    }

    private static void failNotFalse(Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).expected(false).actual(true).buildAndThrow();
    }
}

