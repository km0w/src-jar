/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerRareBiome
extends GenLayer {
    public GenLayerRareBiome(long p_i45478_1_, GenLayer p_i45478_3_) {
        super(p_i45478_1_);
        this.parent = p_i45478_3_;
    }

    @Override
    public int[] getInts(int areaX, int areaY, int areaWidth, int areaHeight) {
        int[] aint = this.parent.getInts(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        int[] aint1 = IntCache.getIntCache(areaWidth * areaHeight);
        for (int i2 = 0; i2 < areaHeight; ++i2) {
            for (int j = 0; j < areaWidth; ++j) {
                this.initChunkSeed(j + areaX, i2 + areaY);
                int k = aint[j + 1 + (i2 + 1) * (areaWidth + 2)];
                if (this.nextInt(57) == 0) {
                    if (k == BiomeGenBase.plains.biomeID) {
                        aint1[j + i2 * areaWidth] = BiomeGenBase.plains.biomeID + 128;
                        continue;
                    }
                    aint1[j + i2 * areaWidth] = k;
                    continue;
                }
                aint1[j + i2 * areaWidth] = k;
            }
        }
        return aint1;
    }
}

