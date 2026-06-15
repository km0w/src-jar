/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import java.util.Arrays;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="x", type=double.class), @RecordComponents.Value(name="y", type=double.class), @RecordComponents.Value(name="z", type=double.class)})
public final class Vector3d
extends J_L_Record {
    private final double x;
    private final double y;
    private final double z;
    public static final Vector3d ZERO = new Vector3d(0.0, 0.0, 0.0);

    public Vector3d(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    @Override
    public final String toString() {
        return Vector3d.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return Vector3d.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return Vector3d.jvmdowngrader$equals$equals(this, o);
    }

    public double x() {
        return this.x;
    }

    public double y() {
        return this.y;
    }

    public double z() {
        return this.z;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(Vector3d vector3d) {
        Vector3d vector3d2 = vector3d;
        return "Vector3d[" + "x=" + vector3d.x + ", " + "y=" + vector3d.y + ", " + "z=" + vector3d.z + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(Vector3d vector3d) {
        Object[] objectArray = new Object[]{vector3d.x, vector3d.y, vector3d.z};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(Vector3d vector3d, Object object) {
        if (vector3d == object) {
            return true;
        }
        if (object != null && object instanceof Vector3d) {
            Vector3d vector3d2 = (Vector3d)object;
            if (vector3d.x == vector3d2.x && vector3d.y == vector3d2.y && vector3d.z == vector3d2.z) {
                return true;
            }
        }
        return false;
    }
}

