/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.extension;

class RepeatedTestDisplayNameFormatter {
    private final String pattern;
    private final String displayName;

    RepeatedTestDisplayNameFormatter(String pattern, String displayName) {
        this.pattern = pattern;
        this.displayName = displayName;
    }

    String format(int currentRepetition, int totalRepetitions) {
        return this.pattern.replace("{displayName}", this.displayName).replace("{currentRepetition}", String.valueOf(currentRepetition)).replace("{totalRepetitions}", String.valueOf(totalRepetitions));
    }
}

