/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viarewind.protocol.v1_8to1_7_6_10.provider;

import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.storage.CompressionStatusTracker;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.providers.Provider;
import io.netty.channel.ChannelHandler;

public abstract class CompressionHandlerProvider
implements Provider {
    public abstract void setCompressionThreshold(UserConnection var1, int var2);

    public abstract void onTransformPacket(UserConnection var1);

    public abstract ChannelHandler getEncoder(Object var1, int var2);

    public abstract ChannelHandler getDecoder(Object var1, int var2);

    public boolean isRemoveCompression(UserConnection user) {
        return user.get(CompressionStatusTracker.class).removeCompression;
    }

    public void setRemoveCompression(UserConnection user, boolean enabled) {
        user.get(CompressionStatusTracker.class).removeCompression = enabled;
    }
}

