/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.platform;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.ViaChannelHandler;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.exception.CancelDecoderException;
import com.viaversion.viaversion.exception.CancelEncoderException;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageCodec;
import java.util.List;

public class ViaCodecHandler
extends ByteToMessageCodec<ByteBuf>
implements ViaChannelHandler {
    public static final String NAME = "via-codec";
    protected final UserConnection connection;

    public ViaCodecHandler(UserConnection connection) {
        this.connection = connection;
    }

    @Override
    protected void encode(ChannelHandlerContext ctx, ByteBuf in, ByteBuf out) {
        if (!this.connection.checkOutgoingPacket()) {
            throw CancelEncoderException.generate(null);
        }
        out.writeBytes(in);
        if (this.connection.shouldTransformPacket()) {
            this.connection.transformOutgoing(out, CancelEncoderException::generate);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        if (!this.connection.checkIncomingPacket(in.readableBytes())) {
            throw CancelDecoderException.generate(null);
        }
        ByteBuf transformedBuf = ctx.alloc().buffer().writeBytes(in);
        try {
            if (this.connection.shouldTransformPacket()) {
                this.connection.transformIncoming(transformedBuf, CancelDecoderException::generate);
            }
            out.add(transformedBuf.retain());
        }
        finally {
            transformedBuf.release();
        }
    }

    @Override
    public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        try {
            super.write(ctx, msg, promise);
        }
        catch (Throwable e2) {
            if (!(e2 instanceof CancelCodecException)) {
                throw e2;
            }
            promise.setSuccess();
        }
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        block2: {
            try {
                super.channelRead(ctx, msg);
            }
            catch (Throwable e2) {
                if (e2 instanceof CancelCodecException) break block2;
                throw e2;
            }
        }
    }

    @Override
    public UserConnection connection() {
        return this.connection;
    }
}

