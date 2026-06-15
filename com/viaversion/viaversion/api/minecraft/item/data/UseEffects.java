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

@RecordComponents(value={@RecordComponents.Value(name="canSprint", type=boolean.class), @RecordComponents.Value(name="interactVibrations", type=boolean.class), @RecordComponents.Value(name="speedMultiplier", type=float.class)})
@NestMembers(value={1.class})
public final class UseEffects
extends J_L_Record {
    private final boolean canSprint;
    private final boolean interactVibrations;
    private final float speedMultiplier;
    public static final Type<UseEffects> TYPE = new Type<UseEffects>(UseEffects.class){

        @Override
        public UseEffects read(ByteBuf buffer) {
            boolean canSprint = Types.BOOLEAN.read(buffer);
            boolean interactVibrations = Types.BOOLEAN.read(buffer);
            float speedMultiplier = Types.FLOAT.readPrimitive(buffer);
            return new UseEffects(canSprint, interactVibrations, speedMultiplier);
        }

        @Override
        public void write(ByteBuf buffer, UseEffects value) {
            Types.BOOLEAN.write(buffer, (Boolean)value.canSprint());
            Types.BOOLEAN.write(buffer, (Boolean)value.interactVibrations());
            Types.FLOAT.writePrimitive(buffer, value.speedMultiplier());
        }

        @Override
        public void write(Ops ops, UseEffects value) {
            ops.writeMap(map2 -> map2.writeOptional("can_sprint", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$get$canSprint(), false).writeOptional("interact_vibrations", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$get$interactVibrations(), true).writeOptional("speed_multiplier", Types.FLOAT, Float.valueOf(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$get$speedMultiplier()), Float.valueOf(0.2f)));
        }
    };

    public UseEffects(boolean canSprint, boolean interactVibrations, float speedMultiplier) {
        this.canSprint = canSprint;
        this.interactVibrations = interactVibrations;
        this.speedMultiplier = speedMultiplier;
    }

    @Override
    public final String toString() {
        return UseEffects.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return UseEffects.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return UseEffects.jvmdowngrader$equals$equals(this, o);
    }

    public boolean canSprint() {
        return this.canSprint;
    }

    public boolean interactVibrations() {
        return this.interactVibrations;
    }

    public float speedMultiplier() {
        return this.speedMultiplier;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(UseEffects useEffects) {
        UseEffects useEffects2 = useEffects;
        return "UseEffects[" + "canSprint=" + useEffects.canSprint + ", " + "interactVibrations=" + useEffects.interactVibrations + ", " + "speedMultiplier=" + useEffects.speedMultiplier + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(UseEffects useEffects) {
        Object[] objectArray = new Object[]{useEffects.canSprint, useEffects.interactVibrations, Float.valueOf(useEffects.speedMultiplier)};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(UseEffects useEffects, Object object) {
        if (useEffects == object) {
            return true;
        }
        if (object != null && object instanceof UseEffects) {
            UseEffects useEffects2 = (UseEffects)object;
            if (useEffects.canSprint == useEffects2.canSprint && useEffects.interactVibrations == useEffects2.interactVibrations && useEffects.speedMultiplier == useEffects2.speedMultiplier) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$get$interactVibrations() {
        return this.interactVibrations;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$set$interactVibrations(boolean bl) {
        this.interactVibrations = bl;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$get$canSprint() {
        return this.canSprint;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$set$canSprint(boolean bl) {
        this.canSprint = bl;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$get$speedMultiplier() {
        return this.speedMultiplier;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_UseEffects$set$speedMultiplier(float f) {
        this.speedMultiplier = f;
    }
}

