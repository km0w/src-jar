/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.minecraft.item.data.EnumTypes;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.misc.HolderSetType;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.Rewritable;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="equipmentSlot", type=int.class), @RecordComponents.Value(name="soundEvent", type=Holder.class), @RecordComponents.Value(name="model", type=String.class), @RecordComponents.Value(name="cameraOverlay", type=String.class), @RecordComponents.Value(name="allowedEntities", type=HolderSet.class), @RecordComponents.Value(name="dispensable", type=boolean.class), @RecordComponents.Value(name="swappable", type=boolean.class), @RecordComponents.Value(name="damageOnHurt", type=boolean.class), @RecordComponents.Value(name="equipOnInteract", type=boolean.class), @RecordComponents.Value(name="canBeSheared", type=boolean.class), @RecordComponents.Value(name="shearingSound", type=Holder.class)})
@NestMembers(value={3.class, 2.class, 1.class})
public final class Equippable
extends J_L_Record
implements Rewritable {
    private final int equipmentSlot;
    private final Holder<SoundEvent> soundEvent;
    private final @Nullable String model;
    private final @Nullable String cameraOverlay;
    private final @Nullable HolderSet allowedEntities;
    private final boolean dispensable;
    private final boolean swappable;
    private final boolean damageOnHurt;
    private final boolean equipOnInteract;
    private final boolean canBeSheared;
    private final Holder<SoundEvent> shearingSound;
    public static final Type<Equippable> TYPE1_21_2 = new Type<Equippable>(Equippable.class){

        @Override
        public Equippable read(ByteBuf buffer) {
            int equipmentSlot = Types.VAR_INT.readPrimitive(buffer);
            Object soundEvent = Types.SOUND_EVENT.read(buffer);
            String model = (String)Types.OPTIONAL_STRING.read(buffer);
            String cameraOverlay = (String)Types.OPTIONAL_STRING.read(buffer);
            HolderSet allowedEntities = (HolderSet)Types.OPTIONAL_HOLDER_SET.read(buffer);
            boolean dispensable = buffer.readBoolean();
            boolean swappable = buffer.readBoolean();
            boolean damageOnHurt = buffer.readBoolean();
            return new Equippable(equipmentSlot, (Holder<SoundEvent>)soundEvent, model, cameraOverlay, allowedEntities, dispensable, swappable, damageOnHurt);
        }

        @Override
        public void write(ByteBuf buffer, Equippable value) {
            Types.VAR_INT.writePrimitive(buffer, value.equipmentSlot());
            Types.SOUND_EVENT.write(buffer, value.soundEvent());
            Types.OPTIONAL_STRING.write(buffer, value.model());
            Types.OPTIONAL_STRING.write(buffer, value.cameraOverlay());
            Types.OPTIONAL_HOLDER_SET.write(buffer, value.allowedEntities());
            buffer.writeBoolean(value.dispensable());
            buffer.writeBoolean(value.swappable());
            buffer.writeBoolean(value.damageOnHurt());
        }
    };
    public static final Type<Equippable> TYPE1_21_5 = new Type<Equippable>(Equippable.class){

        @Override
        public Equippable read(ByteBuf buffer) {
            int equipmentSlot = Types.VAR_INT.readPrimitive(buffer);
            Object soundEvent = Types.SOUND_EVENT.read(buffer);
            String model = (String)Types.OPTIONAL_STRING.read(buffer);
            String cameraOverlay = (String)Types.OPTIONAL_STRING.read(buffer);
            HolderSet allowedEntities = (HolderSet)Types.OPTIONAL_HOLDER_SET.read(buffer);
            boolean dispensable = buffer.readBoolean();
            boolean swappable = buffer.readBoolean();
            boolean damageOnHurt = buffer.readBoolean();
            boolean equipOnInteract = buffer.readBoolean();
            return new Equippable(equipmentSlot, (Holder<SoundEvent>)soundEvent, model, cameraOverlay, allowedEntities, dispensable, swappable, damageOnHurt, equipOnInteract);
        }

        @Override
        public void write(ByteBuf buffer, Equippable value) {
            Types.VAR_INT.writePrimitive(buffer, value.equipmentSlot());
            Types.SOUND_EVENT.write(buffer, value.soundEvent());
            Types.OPTIONAL_STRING.write(buffer, value.model());
            Types.OPTIONAL_STRING.write(buffer, value.cameraOverlay());
            Types.OPTIONAL_HOLDER_SET.write(buffer, value.allowedEntities());
            buffer.writeBoolean(value.dispensable());
            buffer.writeBoolean(value.swappable());
            buffer.writeBoolean(value.damageOnHurt());
            buffer.writeBoolean(value.equipOnInteract());
        }

        @Override
        public void write(Ops ops, Equippable value) {
            Holder<int> defaultEquipSound = Holder.of(ops.context().registryAccess().id(MappingData.MappingType.SOUND, "item.armor.equip_generic"));
            ops.writeMap(map2 -> map2.write("slot", EnumTypes.EQUIPMENT_SLOT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$equipmentSlot()).writeOptional("equip_sound", Types.SOUND_EVENT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$soundEvent(), defaultEquipSound).writeOptional("asset_id", Types.IDENTIFIER, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$model() != null ? Key.of(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$model()) : null).writeOptional("camera_overlay", Types.IDENTIFIER, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$cameraOverlay() != null ? Key.of(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$cameraOverlay()) : null).writeOptional("allowed_entities", new HolderSetType(MappingData.MappingType.ENTITY_TYPE), value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$allowedEntities()).writeOptional("dispensable", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$dispensable(), true).writeOptional("swappable", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$swappable(), true).writeOptional("damage_on_hurt", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$damageOnHurt(), true).writeOptional("equip_on_interact", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$equipOnInteract(), false));
        }
    };
    public static final Type<Equippable> TYPE1_21_6 = new Type<Equippable>(Equippable.class){

        @Override
        public Equippable read(ByteBuf buffer) {
            int equipmentSlot = Types.VAR_INT.readPrimitive(buffer);
            Object soundEvent = Types.SOUND_EVENT.read(buffer);
            String model = (String)Types.OPTIONAL_STRING.read(buffer);
            String cameraOverlay = (String)Types.OPTIONAL_STRING.read(buffer);
            HolderSet allowedEntities = (HolderSet)Types.OPTIONAL_HOLDER_SET.read(buffer);
            boolean dispensable = buffer.readBoolean();
            boolean swappable = buffer.readBoolean();
            boolean damageOnHurt = buffer.readBoolean();
            boolean equipOnInteract = buffer.readBoolean();
            boolean canBeSheared = buffer.readBoolean();
            Object shearingSound = Types.SOUND_EVENT.read(buffer);
            return new Equippable(equipmentSlot, (Holder<SoundEvent>)soundEvent, model, cameraOverlay, allowedEntities, dispensable, swappable, damageOnHurt, equipOnInteract, canBeSheared, (Holder<SoundEvent>)shearingSound);
        }

        @Override
        public void write(ByteBuf buffer, Equippable value) {
            Types.VAR_INT.writePrimitive(buffer, value.equipmentSlot());
            Types.SOUND_EVENT.write(buffer, value.soundEvent());
            Types.OPTIONAL_STRING.write(buffer, value.model());
            Types.OPTIONAL_STRING.write(buffer, value.cameraOverlay());
            Types.OPTIONAL_HOLDER_SET.write(buffer, value.allowedEntities());
            buffer.writeBoolean(value.dispensable());
            buffer.writeBoolean(value.swappable());
            buffer.writeBoolean(value.damageOnHurt());
            buffer.writeBoolean(value.equipOnInteract());
            buffer.writeBoolean(value.canBeSheared());
            Types.SOUND_EVENT.write(buffer, value.shearingSound());
        }

        @Override
        public void write(Ops ops, Equippable value) {
            Holder<int> defaultSound = Holder.of(ops.context().registryAccess().id(MappingData.MappingType.SOUND, "item.armor.equip_generic"));
            Holder<int> defaultShearingSound = Holder.of(ops.context().registryAccess().id(MappingData.MappingType.SOUND, "item.shears.snip"));
            ops.writeMap(map2 -> map2.write("slot", EnumTypes.EQUIPMENT_SLOT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$equipmentSlot()).writeOptional("equip_sound", Types.SOUND_EVENT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$soundEvent(), defaultSound).writeOptional("asset_id", Types.IDENTIFIER, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$model() != null ? Key.of(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$model()) : null).writeOptional("camera_overlay", Types.IDENTIFIER, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$cameraOverlay() != null ? Key.of(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$cameraOverlay()) : null).writeOptional("allowed_entities", new HolderSetType(MappingData.MappingType.ENTITY_TYPE), value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$allowedEntities()).writeOptional("dispensable", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$dispensable(), true).writeOptional("swappable", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$swappable(), true).writeOptional("damage_on_hurt", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$damageOnHurt(), true).writeOptional("equip_on_interact", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$equipOnInteract(), false).writeOptional("can_be_sheared", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$canBeSheared(), false).writeOptional("shearing_sound", Types.SOUND_EVENT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$shearingSound(), defaultShearingSound));
        }
    };

    public Equippable(int equipmentSlot, Holder<SoundEvent> soundEvent, @Nullable String model, @Nullable String cameraOverlay, @Nullable HolderSet allowedEntities, boolean dispensable, boolean swappable, boolean damageOnHurt) {
        this(equipmentSlot, soundEvent, model, cameraOverlay, allowedEntities, dispensable, swappable, damageOnHurt, true);
    }

    public Equippable(int equipmentSlot, Holder<SoundEvent> soundEvent, @Nullable String model, @Nullable String cameraOverlay, @Nullable HolderSet allowedEntities, boolean dispensable, boolean swappable, boolean damageOnHurt, boolean equipOnInteract) {
        this(equipmentSlot, soundEvent, model, cameraOverlay, allowedEntities, dispensable, swappable, damageOnHurt, equipOnInteract, false, Holder.of(false));
    }

    public Equippable(int equipmentSlot, Holder<SoundEvent> soundEvent, @Nullable String model, @Nullable String cameraOverlay, @Nullable HolderSet allowedEntities, boolean dispensable, boolean swappable, boolean damageOnHurt, boolean equipOnInteract, boolean canBeSheared, Holder<SoundEvent> shearingSound) {
        this.equipmentSlot = equipmentSlot;
        this.soundEvent = soundEvent;
        this.model = model;
        this.cameraOverlay = cameraOverlay;
        this.allowedEntities = allowedEntities;
        this.dispensable = dispensable;
        this.swappable = swappable;
        this.damageOnHurt = damageOnHurt;
        this.equipOnInteract = equipOnInteract;
        this.canBeSheared = canBeSheared;
        this.shearingSound = shearingSound;
    }

    @Override
    public Equippable rewrite(UserConnection connection, Protocol<?, ?, ?, ?> protocol, boolean clientbound) {
        Holder<SoundEvent> soundEvent = SoundEvent.rewriteHolder(this.soundEvent, Rewritable.soundRewriteFunction(protocol, clientbound));
        Holder<SoundEvent> shearingSound = SoundEvent.rewriteHolder(this.shearingSound, Rewritable.soundRewriteFunction(protocol, clientbound));
        HolderSet allowedEntities = this.allowedEntities != null ? this.allowedEntities.rewrite(Rewritable.entityRewriteFunction(protocol, clientbound)) : null;
        return soundEvent == this.soundEvent && shearingSound == this.shearingSound && allowedEntities == this.allowedEntities ? this : new Equippable(this.equipmentSlot, soundEvent, this.model, this.cameraOverlay, allowedEntities, this.dispensable, this.swappable, this.damageOnHurt, this.equipOnInteract, this.canBeSheared, shearingSound);
    }

    @Override
    public final String toString() {
        return Equippable.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return Equippable.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return Equippable.jvmdowngrader$equals$equals(this, o);
    }

    public int equipmentSlot() {
        return this.equipmentSlot;
    }

    public Holder<SoundEvent> soundEvent() {
        return this.soundEvent;
    }

    public @Nullable String model() {
        return this.model;
    }

    public @Nullable String cameraOverlay() {
        return this.cameraOverlay;
    }

    public @Nullable HolderSet allowedEntities() {
        return this.allowedEntities;
    }

    public boolean dispensable() {
        return this.dispensable;
    }

    public boolean swappable() {
        return this.swappable;
    }

    public boolean damageOnHurt() {
        return this.damageOnHurt;
    }

    public boolean equipOnInteract() {
        return this.equipOnInteract;
    }

    public boolean canBeSheared() {
        return this.canBeSheared;
    }

    public Holder<SoundEvent> shearingSound() {
        return this.shearingSound;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(Equippable equippable) {
        Equippable equippable2 = equippable;
        return "Equippable[" + "equipmentSlot=" + equippable.equipmentSlot + ", " + "soundEvent=" + equippable.soundEvent + ", " + "model=" + equippable.model + ", " + "cameraOverlay=" + equippable.cameraOverlay + ", " + "allowedEntities=" + equippable.allowedEntities + ", " + "dispensable=" + equippable.dispensable + ", " + "swappable=" + equippable.swappable + ", " + "damageOnHurt=" + equippable.damageOnHurt + ", " + "equipOnInteract=" + equippable.equipOnInteract + ", " + "canBeSheared=" + equippable.canBeSheared + ", " + "shearingSound=" + equippable.shearingSound + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(Equippable equippable) {
        Object[] objectArray = new Object[]{equippable.equipmentSlot, equippable.soundEvent, equippable.model, equippable.cameraOverlay, equippable.allowedEntities, equippable.dispensable, equippable.swappable, equippable.damageOnHurt, equippable.equipOnInteract, equippable.canBeSheared, equippable.shearingSound};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(Equippable equippable, Object object) {
        if (equippable == object) {
            return true;
        }
        if (object != null && object instanceof Equippable) {
            Equippable equippable2 = (Equippable)object;
            if (equippable.equipmentSlot == equippable2.equipmentSlot && Objects.equals(equippable.soundEvent, equippable2.soundEvent) && Objects.equals(equippable.model, equippable2.model) && Objects.equals(equippable.cameraOverlay, equippable2.cameraOverlay) && Objects.equals(equippable.allowedEntities, equippable2.allowedEntities) && equippable.dispensable == equippable2.dispensable && equippable.swappable == equippable2.swappable && equippable.damageOnHurt == equippable2.damageOnHurt && equippable.equipOnInteract == equippable2.equipOnInteract && equippable.canBeSheared == equippable2.canBeSheared && Objects.equals(equippable.shearingSound, equippable2.shearingSound)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$damageOnHurt() {
        return this.damageOnHurt;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$damageOnHurt(boolean bl) {
        this.damageOnHurt = bl;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$dispensable() {
        return this.dispensable;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$dispensable(boolean bl) {
        this.dispensable = bl;
    }

    public /* synthetic */ Holder jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$soundEvent() {
        return this.soundEvent;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$soundEvent(Holder holder) {
        this.soundEvent = holder;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$canBeSheared() {
        return this.canBeSheared;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$canBeSheared(boolean bl) {
        this.canBeSheared = bl;
    }

    public /* synthetic */ String jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$cameraOverlay() {
        return this.cameraOverlay;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$cameraOverlay(String string) {
        this.cameraOverlay = string;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$equipmentSlot() {
        return this.equipmentSlot;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$equipmentSlot(int n) {
        this.equipmentSlot = n;
    }

    public /* synthetic */ String jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$model() {
        return this.model;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$model(String string) {
        this.model = string;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$equipOnInteract() {
        return this.equipOnInteract;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$equipOnInteract(boolean bl) {
        this.equipOnInteract = bl;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$swappable() {
        return this.swappable;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$swappable(boolean bl) {
        this.swappable = bl;
    }

    public /* synthetic */ HolderSet jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$allowedEntities() {
        return this.allowedEntities;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$allowedEntities(HolderSet holderSet) {
        this.allowedEntities = holderSet;
    }

    public /* synthetic */ Holder jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$get$shearingSound() {
        return this.shearingSound;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_Equippable$set$shearingSound(Holder holder) {
        this.shearingSound = holder;
    }
}

