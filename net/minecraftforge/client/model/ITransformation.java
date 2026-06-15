/*
 * Decompiled with CFR 0.152.
 */
package net.minecraftforge.client.model;

import javax.vecmath.Matrix4fLOL;
import net.minecraft.util.EnumFacing;

public interface ITransformation {
    public Matrix4fLOL getMatrix();

    public EnumFacing rotate(EnumFacing var1);

    public int rotate(EnumFacing var1, int var2);
}

