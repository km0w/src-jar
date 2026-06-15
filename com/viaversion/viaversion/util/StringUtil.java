/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.util;

public final class StringUtil {
    public static String forLogging(Object o) {
        return StringUtil.forLogging(String.valueOf(o));
    }

    public static String forLogging(String s) {
        StringBuilder builder = new StringBuilder(s.length());
        int len = s.length();
        for (int i2 = 0; i2 < len; ++i2) {
            char c2 = s.charAt(i2);
            if (c2 == '\t' || c2 == '\n' || c2 == '\r') {
                builder.append(' ');
                continue;
            }
            if (Character.isISOControl(c2)) continue;
            builder.append(c2);
        }
        return builder.toString();
    }
}

