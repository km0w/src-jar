/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.api.type.types.misc;

import ViaVersion.xyz.wagyourtail.jvmdg.j9.stub.java_base.J_U_Set;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.misc.TagType;
import java.util.Map;
import java.util.Set;

public class TextComponentTagType
extends TagType {
    private static final Set<String> BOOLEAN_KEYS = J_U_Set.of("bold", "italic", "underlined", "strikethrough", "obfuscated", "interpret");

    @Override
    public void write(Ops ops, Tag value) {
        if (value instanceof CompoundTag) {
            CompoundTag compoundTag = (CompoundTag)value;
            ops.writeMap(map2 -> {
                for (Map.Entry<String, Tag> entry : compoundTag.entrySet()) {
                    this.write((Ops.MapSerializer)map2, entry.getKey(), entry.getValue());
                }
            });
        } else {
            super.write(ops, value);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void write(Ops.MapSerializer map2, String key, Tag value) {
        if (value instanceof ByteTag) {
            ByteTag byteTag = (ByteTag)value;
            if (BOOLEAN_KEYS.contains(key)) {
                map2.write(key, Types.BOOLEAN, byteTag.asBoolean());
                return;
            }
        }
        map2.write(key, this, value);
    }
}

