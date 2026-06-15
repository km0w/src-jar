/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api;

import java.util.function.Supplier;
import org.junit.jupiter.api.AssertionFailureBuilder;

class AssertNotSame {
    private AssertNotSame() {
    }

    static void assertNotSame(Object unexpected, Object actual) {
        AssertNotSame.assertNotSame(unexpected, actual, (String)null);
    }

    static void assertNotSame(Object unexpected, Object actual, String message) {
        if (unexpected == actual) {
            AssertNotSame.failSame(actual, message);
        }
    }

    static void assertNotSame(Object unexpected, Object actual, Supplier<String> messageSupplier) {
        if (unexpected == actual) {
            AssertNotSame.failSame(actual, messageSupplier);
        }
    }

    private static void failSame(Object actual, Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).reason("expected: not same but was: <" + actual + ">").buildAndThrow();
    }
}

