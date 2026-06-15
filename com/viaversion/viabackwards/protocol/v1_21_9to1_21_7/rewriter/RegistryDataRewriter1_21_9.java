/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viabackwards.api.BackwardsProtocol;
import com.viaversion.viabackwards.api.rewriters.BackwardsRegistryRewriter;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.storage.DimensionScaleStorage;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;

public final class RegistryDataRewriter1_21_9
extends BackwardsRegistryRewriter {
    public RegistryDataRewriter1_21_9(BackwardsProtocol<?, ?, ?, ?> protocol) {
        super(protocol);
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

