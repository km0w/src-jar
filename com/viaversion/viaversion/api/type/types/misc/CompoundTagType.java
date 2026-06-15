/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.misc.NamedCompoundTagType;
import io.netty.buffer.ByteBuf;
import java.io.IOException;
import java.util.Map;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={OptionalCompoundTagType.class})
public class CompoundTagType
extends Type<CompoundTag> {
    private final int maxBytes;

    public CompoundTagType() {
        this(true);
    }

    public CompoundTagType(boolean limitMaxBytes) {
        super(CompoundTag.class);
        this.maxBytes = limitMaxBytes ? 0x200000 : Integer.MAX_VALUE;
    }

    @Override
    public CompoundTag read(ByteBuf buffer) {
        try {
            return NamedCompoundTagType.read(buffer, this.maxBytes, false);
        }
        catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override
    public void write(ByteBuf buffer, CompoundTag object) {
        try {
            NamedCompoundTagType.write(buffer, object, null);
        }
        catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override
    public void write(Ops ops, CompoundTag value) {
        ops.writeMap(map2 -> {
            for (Map.Entry<String, Tag> entry : value.entrySet()) {
                map2.write(entry.getKey(), Types.TAG, entry.getValue());
            }
        });
    }

    @NestHost(value=CompoundTagType.class)
    public static final class OptionalCompoundTagType
    extends OptionalType<CompoundTag> {
        private OptionalCompoundTagType(Type<CompoundTag> tagType) {
            super(tagType);
        }

        public static OptionalCompoundTagType type() {
            return new OptionalCompoundTagType(Types.COMPOUND_TAG);
        }

        public static OptionalCompoundTagType trustedType() {
            return new OptionalCompoundTagType(Types.TRUSTED_COMPOUND_TAG);
        }
    }
}

