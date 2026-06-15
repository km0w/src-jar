/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.storage;

import com.viaversion.viaversion.api.connection.StorableObject;
import java.util.HashMap;
import java.util.Map;

public final class DimensionScaleStorage
implements StorableObject {
    private final Map<Integer, Double> dimensionScales = new HashMap<Integer, Double>(4);

    public double getScale(int dimensionId) {
        return this.dimensionScales.getOrDefault(dimensionId, 1.0);
    }

    public void setScale(int dimensionId, double scale) {
        this.dimensionScales.put(dimensionId, scale);
    }
}

