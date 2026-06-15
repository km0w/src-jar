/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viarewind.api.type.chunk;

import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.type.Type;
import io.netty.buffer.ByteBuf;
import java.util.zip.Deflater;

public class ChunkType1_7_6
extends Type<Chunk> {
    public static final ChunkType1_7_6 TYPE = new ChunkType1_7_6();

    public ChunkType1_7_6() {
        super(Chunk.class);
    }

    @Override
    public Chunk read(ByteBuf byteBuf) {
        throw new UnsupportedOperationException();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void write(ByteBuf buffer, Chunk chunk) {
        int compressedSize;
        byte[] compressedData;
        int bitmask = chunk.getBitmask();
        int addBitmask = ChunkType1_7_6.getAddBitMask(chunk);
        boolean hasSkyLight = ChunkType1_7_6.hasSkyLight(chunk);
        boolean biomes = chunk.isFullChunk() && chunk.getBiomeData() != null;
        int size = ChunkType1_7_6.calcSize(bitmask, addBitmask, hasSkyLight, biomes);
        byte[] data = new byte[size];
        ChunkType1_7_6.serialize(chunk, data, 0, addBitmask, hasSkyLight, biomes);
        buffer.writeInt(chunk.getX());
        buffer.writeInt(chunk.getZ());
        buffer.writeBoolean(chunk.isFullChunk());
        buffer.writeShort(bitmask);
        buffer.writeShort(addBitmask);
        Deflater deflater = new Deflater();
        try {
            deflater.setInput(data, 0, data.length);
            deflater.finish();
            compressedData = new byte[data.length];
            compressedSize = deflater.deflate(compressedData);
        }
        finally {
            deflater.end();
        }
        buffer.writeInt(compressedSize);
        buffer.writeBytes(compressedData, 0, compressedSize);
    }

    public static int serialize(Chunk chunk, byte[] output, int offset, int addBitmask, boolean writeSkyLight, boolean biomes) {
        int j;
        DataPalette palette;
        ChunkSection section;
        int i2;
        ChunkSection[] sections = chunk.getSections();
        int bitmask = chunk.getBitmask();
        for (i2 = 0; i2 < 16; ++i2) {
            if ((bitmask & 1 << i2) == 0) continue;
            section = sections[i2];
            palette = section.palette(PaletteType.BLOCKS);
            for (j = 0; j < 4096; ++j) {
                int block = palette.idAt(j);
                output[offset++] = (byte)(block >> 4 & 0xFF);
            }
        }
        for (i2 = 0; i2 < 16; ++i2) {
            if ((bitmask & 1 << i2) == 0) continue;
            section = sections[i2];
            palette = section.palette(PaletteType.BLOCKS);
            for (j = 0; j < 4096; j += 2) {
                int meta1 = palette.idAt(j) & 0xF;
                int meta2 = palette.idAt(j + 1) & 0xF;
                output[offset++] = (byte)(meta1 | meta2 << 4);
            }
        }
        for (i2 = 0; i2 < 16; ++i2) {
            if ((bitmask & 1 << i2) == 0) continue;
            byte[] blockLight = sections[i2].getLight().getBlockLight();
            System.arraycopy(blockLight, 0, output, offset, 2048);
            offset += 2048;
        }
        if (writeSkyLight) {
            for (i2 = 0; i2 < 16; ++i2) {
                if ((bitmask & 1 << i2) == 0) continue;
                if (sections[i2].getLight().hasSkyLight()) {
                    byte[] skyLight = sections[i2].getLight().getSkyLight();
                    System.arraycopy(skyLight, 0, output, offset, 2048);
                }
                offset += 2048;
            }
        }
        if (addBitmask != 0) {
            for (i2 = 0; i2 < 16; ++i2) {
                if ((bitmask & 1 << i2) == 0 || (addBitmask & 1 << i2) == 0) continue;
                section = sections[i2];
                palette = section.palette(PaletteType.BLOCKS);
                for (j = 0; j < 4096; j += 2) {
                    int add1 = palette.idAt(j) >> 12 & 0xF;
                    int add2 = palette.idAt(j + 1) >> 12 & 0xF;
                    output[offset++] = (byte)(add1 | add2 << 4);
                }
            }
        }
        if (biomes && chunk.getBiomeData() != null) {
            int[] biomeData;
            for (int biome : biomeData = chunk.getBiomeData()) {
                output[offset++] = (byte)biome;
            }
        }
        return offset;
    }

    public static int calcSize(int bitmask, int addBitmask, boolean hasSkyLight, boolean biomes) {
        int size = 0;
        int sections = Integer.bitCount(bitmask);
        size += sections * 4096;
        size += sections * 2048;
        size += sections * 2048;
        if (hasSkyLight) {
            size += sections * 2048;
        }
        if (addBitmask != 0) {
            size += Integer.bitCount(addBitmask) * 2048;
        }
        if (biomes) {
            size += 256;
        }
        return size;
    }

    public static int getAddBitMask(Chunk chunk) {
        int addBitMask = 0;
        block0: for (int i2 = 0; i2 < 16; ++i2) {
            if ((chunk.getBitmask() & 1 << i2) == 0) continue;
            ChunkSection section = chunk.getSections()[i2];
            DataPalette palette = section.palette(PaletteType.BLOCKS);
            for (int j = 0; j < 4096; ++j) {
                int id = palette.idAt(j);
                if (id >> 12 == 0) continue;
                addBitMask |= 1 << i2;
                continue block0;
            }
        }
        return addBitMask;
    }

    public static boolean hasSkyLight(Chunk chunk) {
        for (ChunkSection section : chunk.getSections()) {
            if (section == null || !section.getLight().hasSkyLight()) continue;
            return true;
        }
        return false;
    }
}

