/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api;

import java.util.function.Supplier;
import org.junit.jupiter.api.AssertionFailureBuilder;

class AssertSame {
    private AssertSame() {
    }

    static void assertSame(Object expected, Object actual) {
        AssertSame.assertSame(expected, actual, (String)null);
    }

    static void assertSame(Object expected, Object actual, String message) {
        if (expected != actual) {
            AssertSame.failNotSame(expected, actual, message);
        }
    }

    static void assertSame(Object expected, Object actual, Supplier<String> messageSupplier) {
        if (expected != actual) {
            AssertSame.failNotSame(expected, actual, messageSupplier);
        }
    }

    private static void failNotSame(Object expected, Object actual, Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).expected(expected).actual(actual).buildAndThrow();
    }
}

