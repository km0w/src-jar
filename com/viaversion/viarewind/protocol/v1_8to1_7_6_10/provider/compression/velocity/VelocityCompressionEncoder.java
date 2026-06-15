/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.natives.compression.VelocityCompressor
 */
package com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.velocity;

import com.velocitypowered.natives.compression.VelocityCompressor;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.CompressionEncoder;
import io.netty.buffer.ByteBuf;
import java.util.zip.DataFormatException;

public final class VelocityCompressionEncoder
extends CompressionEncoder {
    private final VelocityCompressor compressor;

    public VelocityCompressionEncoder(int threshold, VelocityCompressor compressor) {
        super(threshold);
        this.compressor = compressor;
    }

    @Override
    protected void deflate(ByteBuf source2, ByteBuf destination) throws DataFormatException {
        this.compressor.deflate(source2, destination);
    }
}

