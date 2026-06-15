/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.encoding;

import java.util.Map;
import org.apache.fontbox.encoding.Encoding;

public class BuiltInEncoding
extends Encoding {
    public BuiltInEncoding(Map<Integer, String> codeToName) {
        codeToName.forEach(this::addCharacterEncoding);
    }
}

