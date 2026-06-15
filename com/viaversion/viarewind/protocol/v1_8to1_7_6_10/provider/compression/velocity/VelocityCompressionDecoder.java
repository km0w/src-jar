/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.natives.compression.VelocityCompressor
 */
package com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.velocity;

import com.velocitypowered.natives.compression.VelocityCompressor;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.CompressionDecoder;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import java.util.zip.DataFormatException;

public final class VelocityCompressionDecoder
extends CompressionDecoder {
    private final VelocityCompressor compressor;

    public VelocityCompressionDecoder(int threshold, VelocityCompressor compressor) {
        super(threshold);
        this.compressor = compressor;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected void inflate(ChannelHandlerContext ctx, ByteBuf source2, int outLength, List<Object> out) throws DataFormatException {
        ByteBuf output = ctx.alloc().buffer(outLength);
        try {
            this.compressor.inflate(source2, output, outLength);
            out.add(output.retain());
        }
        finally {
            output.release();
        }
    }
}

