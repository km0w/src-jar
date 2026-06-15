/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.type.types.math;

import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={OptionalBlockPositionType.class})
public class BlockPositionType1_14
extends Type<BlockPosition> {
    public BlockPositionType1_14() {
        super(BlockPosition.class);
    }

    @Override
    public BlockPosition read(ByteBuf buffer) {
        long val2 = buffer.readLong();
        long x = val2 >> 38;
        long y = val2 << 52 >> 52;
        long z = val2 << 26 >> 38;
        return new BlockPosition((int)x, (int)y, (int)z);
    }

    @Override
    public void write(ByteBuf buffer, BlockPosition object) {
        buffer.writeLong(((long)object.x() & 0x3FFFFFFL) << 38 | (long)(object.y() & 0xFFF) | ((long)object.z() & 0x3FFFFFFL) << 12);
    }

    @Override
    public void write(Ops ops, BlockPosition value) {
        ops.write(Types.INT_ARRAY_PRIMITIVE, new int[]{value.x(), value.y(), value.z()});
    }

    @NestHost(value=BlockPositionType1_14.class)
    public static final class OptionalBlockPositionType
    extends OptionalType<BlockPosition> {
        public OptionalBlockPositionType() {
            super(Types.BLOCK_POSITION1_14);
        }
    }
}

