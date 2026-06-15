/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.function.Supplier;
import org.junit.jupiter.api.AssertionFailureBuilder;
import org.junit.jupiter.api.AssertionUtils;
import org.junit.platform.commons.util.ReflectionUtils;

class AssertArrayEquals {
    private AssertArrayEquals() {
    }

    static void assertArrayEquals(boolean[] expected, boolean[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(boolean[] expected, boolean[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(boolean[] expected, boolean[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(char[] expected, char[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(char[] expected, char[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(char[] expected, char[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(byte[] expected, byte[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(byte[] expected, byte[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(byte[] expected, byte[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(short[] expected, short[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(short[] expected, short[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(short[] expected, short[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(int[] expected, int[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(int[] expected, int[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(int[] expected, int[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(long[] expected, long[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(long[] expected, long[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(long[] expected, long[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(float[] expected, float[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(float[] expected, float[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(float[] expected, float[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(float[] expected, float[] actual, float delta) {
        AssertArrayEquals.assertArrayEquals(expected, actual, delta, (String)null);
    }

    static void assertArrayEquals(float[] expected, float[] actual, float delta, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, delta, null, (Object)message);
    }

    static void assertArrayEquals(float[] expected, float[] actual, float delta, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, delta, null, messageSupplier);
    }

    static void assertArrayEquals(double[] expected, double[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(double[] expected, double[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, (Object)message);
    }

    static void assertArrayEquals(double[] expected, double[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, null, messageSupplier);
    }

    static void assertArrayEquals(double[] expected, double[] actual, double delta) {
        AssertArrayEquals.assertArrayEquals(expected, actual, delta, (String)null);
    }

    static void assertArrayEquals(double[] expected, double[] actual, double delta, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, delta, null, (Object)message);
    }

    static void assertArrayEquals(double[] expected, double[] actual, double delta, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, delta, null, messageSupplier);
    }

    static void assertArrayEquals(Object[] expected, Object[] actual) {
        AssertArrayEquals.assertArrayEquals(expected, actual, (String)null);
    }

    static void assertArrayEquals(Object[] expected, Object[] actual, String message) {
        AssertArrayEquals.assertArrayEquals(expected, actual, new ArrayDeque<Integer>(), (Object)message);
    }

    static void assertArrayEquals(Object[] expected, Object[] actual, Supplier<String> messageSupplier) {
        AssertArrayEquals.assertArrayEquals(expected, actual, new ArrayDeque<Integer>(), messageSupplier);
    }

    private static void assertArrayEquals(boolean[] expected, boolean[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (expected[i2] == actual[i2]) continue;
            AssertArrayEquals.failArraysNotEqual(expected[i2], actual[i2], AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(char[] expected, char[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (expected[i2] == actual[i2]) continue;
            AssertArrayEquals.failArraysNotEqual(Character.valueOf(expected[i2]), Character.valueOf(actual[i2]), AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(byte[] expected, byte[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (expected[i2] == actual[i2]) continue;
            AssertArrayEquals.failArraysNotEqual(expected[i2], actual[i2], AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(short[] expected, short[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (expected[i2] == actual[i2]) continue;
            AssertArrayEquals.failArraysNotEqual(expected[i2], actual[i2], AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(int[] expected, int[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (expected[i2] == actual[i2]) continue;
            AssertArrayEquals.failArraysNotEqual(expected[i2], actual[i2], AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(long[] expected, long[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (expected[i2] == actual[i2]) continue;
            AssertArrayEquals.failArraysNotEqual(expected[i2], actual[i2], AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(float[] expected, float[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (AssertionUtils.floatsAreEqual(expected[i2], actual[i2])) continue;
            AssertArrayEquals.failArraysNotEqual(Float.valueOf(expected[i2]), Float.valueOf(actual[i2]), AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(float[] expected, float[] actual, float delta, Deque<Integer> indexes, Object messageOrSupplier) {
        AssertionUtils.assertValidDelta(delta);
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (AssertionUtils.floatsAreEqual(expected[i2], actual[i2], delta)) continue;
            AssertArrayEquals.failArraysNotEqual(Float.valueOf(expected[i2]), Float.valueOf(actual[i2]), AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(double[] expected, double[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (AssertionUtils.doublesAreEqual(expected[i2], actual[i2])) continue;
            AssertArrayEquals.failArraysNotEqual(expected[i2], actual[i2], AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(double[] expected, double[] actual, double delta, Deque<Integer> indexes, Object messageOrSupplier) {
        AssertionUtils.assertValidDelta(delta);
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            if (AssertionUtils.doublesAreEqual(expected[i2], actual[i2], delta)) continue;
            AssertArrayEquals.failArraysNotEqual(expected[i2], actual[i2], AssertArrayEquals.nullSafeIndexes(indexes, i2), messageOrSupplier);
        }
    }

    private static void assertArrayEquals(Object[] expected, Object[] actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == actual) {
            return;
        }
        AssertArrayEquals.assertArraysNotNull(expected, actual, indexes, messageOrSupplier);
        AssertArrayEquals.assertArraysHaveSameLength(expected.length, actual.length, indexes, messageOrSupplier);
        for (int i2 = 0; i2 < expected.length; ++i2) {
            Object expectedElement = expected[i2];
            Object actualElement = actual[i2];
            if (expectedElement == actualElement) continue;
            indexes.addLast(i2);
            AssertArrayEquals.assertArrayElementsEqual(expectedElement, actualElement, indexes, messageOrSupplier);
            indexes.removeLast();
        }
    }

    private static void assertArrayElementsEqual(Object expected, Object actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected instanceof Object[] && actual instanceof Object[]) {
            AssertArrayEquals.assertArrayEquals((Object[])expected, (Object[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof byte[] && actual instanceof byte[]) {
            AssertArrayEquals.assertArrayEquals((byte[])expected, (byte[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof short[] && actual instanceof short[]) {
            AssertArrayEquals.assertArrayEquals((short[])expected, (short[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof int[] && actual instanceof int[]) {
            AssertArrayEquals.assertArrayEquals((int[])expected, (int[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof long[] && actual instanceof long[]) {
            AssertArrayEquals.assertArrayEquals((long[])expected, (long[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof char[] && actual instanceof char[]) {
            AssertArrayEquals.assertArrayEquals((char[])expected, (char[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof float[] && actual instanceof float[]) {
            AssertArrayEquals.assertArrayEquals((float[])expected, (float[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof double[] && actual instanceof double[]) {
            AssertArrayEquals.assertArrayEquals((double[])expected, (double[])actual, indexes, messageOrSupplier);
        } else if (expected instanceof boolean[] && actual instanceof boolean[]) {
            AssertArrayEquals.assertArrayEquals((boolean[])expected, (boolean[])actual, indexes, messageOrSupplier);
        } else if (!Objects.equals(expected, actual)) {
            if (expected == null && ReflectionUtils.isArray(actual)) {
                AssertArrayEquals.failExpectedArrayIsNull(indexes, messageOrSupplier);
            } else if (ReflectionUtils.isArray(expected) && actual == null) {
                AssertArrayEquals.failActualArrayIsNull(indexes, messageOrSupplier);
            } else {
                AssertArrayEquals.failArraysNotEqual(expected, actual, indexes, messageOrSupplier);
            }
        }
    }

    private static void assertArraysNotNull(Object expected, Object actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected == null) {
            AssertArrayEquals.failExpectedArrayIsNull(indexes, messageOrSupplier);
        }
        if (actual == null) {
            AssertArrayEquals.failActualArrayIsNull(indexes, messageOrSupplier);
        }
    }

    private static void failExpectedArrayIsNull(Deque<Integer> indexes, Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).reason("expected array was <null>" + AssertionUtils.formatIndexes(indexes)).buildAndThrow();
    }

    private static void failActualArrayIsNull(Deque<Integer> indexes, Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).reason("actual array was <null>" + AssertionUtils.formatIndexes(indexes)).buildAndThrow();
    }

    private static void assertArraysHaveSameLength(int expected, int actual, Deque<Integer> indexes, Object messageOrSupplier) {
        if (expected != actual) {
            AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).reason("array lengths differ" + AssertionUtils.formatIndexes(indexes)).expected(expected).actual(actual).buildAndThrow();
        }
    }

    private static void failArraysNotEqual(Object expected, Object actual, Deque<Integer> indexes, Object messageOrSupplier) {
        AssertionFailureBuilder.assertionFailure().message(messageOrSupplier).reason("array contents differ" + AssertionUtils.formatIndexes(indexes)).expected(expected).actual(actual).buildAndThrow();
    }

    private static Deque<Integer> nullSafeIndexes(Deque<Integer> indexes, int newIndex) {
        ArrayDeque<Integer> result2 = indexes != null ? indexes : new ArrayDeque<Integer>();
        result2.addLast(newIndex);
        return result2;
    }
}

