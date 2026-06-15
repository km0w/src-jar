/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.natives.compression.VelocityCompressor
 *  com.velocitypowered.natives.compression.VelocityCompressorFactory
 *  com.velocitypowered.natives.util.Natives
 */
package com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression;

import com.velocitypowered.natives.compression.VelocityCompressor;
import com.velocitypowered.natives.compression.VelocityCompressorFactory;
import com.velocitypowered.natives.util.Natives;
import com.viaversion.viarewind.ViaRewind;
import com.viaversion.viarewind.api.minecraft.netty.EmptyChannelHandler;
import com.viaversion.viarewind.api.minecraft.netty.ForwardMessageToByteEncoder;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.CompressionHandlerProvider;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.CompressionDecoder;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.CompressionEncoder;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.velocity.VelocityCompressionDecoder;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider.compression.velocity.VelocityCompressionEncoder;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;

public class TrackingCompressionHandlerProvider
extends CompressionHandlerProvider {
    private static boolean velocityNatives;

    @Override
    public void setCompressionThreshold(UserConnection user, int threshold) {
        String compressHandlerName;
        CompressionEncoder encoder;
        ChannelPipeline pipeline = user.getChannel().pipeline();
        if (!user.isClientSide() || threshold < 0) {
            this.setRemoveCompression(user, true);
            return;
        }
        VelocityCompressor compressor = null;
        if (velocityNatives) {
            compressor = ((VelocityCompressorFactory)Natives.compress.get()).create(-1);
        }
        if ((encoder = (CompressionEncoder)pipeline.get(compressHandlerName = ViaRewind.getPlatform().compressHandlerName())) != null) {
            encoder.setThreshold(threshold);
        } else {
            pipeline.addBefore(Via.getManager().getInjector().getEncoderName(), compressHandlerName, this.getEncoder(compressor, threshold));
        }
        String decompressHandlerName = ViaRewind.getPlatform().decompressHandlerName();
        CompressionDecoder decoder = (CompressionDecoder)pipeline.get(decompressHandlerName);
        if (decoder != null) {
            decoder.setThreshold(threshold);
        } else {
            pipeline.addBefore(Via.getManager().getInjector().getDecoderName(), decompressHandlerName, this.getDecoder(compressor, threshold));
        }
    }

    @Override
    public void onTransformPacket(UserConnection user) {
        if (this.isRemoveCompression(user)) {
            ChannelPipeline pipeline = user.getChannel().pipeline();
            String compressor = null;
            String decompressor = null;
            if (pipeline.get(ViaRewind.getPlatform().compressHandlerName()) != null) {
                compressor = ViaRewind.getPlatform().compressHandlerName();
                decompressor = ViaRewind.getPlatform().decompressHandlerName();
            }
            if (compressor == null) {
                throw new IllegalStateException("Couldn't remove compression for 1.7!");
            }
            pipeline.replace(decompressor, decompressor, (ChannelHandler)new EmptyChannelHandler());
            pipeline.replace(compressor, compressor, (ChannelHandler)new ForwardMessageToByteEncoder());
            this.setRemoveCompression(user, false);
        }
    }

    @Override
    public ChannelHandler getEncoder(Object compressor, int threshold) {
        if (velocityNatives) {
            return new VelocityCompressionEncoder(threshold, (VelocityCompressor)compressor);
        }
        return new CompressionEncoder(threshold);
    }

    @Override
    public ChannelHandler getDecoder(Object compressor, int threshold) {
        if (velocityNatives) {
            return new VelocityCompressionDecoder(threshold, (VelocityCompressor)compressor);
        }
        return new CompressionDecoder(threshold);
    }

    static {
        try {
            Class.forName("com.velocitypowered.natives.compression.VelocityCompressor");
            velocityNatives = true;
        }
        catch (ClassNotFoundException ignored) {
            velocityNatives = false;
        }
    }
}

