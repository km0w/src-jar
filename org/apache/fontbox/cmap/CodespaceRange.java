/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.cmap;

public class CodespaceRange {
    private final int[] start;
    private final int[] end;
    private final int codeLength;

    public CodespaceRange(byte[] startBytes, byte[] endBytes) {
        byte[] correctedStartBytes = startBytes;
        if (startBytes.length != endBytes.length && startBytes.length == 1 && startBytes[0] == 0) {
            correctedStartBytes = new byte[endBytes.length];
        } else if (startBytes.length != endBytes.length) {
            throw new IllegalArgumentException("The start and the end values must not have different lengths.");
        }
        this.start = new int[correctedStartBytes.length];
        this.end = new int[endBytes.length];
        for (int i2 = 0; i2 < correctedStartBytes.length; ++i2) {
            this.start[i2] = correctedStartBytes[i2] & 0xFF;
            this.end[i2] = endBytes[i2] & 0xFF;
        }
        this.codeLength = endBytes.length;
    }

    public int getCodeLength() {
        return this.codeLength;
    }

    public boolean matches(byte[] code) {
        return this.isFullMatch(code, code.length);
    }

    public boolean isFullMatch(byte[] code, int codeLen) {
        if (this.codeLength != codeLen) {
            return false;
        }
        for (int i2 = 0; i2 < this.codeLength; ++i2) {
            int codeAsInt = code[i2] & 0xFF;
            if (codeAsInt >= this.start[i2] && codeAsInt <= this.end[i2]) continue;
            return false;
        }
        return true;
    }
}

