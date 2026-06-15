/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="minRange", type=float.class), @RecordComponents.Value(name="maxRange", type=float.class), @RecordComponents.Value(name="minCreativeRange", type=float.class), @RecordComponents.Value(name="maxCreativeRange", type=float.class), @RecordComponents.Value(name="hitboxMargin", type=float.class), @RecordComponents.Value(name="mobFactor", type=float.class)})
@NestMembers(value={1.class})
public final class AttackRange
extends J_L_Record {
    private final float minRange;
    private final float maxRange;
    private final float minCreativeRange;
    private final float maxCreativeRange;
    private final float hitboxMargin;
    private final float mobFactor;
    public static final Type<AttackRange> TYPE = new Type<AttackRange>(AttackRange.class){

        @Override
        public AttackRange read(ByteBuf buffer) {
            float minRange = Types.FLOAT.readPrimitive(buffer);
            float maxRange = Types.FLOAT.readPrimitive(buffer);
            float minCreativeRange = Types.FLOAT.readPrimitive(buffer);
            float maxCreativeRange = Types.FLOAT.readPrimitive(buffer);
            float hitboxMargin = Types.FLOAT.readPrimitive(buffer);
            float mobFactor = Types.FLOAT.readPrimitive(buffer);
            return new AttackRange(minRange, maxRange, minCreativeRange, maxCreativeRange, hitboxMargin, mobFactor);
        }

        @Override
        public void write(ByteBuf buffer, AttackRange value) {
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$minRange());
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$maxRange());
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$minCreativeRange());
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$maxCreativeRange());
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$hitboxMargin());
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$mobFactor());
        }

        @Override
        public void write(Ops ops, AttackRange AttackRange2) {
            ops.writeMap(map2 -> map2.writeOptional("min_range", Types.FLOAT, Float.valueOf(AttackRange2.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$minRange()), Float.valueOf(0.0f)).writeOptional("max_range", Types.FLOAT, Float.valueOf(AttackRange2.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$maxRange()), Float.valueOf(3.0f)).writeOptional("min_creative_reach", Types.FLOAT, Float.valueOf(AttackRange2.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$minCreativeRange()), Float.valueOf(0.0f)).writeOptional("max_creative_reach", Types.FLOAT, Float.valueOf(AttackRange2.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$maxCreativeRange()), Float.valueOf(5.0f)).writeOptional("hitbox_margin", Types.FLOAT, Float.valueOf(AttackRange2.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$hitboxMargin()), Float.valueOf(0.3f)).writeOptional("mob_factor", Types.FLOAT, Float.valueOf(AttackRange2.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$mobFactor()), Float.valueOf(1.0f)));
        }
    };

    public AttackRange(float minRange, float maxRange, float minCreativeRange, float maxCreativeRange, float hitboxMargin, float mobFactor) {
        this.minRange = minRange;
        this.maxRange = maxRange;
        this.minCreativeRange = minCreativeRange;
        this.maxCreativeRange = maxCreativeRange;
        this.hitboxMargin = hitboxMargin;
        this.mobFactor = mobFactor;
    }

    @Override
    public final String toString() {
        return AttackRange.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return AttackRange.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return AttackRange.jvmdowngrader$equals$equals(this, o);
    }

    public float minRange() {
        return this.minRange;
    }

    public float maxRange() {
        return this.maxRange;
    }

    public float minCreativeRange() {
        return this.minCreativeRange;
    }

    public float maxCreativeRange() {
        return this.maxCreativeRange;
    }

    public float hitboxMargin() {
        return this.hitboxMargin;
    }

    public float mobFactor() {
        return this.mobFactor;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(AttackRange attackRange) {
        AttackRange attackRange2 = attackRange;
        return "AttackRange[" + "minRange=" + attackRange.minRange + ", " + "maxRange=" + attackRange.maxRange + ", " + "minCreativeRange=" + attackRange.minCreativeRange + ", " + "maxCreativeRange=" + attackRange.maxCreativeRange + ", " + "hitboxMargin=" + attackRange.hitboxMargin + ", " + "mobFactor=" + attackRange.mobFactor + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(AttackRange attackRange) {
        Object[] objectArray = new Object[]{Float.valueOf(attackRange.minRange), Float.valueOf(attackRange.maxRange), Float.valueOf(attackRange.minCreativeRange), Float.valueOf(attackRange.maxCreativeRange), Float.valueOf(attackRange.hitboxMargin), Float.valueOf(attackRange.mobFactor)};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(AttackRange attackRange, Object object) {
        if (attackRange == object) {
            return true;
        }
        if (object != null && object instanceof AttackRange) {
            AttackRange attackRange2 = (AttackRange)object;
            if (attackRange.minRange == attackRange2.minRange && attackRange.maxRange == attackRange2.maxRange && attackRange.minCreativeRange == attackRange2.minCreativeRange && attackRange.maxCreativeRange == attackRange2.maxCreativeRange && attackRange.hitboxMargin == attackRange2.hitboxMargin && attackRange.mobFactor == attackRange2.mobFactor) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$maxRange() {
        return this.maxRange;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$set$maxRange(float f) {
        this.maxRange = f;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$maxCreativeRange() {
        return this.maxCreativeRange;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$set$maxCreativeRange(float f) {
        this.maxCreativeRange = f;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$mobFactor() {
        return this.mobFactor;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$set$mobFactor(float f) {
        this.mobFactor = f;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$hitboxMargin() {
        return this.hitboxMargin;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$set$hitboxMargin(float f) {
        this.hitboxMargin = f;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$minRange() {
        return this.minRange;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$set$minRange(float f) {
        this.minRange = f;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$get$minCreativeRange() {
        return this.minCreativeRange;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_AttackRange$set$minCreativeRange(float f) {
        this.minCreativeRange = f;
    }
}

