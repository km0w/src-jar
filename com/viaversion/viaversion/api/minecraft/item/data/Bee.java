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
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.minecraft.item.data.EntityData;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.ArrayType;
import com.viaversion.viaversion.util.Copyable;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="entityData", type=EntityData.class), @RecordComponents.Value(name="ticksInHive", type=int.class), @RecordComponents.Value(name="minTicksInHive", type=int.class)})
@NestMembers(value={2.class, 1.class})
public final class Bee
extends J_L_Record
implements Copyable {
    private final EntityData entityData;
    private final int ticksInHive;
    private final int minTicksInHive;
    public static final Type<Bee> TYPE1_20_5 = new Type<Bee>(Bee.class){

        @Override
        public Bee read(ByteBuf buffer) {
            CompoundTag entityData = (CompoundTag)Types.COMPOUND_TAG.read(buffer);
            int ticksInHive = Types.VAR_INT.readPrimitive(buffer);
            int minTicksInHive = Types.VAR_INT.readPrimitive(buffer);
            return new Bee(new EntityData(-1, entityData), ticksInHive, minTicksInHive);
        }

        @Override
        public void write(ByteBuf buffer, Bee value) {
            Types.COMPOUND_TAG.write(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$entityData().tag());
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$ticksInHive());
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$minTicksInHive());
        }

        @Override
        public void write(Ops ops, Bee value) {
            ops.writeMap(map2 -> map2.writeOptional("entity_data", Types.COMPOUND_TAG, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$entityData().tag(), new CompoundTag()).write("ticks_in_hive", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$ticksInHive()).write("min_ticks_in_hive", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$minTicksInHive()));
        }
    };
    public static final Type<Bee[]> ARRAY_TYPE1_20_5 = new ArrayType<Bee>(TYPE1_20_5);
    public static final Type<Bee> TYPE1_21_9 = new Type<Bee>(Bee.class){

        @Override
        public Bee read(ByteBuf buffer) {
            EntityData entityData = (EntityData)EntityData.TYPE.read(buffer);
            int ticksInHive = Types.VAR_INT.readPrimitive(buffer);
            int minTicksInHive = Types.VAR_INT.readPrimitive(buffer);
            return new Bee(entityData, ticksInHive, minTicksInHive);
        }

        @Override
        public void write(ByteBuf buffer, Bee value) {
            EntityData.TYPE.write(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$entityData());
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$ticksInHive());
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$minTicksInHive());
        }

        @Override
        public void write(Ops ops, Bee value) {
            ops.writeMap(map2 -> map2.write("entity_data", EntityData.TYPE, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$entityData()).write("ticks_in_hive", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$ticksInHive()).write("min_ticks_in_hive", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$minTicksInHive()));
        }
    };
    public static final Type<Bee[]> ARRAY_TYPE1_21_9 = new ArrayType<Bee>(TYPE1_21_9);

    public Bee(CompoundTag entityData, int ticksInHive, int minTicksInHive) {
        this(new EntityData(-1, entityData), ticksInHive, minTicksInHive);
    }

    public Bee(EntityData entityData, int ticksInHive, int minTicksInHive) {
        this.entityData = entityData;
        this.ticksInHive = ticksInHive;
        this.minTicksInHive = minTicksInHive;
    }

    @Override
    public Bee copy() {
        return new Bee(this.entityData.copy(), this.ticksInHive, this.minTicksInHive);
    }

    @Override
    public final String toString() {
        return Bee.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return Bee.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return Bee.jvmdowngrader$equals$equals(this, o);
    }

    public EntityData entityData() {
        return this.entityData;
    }

    public int ticksInHive() {
        return this.ticksInHive;
    }

    public int minTicksInHive() {
        return this.minTicksInHive;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(Bee bee) {
        Bee bee2 = bee;
        return "Bee[" + "entityData=" + bee.entityData + ", " + "ticksInHive=" + bee.ticksInHive + ", " + "minTicksInHive=" + bee.minTicksInHive + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(Bee bee) {
        Object[] objectArray = new Object[]{bee.entityData, bee.ticksInHive, bee.minTicksInHive};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(Bee bee, Object object) {
        if (bee == object) {
            return true;
        }
        if (object != null && object instanceof Bee) {
            Bee bee2 = (Bee)object;
            if (Objects.equals(bee.entityData, bee2.entityData) && bee.ticksInHive == bee2.ticksInHive && bee.minTicksInHive == bee2.minTicksInHive) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$ticksInHive() {
        return this.ticksInHive;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$set$ticksInHive(int n) {
        this.ticksInHive = n;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$minTicksInHive() {
        return this.minTicksInHive;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$set$minTicksInHive(int n) {
        this.minTicksInHive = n;
    }

    public /* synthetic */ EntityData jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$get$entityData() {
        return this.entityData;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Bee$set$entityData(EntityData entityData) {
        this.entityData = entityData;
    }
}

