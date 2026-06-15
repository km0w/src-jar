/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.api.type.types.math;

import com.viaversion.viaversion.api.minecraft.Vector3d;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.MathUtil;
import io.netty.buffer.ByteBuf;

public class MovementVectorType
extends Type<Vector3d> {
    private static final double MAX_QUANTIZED_VALUE = 32766.0;
    private static final int SCALE_BITS = 2;
    private static final int SCALE_BITS_MASK = 3;
    private static final int CONTINUATION_FLAG = 4;
    private static final double ABS_MAX_VALUE = 1.7179869183E10;
    private static final double ABS_MIN_VALUE = 3.051944088384301E-5;

    public MovementVectorType() {
        super(Vector3d.class);
    }

    @Override
    public Vector3d read(ByteBuf buffer) {
        short first2 = Types.UNSIGNED_BYTE.read(buffer);
        if (first2 == 0) {
            return Vector3d.ZERO;
        }
        short second2 = Types.UNSIGNED_BYTE.read(buffer);
        long remaining = Types.UNSIGNED_INT.read(buffer);
        long packed = remaining << 16 | (long)(second2 << 8) | (long)first2;
        long scale = first2 & 3;
        if ((first2 & 4) != 0) {
            scale |= ((long)Types.VAR_INT.readPrimitive(buffer) & 0xFFFFFFFFL) << 2;
        }
        return new Vector3d(this.unpack(packed >> 3) * (double)scale, this.unpack(packed >> 18) * (double)scale, this.unpack(packed >> 33) * (double)scale);
    }

    @Override
    public void write(ByteBuf buffer, Vector3d vec) {
        double x = this.sanitize(vec.x());
        double y = this.sanitize(vec.y());
        double z = this.sanitize(vec.z());
        double maxPart = Math.max(Math.abs(x), Math.max(Math.abs(y), Math.abs(z)));
        if (maxPart < 3.051944088384301E-5) {
            buffer.writeByte(0);
            return;
        }
        long scale = MathUtil.ceilLong(maxPart);
        boolean scaleTooLargeForBits = (scale & 3L) != scale;
        long scaleBits = scaleTooLargeForBits ? scale & 3L | 4L : scale;
        long packed = scaleBits | this.pack(x / (double)scale) << 3 | this.pack(y / (double)scale) << 18 | this.pack(z / (double)scale) << 33;
        buffer.writeByte((byte)packed);
        buffer.writeByte((byte)(packed >> 8));
        buffer.writeInt((int)(packed >> 16));
        if (scaleTooLargeForBits) {
            Types.VAR_INT.writePrimitive(buffer, (int)(scale >> 2));
        }
    }

    private double sanitize(double value) {
        return Double.isNaN(value) ? 0.0 : MathUtil.clamp(value, -1.7179869183E10, 1.7179869183E10);
    }

    private long pack(double value) {
        double shifted = value * 0.5 + 0.5;
        return Math.round(shifted * 32766.0);
    }

    private double unpack(long value) {
        double clamped = Math.min((double)(value & 0x7FFFL), 32766.0);
        return clamped * 2.0 / 32766.0 - 1.0;
    }
}

