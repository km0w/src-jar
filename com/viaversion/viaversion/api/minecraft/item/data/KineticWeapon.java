/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.OptionalType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="contactCooldownTicks", type=int.class), @RecordComponents.Value(name="delayTicks", type=int.class), @RecordComponents.Value(name="dismountConditions", type=Condition.class), @RecordComponents.Value(name="knockbackConditions", type=Condition.class), @RecordComponents.Value(name="damageConditions", type=Condition.class), @RecordComponents.Value(name="forwardMovement", type=float.class), @RecordComponents.Value(name="damageMultiplier", type=float.class), @RecordComponents.Value(name="sound", type=Holder.class), @RecordComponents.Value(name="hitSound", type=Holder.class)})
@NestMembers(value={Condition.class, Condition.2.class, Condition.1.class, 1.class})
public final class KineticWeapon
extends J_L_Record {
    private final int contactCooldownTicks;
    private final int delayTicks;
    private final @Nullable Condition dismountConditions;
    private final @Nullable Condition knockbackConditions;
    private final @Nullable Condition damageConditions;
    private final float forwardMovement;
    private final float damageMultiplier;
    private final @Nullable Holder<SoundEvent> sound;
    private final @Nullable Holder<SoundEvent> hitSound;
    public static final Type<KineticWeapon> TYPE = new Type<KineticWeapon>(KineticWeapon.class){

        @Override
        public KineticWeapon read(ByteBuf buffer) {
            int contactCooldownTicks = Types.VAR_INT.readPrimitive(buffer);
            int delayTicks = Types.VAR_INT.readPrimitive(buffer);
            Condition dismountConditions = (Condition)Condition.OPTIONAL_TYPE.read(buffer);
            Condition knockbackConditions = (Condition)Condition.OPTIONAL_TYPE.read(buffer);
            Condition damageConditions = (Condition)Condition.OPTIONAL_TYPE.read(buffer);
            float forwardMovement = Types.FLOAT.readPrimitive(buffer);
            float damageMultiplier = Types.FLOAT.readPrimitive(buffer);
            Object sound = Types.OPTIONAL_SOUND_EVENT.read(buffer);
            Object hitSound = Types.OPTIONAL_SOUND_EVENT.read(buffer);
            return new KineticWeapon(contactCooldownTicks, delayTicks, dismountConditions, knockbackConditions, damageConditions, forwardMovement, damageMultiplier, (Holder<SoundEvent>)sound, (Holder<SoundEvent>)hitSound);
        }

        @Override
        public void write(ByteBuf buffer, KineticWeapon value) {
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$contactCooldownTicks());
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$delayTicks());
            Condition.OPTIONAL_TYPE.write(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$dismountConditions());
            Condition.OPTIONAL_TYPE.write(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$knockbackConditions());
            Condition.OPTIONAL_TYPE.write(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$damageConditions());
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$forwardMovement());
            Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$damageMultiplier());
            Types.OPTIONAL_SOUND_EVENT.write(buffer, (Holder<SoundEvent>)value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$sound());
            Types.OPTIONAL_SOUND_EVENT.write(buffer, (Holder<SoundEvent>)value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$hitSound());
        }

        @Override
        public void write(Ops ops, KineticWeapon value) {
            ops.writeMap(map2 -> map2.writeOptional("contact_cooldown_ticks", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$contactCooldownTicks(), 10).writeOptional("delay_ticks", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$delayTicks(), 0).writeOptional("dismount_conditions", Condition.TYPE, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$dismountConditions()).writeOptional("knockback_conditions", Condition.TYPE, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$knockbackConditions()).writeOptional("damage_conditions", Condition.TYPE, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$damageConditions()).writeOptional("forward_movement", Types.FLOAT, Float.valueOf(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$forwardMovement()), Float.valueOf(0.0f)).writeOptional("damage_multiplier", Types.FLOAT, Float.valueOf(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$damageMultiplier()), Float.valueOf(1.0f)).writeOptional("sound", Types.SOUND_EVENT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$sound()).writeOptional("hit_sound", Types.SOUND_EVENT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$hitSound()));
        }
    };

    public KineticWeapon(int contactCooldownTicks, int delayTicks, @Nullable Condition dismountConditions, @Nullable Condition knockbackConditions, @Nullable Condition damageConditions, float forwardMovement, float damageMultiplier, @Nullable Holder<SoundEvent> sound, @Nullable Holder<SoundEvent> hitSound) {
        this.contactCooldownTicks = contactCooldownTicks;
        this.delayTicks = delayTicks;
        this.dismountConditions = dismountConditions;
        this.knockbackConditions = knockbackConditions;
        this.damageConditions = damageConditions;
        this.forwardMovement = forwardMovement;
        this.damageMultiplier = damageMultiplier;
        this.sound = sound;
        this.hitSound = hitSound;
    }

    @Override
    public final String toString() {
        return KineticWeapon.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return KineticWeapon.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return KineticWeapon.jvmdowngrader$equals$equals(this, o);
    }

    public int contactCooldownTicks() {
        return this.contactCooldownTicks;
    }

    public int delayTicks() {
        return this.delayTicks;
    }

    public @Nullable Condition dismountConditions() {
        return this.dismountConditions;
    }

    public @Nullable Condition knockbackConditions() {
        return this.knockbackConditions;
    }

    public @Nullable Condition damageConditions() {
        return this.damageConditions;
    }

    public float forwardMovement() {
        return this.forwardMovement;
    }

    public float damageMultiplier() {
        return this.damageMultiplier;
    }

    public @Nullable Holder<SoundEvent> sound() {
        return this.sound;
    }

    public @Nullable Holder<SoundEvent> hitSound() {
        return this.hitSound;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(KineticWeapon kineticWeapon) {
        KineticWeapon kineticWeapon2 = kineticWeapon;
        return "KineticWeapon[" + "contactCooldownTicks=" + kineticWeapon.contactCooldownTicks + ", " + "delayTicks=" + kineticWeapon.delayTicks + ", " + "dismountConditions=" + kineticWeapon.dismountConditions + ", " + "knockbackConditions=" + kineticWeapon.knockbackConditions + ", " + "damageConditions=" + kineticWeapon.damageConditions + ", " + "forwardMovement=" + kineticWeapon.forwardMovement + ", " + "damageMultiplier=" + kineticWeapon.damageMultiplier + ", " + "sound=" + kineticWeapon.sound + ", " + "hitSound=" + kineticWeapon.hitSound + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(KineticWeapon kineticWeapon) {
        Object[] objectArray = new Object[]{kineticWeapon.contactCooldownTicks, kineticWeapon.delayTicks, kineticWeapon.dismountConditions, kineticWeapon.knockbackConditions, kineticWeapon.damageConditions, Float.valueOf(kineticWeapon.forwardMovement), Float.valueOf(kineticWeapon.damageMultiplier), kineticWeapon.sound, kineticWeapon.hitSound};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(KineticWeapon kineticWeapon, Object object) {
        if (kineticWeapon == object) {
            return true;
        }
        if (object != null && object instanceof KineticWeapon) {
            KineticWeapon kineticWeapon2 = (KineticWeapon)object;
            if (kineticWeapon.contactCooldownTicks == kineticWeapon2.contactCooldownTicks && kineticWeapon.delayTicks == kineticWeapon2.delayTicks && Objects.equals(kineticWeapon.dismountConditions, kineticWeapon2.dismountConditions) && Objects.equals(kineticWeapon.knockbackConditions, kineticWeapon2.knockbackConditions) && Objects.equals(kineticWeapon.damageConditions, kineticWeapon2.damageConditions) && kineticWeapon.forwardMovement == kineticWeapon2.forwardMovement && kineticWeapon.damageMultiplier == kineticWeapon2.damageMultiplier && Objects.equals(kineticWeapon.sound, kineticWeapon2.sound) && Objects.equals(kineticWeapon.hitSound, kineticWeapon2.hitSound)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ Condition jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$dismountConditions() {
        return this.dismountConditions;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$dismountConditions(Condition condition) {
        this.dismountConditions = condition;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$forwardMovement() {
        return this.forwardMovement;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$forwardMovement(float f) {
        this.forwardMovement = f;
    }

    public /* synthetic */ Condition jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$knockbackConditions() {
        return this.knockbackConditions;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$knockbackConditions(Condition condition) {
        this.knockbackConditions = condition;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$delayTicks() {
        return this.delayTicks;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$delayTicks(int n) {
        this.delayTicks = n;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$contactCooldownTicks() {
        return this.contactCooldownTicks;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$contactCooldownTicks(int n) {
        this.contactCooldownTicks = n;
    }

    public /* synthetic */ Holder jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$sound() {
        return this.sound;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$sound(Holder holder) {
        this.sound = holder;
    }

    public /* synthetic */ Condition jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$damageConditions() {
        return this.damageConditions;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$damageConditions(Condition condition) {
        this.damageConditions = condition;
    }

    public /* synthetic */ Holder jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$hitSound() {
        return this.hitSound;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$hitSound(Holder holder) {
        this.hitSound = holder;
    }

    public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$get$damageMultiplier() {
        return this.damageMultiplier;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$set$damageMultiplier(float f) {
        this.damageMultiplier = f;
    }

    @RecordComponents(value={@RecordComponents.Value(name="maxDurationTicks", type=int.class), @RecordComponents.Value(name="minSpeed", type=float.class), @RecordComponents.Value(name="minRelativeSpeed", type=float.class)})
    @NestHost(value=KineticWeapon.class)
    public static final class Condition
    extends J_L_Record {
        private final int maxDurationTicks;
        private final float minSpeed;
        private final float minRelativeSpeed;
        public static final Type<Condition> TYPE = new Type<Condition>(Condition.class){

            @Override
            public Condition read(ByteBuf buffer) {
                int maxDurationTicks = Types.VAR_INT.readPrimitive(buffer);
                float minSpeed = Types.FLOAT.readPrimitive(buffer);
                float minRelativeSpeed = Types.FLOAT.readPrimitive(buffer);
                return new Condition(maxDurationTicks, minSpeed, minRelativeSpeed);
            }

            @Override
            public void write(ByteBuf buffer, Condition value) {
                Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$maxDurationTicks());
                Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$minSpeed());
                Types.FLOAT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$minRelativeSpeed());
            }

            @Override
            public void write(Ops ops, Condition value) {
                ops.writeMap(map2 -> map2.write("max_duration_ticks", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$maxDurationTicks()).writeOptional("min_speed", Types.FLOAT, Float.valueOf(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$minSpeed()), Float.valueOf(0.0f)).writeOptional("min_relative_speed", Types.FLOAT, Float.valueOf(value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$minRelativeSpeed()), Float.valueOf(0.0f)));
            }
        };
        public static final Type<Condition> OPTIONAL_TYPE = new OptionalType<Condition>(TYPE){};

        public Condition(int maxDurationTicks, float minSpeed, float minRelativeSpeed) {
            this.maxDurationTicks = maxDurationTicks;
            this.minSpeed = minSpeed;
            this.minRelativeSpeed = minRelativeSpeed;
        }

        @Override
        public final String toString() {
            return Condition.jvmdowngrader$toString$toString(this);
        }

        @Override
        public final int hashCode() {
            return Condition.jvmdowngrader$hashCode$hashCode(this);
        }

        @Override
        public final boolean equals(Object o) {
            return Condition.jvmdowngrader$equals$equals(this, o);
        }

        public int maxDurationTicks() {
            return this.maxDurationTicks;
        }

        public float minSpeed() {
            return this.minSpeed;
        }

        public float minRelativeSpeed() {
            return this.minRelativeSpeed;
        }

        private static /* synthetic */ String jvmdowngrader$toString$toString(Condition condition) {
            Condition condition2 = condition;
            return "KineticWeapon$Condition[" + "maxDurationTicks=" + condition.maxDurationTicks + ", " + "minSpeed=" + condition.minSpeed + ", " + "minRelativeSpeed=" + condition.minRelativeSpeed + "]";
        }

        private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(Condition condition) {
            Object[] objectArray = new Object[]{condition.maxDurationTicks, Float.valueOf(condition.minSpeed), Float.valueOf(condition.minRelativeSpeed)};
            return Arrays.hashCode(objectArray);
        }

        private static /* synthetic */ boolean jvmdowngrader$equals$equals(Condition condition, Object object) {
            if (condition == object) {
                return true;
            }
            if (object != null && object instanceof Condition) {
                Condition condition2 = (Condition)object;
                if (condition.maxDurationTicks == condition2.maxDurationTicks && condition.minSpeed == condition2.minSpeed && condition.minRelativeSpeed == condition2.minRelativeSpeed) {
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$maxDurationTicks() {
            return this.maxDurationTicks;
        }

        public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$set$maxDurationTicks(int n) {
            this.maxDurationTicks = n;
        }

        public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$minSpeed() {
            return this.minSpeed;
        }

        public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$set$minSpeed(float f) {
            this.minSpeed = f;
        }

        public /* synthetic */ float jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$get$minRelativeSpeed() {
            return this.minRelativeSpeed;
        }

        public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_KineticWeapon$Condition$set$minRelativeSpeed(float f) {
            this.minRelativeSpeed = f;
        }
    }
}

