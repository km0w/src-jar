/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api;

import java.util.function.Supplier;
import org.junit.jupiter.api.AssertionFailureBuilder;

class AssertNull {
    private AssertNull() {
    }

    static void assertNull(Object actual) {
        AssertNull.assertNull(actual, (String)null);
    }

    static void assertNull(Object actual, String message) {
        if (actual != null) {
            AssertNull.failNotNull(actual, message);
        }
    }

    static void assertNull(Object actual, Supplier<String> messageSupplier) {
        if (actual != null) {
            AssertNull.failNotNull(actual, messageSupplier);
        }
    }

    private static void failNotNull(Object actual, Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).expected(null).actual(actual).buildAndThrow();
    }
}

