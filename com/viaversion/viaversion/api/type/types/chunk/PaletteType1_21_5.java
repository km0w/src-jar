/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.api.type.types.chunk;

import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.chunks.DataPaletteImpl;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.type.types.LongArrayType;
import com.viaversion.viaversion.api.type.types.chunk.PaletteType1_18;
import com.viaversion.viaversion.util.CompactArrayUtil;
import io.netty.buffer.ByteBuf;

public final class PaletteType1_21_5
extends PaletteType1_18 {
    public PaletteType1_21_5(PaletteType type, int globalPaletteBits) {
        super(type, globalPaletteBits);
    }

    @Override
    protected void readValues(ByteBuf buffer, int bitsPerValue, DataPaletteImpl palette) {
        if (bitsPerValue == 0) {
            return;
        }
        char valuesPerLong = (char)(64 / bitsPerValue);
        int expectedLength = (this.type.size() + valuesPerLong - 1) / valuesPerLong;
        long[] values2 = LongArrayType.readFixedLength(buffer, expectedLength);
        if (values2.length != 0) {
            CompactArrayUtil.iterateCompactArrayWithPadding(bitsPerValue, this.type.size(), values2, bitsPerValue == this.globalPaletteBits ? palette::setIdAt : palette::setPaletteIndexAt);
        }
    }

    @Override
    protected void writeValues(ByteBuf buffer, DataPalette palette, int bitsPerValue) {
        if (bitsPerValue == 0) {
            return;
        }
        long[] values2 = CompactArrayUtil.createCompactArrayWithPadding(bitsPerValue, this.type.size(), bitsPerValue == this.globalPaletteBits ? palette::idAt : palette::paletteIndexAt);
        LongArrayType.writeFixedLength(buffer, values2);
    }

    @Override
    protected int serializedValuesSize(int values2) {
        return 8 * values2;
    }
}

