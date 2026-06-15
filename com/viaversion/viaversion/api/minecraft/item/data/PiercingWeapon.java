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
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="dealsKnockback", type=boolean.class), @RecordComponents.Value(name="dismounts", type=boolean.class), @RecordComponents.Value(name="sound", type=Holder.class), @RecordComponents.Value(name="hitSound", type=Holder.class)})
@NestMembers(value={1.class})
public final class PiercingWeapon
extends J_L_Record {
    private final boolean dealsKnockback;
    private final boolean dismounts;
    private final @Nullable Holder<SoundEvent> sound;
    private final @Nullable Holder<SoundEvent> hitSound;
    public static final Type<PiercingWeapon> TYPE = new Type<PiercingWeapon>(PiercingWeapon.class){

        @Override
        public PiercingWeapon read(ByteBuf buffer) {
            boolean dealsKnockback = Types.BOOLEAN.read(buffer);
            boolean dismounts = Types.BOOLEAN.read(buffer);
            Object sound = Types.OPTIONAL_SOUND_EVENT.read(buffer);
            Object hitSound = Types.OPTIONAL_SOUND_EVENT.read(buffer);
            return new PiercingWeapon(dealsKnockback, dismounts, (Holder<SoundEvent>)sound, (Holder<SoundEvent>)hitSound);
        }

        @Override
        public void write(ByteBuf buffer, PiercingWeapon value) {
            Types.BOOLEAN.write(buffer, (Boolean)value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$dealsKnockback());
            Types.BOOLEAN.write(buffer, (Boolean)value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$dismounts());
            Types.OPTIONAL_SOUND_EVENT.write(buffer, (Holder<SoundEvent>)value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$sound());
            Types.OPTIONAL_SOUND_EVENT.write(buffer, (Holder<SoundEvent>)value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$hitSound());
        }

        @Override
        public void write(Ops ops, PiercingWeapon value) {
            ops.writeMap(map2 -> map2.writeOptional("deals_knockback", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$dealsKnockback(), true).writeOptional("dismounts", Types.BOOLEAN, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$dismounts(), false).writeOptional("sound", Types.SOUND_EVENT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$sound()).writeOptional("hit_sound", Types.SOUND_EVENT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$hitSound()));
        }
    };

    public PiercingWeapon(boolean dealsKnockback, boolean dismounts, @Nullable Holder<SoundEvent> sound, @Nullable Holder<SoundEvent> hitSound) {
        this.dealsKnockback = dealsKnockback;
        this.dismounts = dismounts;
        this.sound = sound;
        this.hitSound = hitSound;
    }

    @Override
    public final String toString() {
        return PiercingWeapon.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return PiercingWeapon.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return PiercingWeapon.jvmdowngrader$equals$equals(this, o);
    }

    public boolean dealsKnockback() {
        return this.dealsKnockback;
    }

    public boolean dismounts() {
        return this.dismounts;
    }

    public @Nullable Holder<SoundEvent> sound() {
        return this.sound;
    }

    public @Nullable Holder<SoundEvent> hitSound() {
        return this.hitSound;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(PiercingWeapon piercingWeapon) {
        PiercingWeapon piercingWeapon2 = piercingWeapon;
        return "PiercingWeapon[" + "dealsKnockback=" + piercingWeapon.dealsKnockback + ", " + "dismounts=" + piercingWeapon.dismounts + ", " + "sound=" + piercingWeapon.sound + ", " + "hitSound=" + piercingWeapon.hitSound + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(PiercingWeapon piercingWeapon) {
        Object[] objectArray = new Object[]{piercingWeapon.dealsKnockback, piercingWeapon.dismounts, piercingWeapon.sound, piercingWeapon.hitSound};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(PiercingWeapon piercingWeapon, Object object) {
        if (piercingWeapon == object) {
            return true;
        }
        if (object != null && object instanceof PiercingWeapon) {
            PiercingWeapon piercingWeapon2 = (PiercingWeapon)object;
            if (piercingWeapon.dealsKnockback == piercingWeapon2.dealsKnockback && piercingWeapon.dismounts == piercingWeapon2.dismounts && Objects.equals(piercingWeapon.sound, piercingWeapon2.sound) && Objects.equals(piercingWeapon.hitSound, piercingWeapon2.hitSound)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$dealsKnockback() {
        return this.dealsKnockback;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$set$dealsKnockback(boolean bl) {
        this.dealsKnockback = bl;
    }

    public /* synthetic */ Holder jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$hitSound() {
        return this.hitSound;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$set$hitSound(Holder holder) {
        this.hitSound = holder;
    }

    public /* synthetic */ boolean jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$dismounts() {
        return this.dismounts;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$set$dismounts(boolean bl) {
        this.dismounts = bl;
    }

    public /* synthetic */ Holder jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$get$sound() {
        return this.sound;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_PiercingWeapon$set$sound(Holder holder) {
        this.sound = holder;
    }
}

