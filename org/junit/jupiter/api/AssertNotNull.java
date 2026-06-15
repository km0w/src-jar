/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api;

import java.util.function.Supplier;
import org.junit.jupiter.api.AssertionFailureBuilder;

class AssertNotNull {
    private AssertNotNull() {
    }

    static void assertNotNull(Object actual) {
        AssertNotNull.assertNotNull(actual, (String)null);
    }

    static void assertNotNull(Object actual, String message) {
        if (actual == null) {
            AssertNotNull.failNull(message);
        }
    }

    static void assertNotNull(Object actual, Supplier<String> messageSupplier) {
        if (actual == null) {
            AssertNotNull.failNull(messageSupplier);
        }
    }

    private static void failNull(Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).reason("expected: not <null>").buildAndThrow();
    }
}

