/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.protocols.v1_21_7to1_21_9.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.storage.DimensionScaleStorage;
import com.viaversion.viaversion.rewriter.RegistryDataRewriter;
import com.viaversion.viaversion.util.Key;

public final class RegistryDataRewriter1_21_9
extends RegistryDataRewriter {
    public RegistryDataRewriter1_21_9(Protocol<?, ?, ?, ?> protocol) {
        super(protocol);
    }

    @Override
    protected void handleParticleData(CompoundTag particleData) {
        String type = particleData.getString("type");
        if (type != null && Key.stripMinecraftNamespace(type).equals("flash")) {
            particleData.putInt("color", -1);
        }
        super.handleParticleData(particleData);
    }

    @Override
    public void trackDimensionAndBiomes(UserConnection connection, String registryKey, RegistryEntry[] entries2) {
        super.trackDimensionAndBiomes(connection, registryKey, entries2);
        if (!registryKey.equals("dimension_type")) {
            return;
        }
        DimensionScaleStorage dimensionScaleStorage = connection.get(DimensionScaleStorage.class);
        for (int i2 = 0; i2 < entries2.length; ++i2) {
            RegistryEntry entry = entries2[i2];
            CompoundTag dimension = (CompoundTag)entry.tag();
            if (dimension == null) continue;
            double coordinateScale = dimension.getDouble("coordinate_scale", 1.0);
            dimensionScaleStorage.setScale(i2, coordinateScale);
        }
    }
}

