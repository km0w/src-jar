/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.update;

import com.google.common.base.Joiner;
import java.util.Arrays;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Version
implements Comparable<Version> {
    private static final Pattern semVer = Pattern.compile("(?<a>0|[1-9]\\d*)\\.(?<b>0|[1-9]\\d*)(?:\\.(?<c>0|[1-9]\\d*))?(?:-(?<tag>[A-z0-9.-]*))?");
    private final int[] parts = new int[3];
    private final String tag;

    public Version(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Version can not be null");
        }
        Matcher matcher = semVer.matcher(value);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid version format");
        }
        this.parts[0] = Integer.parseInt(matcher.group("a"));
        this.parts[1] = Integer.parseInt(matcher.group("b"));
        this.parts[2] = matcher.group("c") == null ? 0 : Integer.parseInt(matcher.group("c"));
        this.tag = matcher.group("tag") == null ? "" : matcher.group("tag");
    }

    public static int compare(Version verA, Version verB) {
        if (verA == verB) {
            return 0;
        }
        if (verA == null) {
            return -1;
        }
        if (verB == null) {
            return 1;
        }
        int max = Math.max(verA.parts.length, verB.parts.length);
        for (int i2 = 0; i2 < max; ++i2) {
            int partB;
            int partA = i2 < verA.parts.length ? verA.parts[i2] : 0;
            int n = partB = i2 < verB.parts.length ? verB.parts[i2] : 0;
            if (partA < partB) {
                return -1;
            }
            if (partA <= partB) continue;
            return 1;
        }
        if (verA.tag.isEmpty() && !verB.tag.isEmpty()) {
            return 1;
        }
        if (!verA.tag.isEmpty() && verB.tag.isEmpty()) {
            return -1;
        }
        return 0;
    }

    public static boolean equals(Version verA, Version verB) {
        return verA == verB || verA != null && verB != null && Version.compare(verA, verB) == 0;
    }

    public String toString() {
        Object[] split = new String[this.parts.length];
        for (int i2 = 0; i2 < this.parts.length; ++i2) {
            split[i2] = String.valueOf(this.parts[i2]);
        }
        return Version.jvmdowngrader$concat$toString$1(Joiner.on(".").join(split), !this.tag.isEmpty() ? Version.jvmdowngrader$concat$toString$1(this.tag) : "");
    }

    @Override
    public int compareTo(Version that) {
        return Version.compare(this, that);
    }

    public boolean equals(Object that) {
        Version version;
        return that instanceof Version && Version.equals(this, version = (Version)that);
    }

    public int hashCode() {
        int result2 = Objects.hash(this.tag);
        result2 = 31 * result2 + Arrays.hashCode(this.parts);
        return result2;
    }

    public String getTag() {
        return this.tag;
    }

    private static /* synthetic */ String jvmdowngrader$concat$toString$1(String string) {
        return "-" + string;
    }

    private static /* synthetic */ String jvmdowngrader$concat$toString$1(String string, String string2) {
        return string + string2;
    }
}

