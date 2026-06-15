/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression;

import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;

public class CompressionEncoder
extends MessageToByteEncoder<ByteBuf> {
    private final Deflater deflater = new Deflater();
    private int threshold;

    public CompressionEncoder(int threshold) {
        this.threshold = threshold;
    }

    public void setThreshold(int threshold) {
        this.threshold = threshold;
    }

    @Override
    protected void encode(ChannelHandlerContext ctx, ByteBuf in, ByteBuf out) throws Exception {
        int frameLength = in.readableBytes();
        if (frameLength < this.threshold) {
            out.writeByte(0);
            out.writeBytes(in);
            return;
        }
        Types.VAR_INT.writePrimitive(out, frameLength);
        this.deflate(in, out);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void deflate(ByteBuf source2, ByteBuf destination) throws DataFormatException {
        ByteBuf temp = source2;
        if (!source2.hasArray()) {
            temp = ByteBufAllocator.DEFAULT.heapBuffer().writeBytes(source2);
        } else {
            source2.retain();
        }
        ByteBuf output = ByteBufAllocator.DEFAULT.heapBuffer();
        try {
            this.deflater.setInput(temp.array(), temp.arrayOffset() + temp.readerIndex(), temp.readableBytes());
            this.deflater.finish();
            while (!this.deflater.finished()) {
                output.ensureWritable(4096);
                output.writerIndex(output.writerIndex() + this.deflater.deflate(output.array(), output.arrayOffset() + output.writerIndex(), output.writableBytes()));
            }
            destination.writeBytes(output);
        }
        finally {
            output.release();
            temp.release();
            this.deflater.reset();
        }
    }
}

