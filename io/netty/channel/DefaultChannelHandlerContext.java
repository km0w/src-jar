/*
 * Decompiled with CFR 0.152.
 */
package io.netty.channel;

import io.netty.channel.AbstractChannelHandlerContext;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.DefaultChannelPipeline;
import io.netty.util.concurrent.EventExecutorGroup;

final class DefaultChannelHandlerContext
extends AbstractChannelHandlerContext {
    private final ChannelHandler handler;

    DefaultChannelHandlerContext(DefaultChannelPipeline pipeline, EventExecutorGroup group, String name, ChannelHandler handler2) {
        super(pipeline, group, name, DefaultChannelHandlerContext.isInbound(handler2), DefaultChannelHandlerContext.isOutbound(handler2));
        if (handler2 == null) {
            throw new NullPointerException("handler");
        }
        this.handler = handler2;
    }

    @Override
    public ChannelHandler handler() {
        return this.handler;
    }

    private static boolean isInbound(ChannelHandler handler2) {
        return handler2 instanceof ChannelInboundHandler;
    }

    private static boolean isOutbound(ChannelHandler handler2) {
        return handler2 instanceof ChannelOutboundHandler;
    }
}

