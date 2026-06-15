/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.velocity.handlers;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.ViaInjector;
import com.viaversion.viaversion.platform.ViaDecodeHandler;
import com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;

@ChannelHandler.Sharable
public class VelocityDecodeHandler
extends ViaDecodeHandler {
    public VelocityDecodeHandler(UserConnection connection) {
        super(connection);
    }

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object event2) throws Exception {
        if (event2 == VelocityChannelInitializer.COMPRESSION_ENABLED_EVENT) {
            ViaInjector injector = Via.getManager().getInjector();
            ChannelPipeline pipeline = ctx.pipeline();
            ChannelHandler encoder = pipeline.remove(injector.getEncoderName());
            pipeline.addBefore("minecraft-encoder", injector.getEncoderName(), encoder);
            ChannelHandler decoder = pipeline.remove(injector.getDecoderName());
            pipeline.addBefore("minecraft-decoder", injector.getDecoderName(), decoder);
        }
        super.userEventTriggered(ctx, event2);
    }
}

