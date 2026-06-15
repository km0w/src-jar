/*
 * Decompiled with CFR 0.152.
 */
package org.apache.http.util;

public final class TextUtils {
    public static boolean isEmpty(CharSequence s) {
        if (s == null) {
            return true;
        }
        return s.length() == 0;
    }

    public static boolean isBlank(CharSequence s) {
        if (s == null) {
            return true;
        }
        for (int i2 = 0; i2 < s.length(); ++i2) {
            if (Character.isWhitespace(s.charAt(i2))) continue;
            return false;
        }
        return true;
    }
}

