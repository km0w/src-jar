/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import java.util.Arrays;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="identifier", type=String.class), @RecordComponents.Value(name="entries", type=int[].class)})
public final class TagData
extends J_L_Record {
    private final String identifier;
    private final int[] entries;

    public TagData(String identifier, int[] entries2) {
        this.identifier = identifier;
        this.entries = entries2;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        TagData tagData = (TagData)o;
        if (!this.identifier.equals(tagData.identifier)) {
            return false;
        }
        return Arrays.equals(this.entries, tagData.entries);
    }

    @Override
    public int hashCode() {
        int result2 = this.identifier.hashCode();
        result2 = 31 * result2 + Arrays.hashCode(this.entries);
        return result2;
    }

    @Override
    public final String toString() {
        return TagData.jvmdowngrader$toString$toString(this);
    }

    public String identifier() {
        return this.identifier;
    }

    public int[] entries() {
        return this.entries;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(TagData tagData) {
        TagData tagData2 = tagData;
        return "TagData[" + "identifier=" + tagData.identifier + ", " + "entries=" + tagData.entries + "]";
    }
}

