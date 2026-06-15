/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.combat.NoFriends;
import net.ccbluex.avocado.features.module.modules.misc.AntiBot;
import net.ccbluex.avocado.features.module.modules.misc.Teams;
import net.ccbluex.avocado.utils.extensions.PlayerExtensionKt;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u001b\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0017\u0010\rR\u001b\u0010\u0019\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001a\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\u000f\u001a\u0004\b\u001d\u0010\rR\u001b\u0010\u001f\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\t\u001a\u0004\b \u0010\u0007R\u001b\u0010\"\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\u000f\u001a\u0004\b#\u0010\r\u00a8\u0006("}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/HitBox;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "targetPlayers", "", "getTargetPlayers", "()Z", "targetPlayers$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "playerSize", "", "getPlayerSize", "()F", "playerSize$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "friendSize", "getFriendSize", "friendSize$delegate", "teamMateSize", "getTeamMateSize", "teamMateSize$delegate", "botSize", "getBotSize", "botSize$delegate", "targetMobs", "getTargetMobs", "targetMobs$delegate", "mobSize", "getMobSize", "mobSize$delegate", "targetAnimals", "getTargetAnimals", "targetAnimals$delegate", "animalSize", "getAnimalSize", "animalSize$delegate", "determineSize", "entity", "Lnet/minecraft/entity/Entity;", "Avocado"})
public final class HitBox
extends Module {
    @NotNull
    public static final HitBox INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue targetPlayers$delegate;
    @NotNull
    private static final FloatValue playerSize$delegate;
    @NotNull
    private static final FloatValue friendSize$delegate;
    @NotNull
    private static final FloatValue teamMateSize$delegate;
    @NotNull
    private static final FloatValue botSize$delegate;
    @NotNull
    private static final BoolValue targetMobs$delegate;
    @NotNull
    private static final FloatValue mobSize$delegate;
    @NotNull
    private static final BoolValue targetAnimals$delegate;
    @NotNull
    private static final FloatValue animalSize$delegate;

    private HitBox() {
        super("HitBox", Category.COMBAT, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final boolean getTargetPlayers() {
        return (Boolean)targetPlayers$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final float getPlayerSize() {
        return ((Number)playerSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final float getFriendSize() {
        return ((Number)friendSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2])).floatValue();
    }

    private final float getTeamMateSize() {
        return ((Number)teamMateSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final float getBotSize() {
        return ((Number)botSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    private final boolean getTargetMobs() {
        return (Boolean)targetMobs$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[5]);
    }

    private final float getMobSize() {
        return ((Number)mobSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final boolean getTargetAnimals() {
        return (Boolean)targetAnimals$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final float getAnimalSize() {
        return ((Number)animalSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[8])).floatValue();
    }

    public final float determineSize(@NotNull Entity entity) {
        float f;
        Intrinsics.checkNotNullParameter(entity, "entity");
        if (entity instanceof EntityPlayer) {
            if (((EntityPlayer)entity).isSpectator() || !this.getTargetPlayers()) {
                return 0.0f;
            }
            if (AntiBot.INSTANCE.isBot((EntityLivingBase)entity)) {
                return this.getBotSize();
            }
            if (PlayerExtensionKt.isClientFriend((EntityPlayer)entity) && !NoFriends.INSTANCE.handleEvents()) {
                return this.getFriendSize();
            }
            if (Teams.INSTANCE.handleEvents() && Teams.INSTANCE.isInYourTeam((EntityLivingBase)entity)) {
                return this.getTeamMateSize();
            }
            f = this.getPlayerSize();
        } else {
            if (PlayerExtensionKt.isMob(entity) && this.getTargetMobs()) {
                return this.getMobSize();
            }
            if (PlayerExtensionKt.isAnimal(entity) && this.getTargetAnimals()) {
                return this.getAnimalSize();
            }
            f = 0.0f;
        }
        return f;
    }

    private static final boolean playerSize_delegate$lambda$0() {
        return INSTANCE.getTargetPlayers();
    }

    private static final boolean friendSize_delegate$lambda$1() {
        return INSTANCE.getTargetPlayers();
    }

    private static final boolean teamMateSize_delegate$lambda$2() {
        return INSTANCE.getTargetPlayers();
    }

    private static final boolean botSize_delegate$lambda$3() {
        return INSTANCE.getTargetPlayers();
    }

    private static final boolean mobSize_delegate$lambda$4() {
        return INSTANCE.getTargetMobs();
    }

    private static final boolean animalSize_delegate$lambda$5() {
        return INSTANCE.getTargetAnimals();
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(HitBox.class, "targetPlayers", "getTargetPlayers()Z", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "playerSize", "getPlayerSize()F", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "friendSize", "getFriendSize()F", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "teamMateSize", "getTeamMateSize()F", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "botSize", "getBotSize()F", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "targetMobs", "getTargetMobs()Z", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "mobSize", "getMobSize()F", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "targetAnimals", "getTargetAnimals()Z", 0)), Reflection.property1(new PropertyReference1Impl(HitBox.class, "animalSize", "getAnimalSize()F", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new HitBox();
        targetPlayers$delegate = Configurable.boolean$default(INSTANCE, "TargetPlayers", true, null, 4, null);
        playerSize$delegate = Configurable.float$default(INSTANCE, "PlayerSize", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, HitBox::playerSize_delegate$lambda$0, 8, null);
        friendSize$delegate = Configurable.float$default(INSTANCE, "FriendSize", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, HitBox::friendSize_delegate$lambda$1, 8, null);
        teamMateSize$delegate = Configurable.float$default(INSTANCE, "TeamMateSize", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, HitBox::teamMateSize_delegate$lambda$2, 8, null);
        botSize$delegate = Configurable.float$default(INSTANCE, "BotSize", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, HitBox::botSize_delegate$lambda$3, 8, null);
        targetMobs$delegate = Configurable.boolean$default(INSTANCE, "TargetMobs", false, null, 4, null);
        mobSize$delegate = Configurable.float$default(INSTANCE, "MobSize", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, HitBox::mobSize_delegate$lambda$4, 8, null);
        targetAnimals$delegate = Configurable.boolean$default(INSTANCE, "TargetAnimals", false, null, 4, null);
        animalSize$delegate = Configurable.float$default(INSTANCE, "AnimalSize", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, HitBox::animalSize_delegate$lambda$5, 8, null);
    }
}

