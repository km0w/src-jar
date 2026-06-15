/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.api.minecraft;

import com.viaversion.viaversion.api.minecraft.BlockPosition;

public final class GlobalBlockPosition
extends BlockPosition {
    private final String dimension;

    public GlobalBlockPosition(String dimension, int x, int y, int z) {
        super(x, y, z);
        this.dimension = dimension;
    }

    public String dimension() {
        return this.dimension;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        GlobalBlockPosition position = (GlobalBlockPosition)o;
        if (this.x != position.x) {
            return false;
        }
        if (this.y != position.y) {
            return false;
        }
        if (this.z != position.z) {
            return false;
        }
        return this.dimension.equals(position.dimension);
    }

    @Override
    public int hashCode() {
        int result2 = this.dimension.hashCode();
        result2 = 31 * result2 + this.x;
        result2 = 31 * result2 + this.y;
        result2 = 31 * result2 + this.z;
        return result2;
    }

    @Override
    public String toString() {
        return GlobalBlockPosition.jvmdowngrader$concat$toString$1(this.dimension, this.x, this.y, this.z);
    }

    private static /* synthetic */ String jvmdowngrader$concat$toString$1(String string, int n, int n2, int n3) {
        return "GlobalBlockPosition{dimension='" + string + "', x=" + n + ", y=" + n2 + ", z=" + n3 + "}";
    }
}

