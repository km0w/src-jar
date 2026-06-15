/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viarewind.api.type.chunk;

import com.viaversion.viarewind.api.type.chunk.ChunkType1_7_6;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.type.Type;
import io.netty.buffer.ByteBuf;
import java.util.zip.Deflater;

public class BulkChunkType1_7_6
extends Type<Chunk[]> {
    public static final BulkChunkType1_7_6 TYPE = new BulkChunkType1_7_6();

    public BulkChunkType1_7_6() {
        super(Chunk[].class);
    }

    @Override
    public Chunk[] read(ByteBuf byteBuf) {
        throw new UnsupportedOperationException();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void write(ByteBuf buffer, Chunk[] chunks) {
        int compressedSize;
        byte[] compressedData;
        int chunkCount = chunks.length;
        int[] addBitMasks = new int[chunkCount];
        int totalSize = 0;
        boolean anySkyLight = false;
        for (Chunk chunk : chunks) {
            if (!ChunkType1_7_6.hasSkyLight(chunk)) continue;
            anySkyLight = true;
            break;
        }
        for (int i2 = 0; i2 < chunkCount; ++i2) {
            Chunk chunk = chunks[i2];
            addBitMasks[i2] = ChunkType1_7_6.getAddBitMask(chunk);
            boolean biomes = chunk.isFullChunk() && chunk.getBiomeData() != null;
            totalSize += ChunkType1_7_6.calcSize(chunk.getBitmask(), addBitMasks[i2], anySkyLight, biomes);
        }
        byte[] data = new byte[totalSize];
        int offset = 0;
        for (int i3 = 0; i3 < chunkCount; ++i3) {
            Chunk chunk;
            chunk = chunks[i3];
            boolean biomes = chunk.isFullChunk() && chunk.getBiomeData() != null;
            offset = ChunkType1_7_6.serialize(chunk, data, offset, addBitMasks[i3], anySkyLight, biomes);
        }
        buffer.writeShort(chunkCount);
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
        buffer.writeBoolean(anySkyLight);
        buffer.writeBytes(compressedData, 0, compressedSize);
        for (int i4 = 0; i4 < chunkCount; ++i4) {
            Chunk chunk = chunks[i4];
            buffer.writeInt(chunk.getX());
            buffer.writeInt(chunk.getZ());
            buffer.writeShort(chunk.getBitmask());
            buffer.writeShort(addBitMasks[i4]);
        }
    }
}

