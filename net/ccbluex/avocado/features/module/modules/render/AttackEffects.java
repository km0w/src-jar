/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.AttackEvent;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.block.Block;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.server.S2CPacketSpawnGlobalEntity;
import net.minecraft.util.EnumParticleTypes;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010!\u001a\u00020\u001dH\u0002J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010(\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006*"}, d2={"Lnet/ccbluex/avocado/features/module/modules/render/AttackEffects;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "particle", "", "getParticle", "()Ljava/lang/String;", "particle$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "amount", "", "getAmount", "()I", "amount$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "sound", "getSound", "sound$delegate", "volume", "", "getVolume", "()F", "volume$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "pitch", "getPitch", "pitch$delegate", "onAttack", "", "getOnAttack", "()Lkotlin/Unit;", "Lkotlin/Unit;", "doSound", "doEffect", "target", "Lnet/minecraft/entity/EntityLivingBase;", "spawnBloodParticle", "particleType", "Lnet/minecraft/util/EnumParticleTypes;", "spawnEffectParticle", "spawnLightning", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAttackEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AttackEffects.kt\nnet/ccbluex/avocado/features/module/modules/render/AttackEffects\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,85:1\n22#2,7:86\n*S KotlinDebug\n*F\n+ 1 AttackEffects.kt\nnet/ccbluex/avocado/features/module/modules/render/AttackEffects\n*L\n28#1:86,7\n*E\n"})
public final class AttackEffects
extends Module {
    @NotNull
    public static final AttackEffects INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ListValue particle$delegate;
    @NotNull
    private static final IntValue amount$delegate;
    @NotNull
    private static final ListValue sound$delegate;
    @NotNull
    private static final FloatValue volume$delegate;
    @NotNull
    private static final FloatValue pitch$delegate;
    @NotNull
    private static final Unit onAttack;

    private AttackEffects() {
        super("AttackEffects", Category.RENDER, 0, false, null, null, false, false, false, false, 1020, null);
    }

    private final String getParticle() {
        return (String)particle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    private final int getAmount() {
        return ((Number)amount$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).intValue();
    }

    private final String getSound() {
        return (String)sound$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final float getVolume() {
        return ((Number)volume$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final float getPitch() {
        return ((Number)pitch$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[4])).floatValue();
    }

    @NotNull
    public final Unit getOnAttack() {
        return onAttack;
    }

    private final void doSound() {
        EntityPlayerSP player = this.getMc().thePlayer;
        switch (this.getSound()) {
            case "Hit": {
                player.playSound("random.bowhit", this.getVolume(), this.getPitch());
                break;
            }
            case "Orb": {
                player.playSound("random.orb", this.getVolume(), this.getPitch());
                break;
            }
            case "Pop": {
                player.playSound("random.pop", this.getVolume(), this.getPitch());
                break;
            }
            case "Splash": {
                player.playSound("random.splash", this.getVolume(), this.getPitch());
                break;
            }
            case "Lightning": {
                player.playSound("ambient.weather.thunder", this.getVolume(), this.getPitch());
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void doEffect(EntityLivingBase target) {
        block12: {
            block11: {
                block10: {
                    String string = this.getParticle();
                    switch (string.hashCode()) {
                        case 83350775: {
                            if (!string.equals("Water")) {
                                return;
                            }
                            break block10;
                        }
                        case 69599270: {
                            if (!string.equals("Heart")) {
                                return;
                            }
                            break block11;
                        }
                        case 1056614188: {
                            if (string.equals("Lighting")) break;
                            return;
                        }
                        case 2189910: {
                            if (!string.equals("Fire")) {
                                return;
                            }
                            break block12;
                        }
                        case 64280026: {
                            if (!string.equals("Blood")) return;
                            this.spawnBloodParticle(EnumParticleTypes.BLOCK_CRACK, target);
                            return;
                        }
                    }
                    this.spawnLightning(target);
                    return;
                }
                this.spawnEffectParticle(EnumParticleTypes.WATER_DROP, target);
                return;
            }
            this.spawnEffectParticle(EnumParticleTypes.HEART, target);
            return;
        }
        this.spawnEffectParticle(EnumParticleTypes.LAVA, target);
    }

    private final void spawnBloodParticle(EnumParticleTypes particleType, EntityLivingBase target) {
        int[] nArray = new int[]{Block.getStateId(Blocks.redstone_block.getDefaultState())};
        this.getMc().theWorld.spawnParticle(particleType, target.posX, target.posY + (double)target.height - 0.75, target.posZ, 0.0, 0.0, 0.0, nArray);
    }

    private final void spawnEffectParticle(EnumParticleTypes particleType, EntityLivingBase target) {
        this.getMc().effectRenderer.spawnEffectParticle(particleType.getParticleID(), target.posX, target.posY, target.posZ, target.posX, target.posY, target.posZ, new int[0]);
    }

    private final void spawnLightning(EntityLivingBase target) {
        this.getMc().getNetHandler().handleSpawnGlobalEntity(new S2CPacketSpawnGlobalEntity(new EntityLightningBolt(this.getMc().theWorld, target.posX, target.posY, target.posZ)));
    }

    private static final boolean amount_delegate$lambda$0() {
        return !Intrinsics.areEqual(INSTANCE.getParticle(), "None");
    }

    private static final boolean volume_delegate$lambda$1() {
        return !Intrinsics.areEqual(INSTANCE.getSound(), "None");
    }

    private static final boolean pitch_delegate$lambda$2() {
        return !Intrinsics.areEqual(INSTANCE.getSound(), "None");
    }

    private static final Unit onAttack$lambda$4(AttackEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        Entity entity = event2.getTargetEntity();
        EntityLivingBase entityLivingBase = entity instanceof EntityLivingBase ? (EntityLivingBase)entity : null;
        if (entityLivingBase == null) {
            return Unit.INSTANCE;
        }
        EntityLivingBase target = entityLivingBase;
        int n = INSTANCE.getAmount();
        int n2 = 0;
        while (n2 < n) {
            int it = n2++;
            boolean bl = false;
            INSTANCE.doEffect(target);
        }
        INSTANCE.doSound();
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(AttackEffects.class, "particle", "getParticle()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AttackEffects.class, "amount", "getAmount()I", 0)), Reflection.property1(new PropertyReference1Impl(AttackEffects.class, "sound", "getSound()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(AttackEffects.class, "volume", "getVolume()F", 0)), Reflection.property1(new PropertyReference1Impl(AttackEffects.class, "pitch", "getPitch()F", 0))};
        $$delegatedProperties = object;
        INSTANCE = new AttackEffects();
        object = new String[]{"None", "Blood", "Lighting", "Fire", "Heart", "Water"};
        particle$delegate = Configurable.choices$default(INSTANCE, "Particle", (String[])object, "Blood", null, 8, null);
        amount$delegate = Configurable.int$default(INSTANCE, "ParticleAmount", 5, new IntRange(1, 20), null, AttackEffects::amount_delegate$lambda$0, 8, null);
        object = new String[]{"None", "Hit", "Orb", "Pop", "Splash", "Lightning"};
        sound$delegate = Configurable.choices$default(INSTANCE, "Sound", (String[])object, "BowHit", null, 8, null);
        volume$delegate = Configurable.float$default(INSTANCE, "Volume", 1.0f, RangesKt.rangeTo(0.1f, 5.0f), null, AttackEffects::volume_delegate$lambda$1, 8, null);
        pitch$delegate = Configurable.float$default(INSTANCE, "Pitch", 1.0f, RangesKt.rangeTo(0.1f, 5.0f), null, AttackEffects::pitch_delegate$lambda$2, 8, null);
        object = INSTANCE;
        Function1<AttackEvent, Unit> action$iv = AttackEffects::onAttack$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(AttackEvent.class, new EventHook<AttackEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onAttack = Unit.INSTANCE;
    }
}

