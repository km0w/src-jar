/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.combat;

import java.util.Collection;
import java.util.Iterator;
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
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.MotionEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.utils.client.EntityLookup;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!\u00a8\u0006#"}, d2={"Lnet/ccbluex/avocado/features/module/modules/combat/TNTBlock;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "fuse", "", "getFuse", "()I", "fuse$delegate", "Lnet/ccbluex/avocado/config/IntValue;", "range", "", "getRange", "()F", "range$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "autoSword", "", "getAutoSword", "()Z", "autoSword$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "blocked", "entities", "", "Lnet/minecraft/entity/item/EntityTNTPrimed;", "getEntities", "()Ljava/util/Collection;", "entities$delegate", "Lnet/ccbluex/avocado/utils/client/EntityLookup;", "onMotion", "", "getOnMotion", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTNTBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TNTBlock.kt\nnet/ccbluex/avocado/features/module/modules/combat/TNTBlock\n+ 2 EntityLookup.kt\nnet/ccbluex/avocado/utils/client/EntityLookupKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,67:1\n65#2,2:68\n22#3,7:70\n*S KotlinDebug\n*F\n+ 1 TNTBlock.kt\nnet/ccbluex/avocado/features/module/modules/combat/TNTBlock\n*L\n23#1:68,2\n27#1:70,7\n*E\n"})
public final class TNTBlock
extends Module {
    @NotNull
    public static final TNTBlock INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final IntValue fuse$delegate;
    @NotNull
    private static final FloatValue range$delegate;
    @NotNull
    private static final BoolValue autoSword$delegate;
    private static boolean blocked;
    @NotNull
    private static final EntityLookup entities$delegate;
    @NotNull
    private static final Unit onMotion;

    private TNTBlock() {
        super("TNTBlock", Category.COMBAT, 0, false, null, "TNT Block", false, false, false, false, 988, null);
    }

    private final int getFuse() {
        return ((Number)fuse$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).intValue();
    }

    private final float getRange() {
        return ((Number)range$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final boolean getAutoSword() {
        return (Boolean)autoSword$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final Collection<EntityTNTPrimed> getEntities() {
        return entities$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final Unit getOnMotion() {
        return onMotion;
    }

    private static final boolean entities_delegate$lambda$0(EntityTNTPrimed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.fuse <= INSTANCE.getFuse();
    }

    private static final boolean entities_delegate$lambda$1(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final boolean entities_delegate$lambda$2(EntityTNTPrimed it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return TNTBlock.INSTANCE.getMc().thePlayer.getDistanceSqToEntity(it) <= (double)(INSTANCE.getRange() * INSTANCE.getRange());
    }

    private static final boolean entities_delegate$lambda$3(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    private static final Unit onMotion$lambda$4(MotionEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        EntityPlayerSP entityPlayerSP = TNTBlock.INSTANCE.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return Unit.INSTANCE;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        WorldClient worldClient = TNTBlock.INSTANCE.getMc().theWorld;
        if (worldClient == null) {
            return Unit.INSTANCE;
        }
        WorldClient theWorld = worldClient;
        Iterator<EntityTNTPrimed> iterator2 = INSTANCE.getEntities().iterator();
        if (iterator2.hasNext()) {
            EntityTNTPrimed entity = iterator2.next();
            if (INSTANCE.getAutoSword()) {
                int slot = -1;
                float bestDamage = 1.0f;
                for (int i2 = 0; i2 < 9; ++i2) {
                    ItemStack itemStack;
                    ItemStack itemStack2 = itemStack = thePlayer.inventory.getStackInSlot(i2);
                    if (!((itemStack2 != null ? itemStack2.getItem() : null) instanceof ItemSword)) continue;
                    Item item = itemStack.getItem();
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type net.minecraft.item.ItemSword");
                    float itemDamage = ((ItemSword)item).getDamageVsEntity() + 4.0f;
                    if (!(itemDamage > bestDamage)) continue;
                    bestDamage = itemDamage;
                    slot = i2;
                }
                if (slot != -1 && slot != thePlayer.inventory.currentItem) {
                    thePlayer.inventory.currentItem = slot;
                    TNTBlock.INSTANCE.getMc().playerController.syncCurrentPlayItem();
                }
            }
            ItemStack itemStack = TNTBlock.INSTANCE.getMc().thePlayer.getHeldItem();
            if ((itemStack != null ? itemStack.getItem() : null) instanceof ItemSword) {
                TNTBlock.INSTANCE.getMc().gameSettings.keyBindUseItem.pressed = true;
                blocked = true;
            }
            return Unit.INSTANCE;
        }
        if (blocked && !GameSettings.isKeyDown(TNTBlock.INSTANCE.getMc().gameSettings.keyBindUseItem)) {
            TNTBlock.INSTANCE.getMc().gameSettings.keyBindUseItem.pressed = false;
            blocked = false;
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(TNTBlock.class, "fuse", "getFuse()I", 0)), Reflection.property1(new PropertyReference1Impl(TNTBlock.class, "range", "getRange()F", 0)), Reflection.property1(new PropertyReference1Impl(TNTBlock.class, "autoSword", "getAutoSword()Z", 0)), Reflection.property1(new PropertyReference1Impl(TNTBlock.class, "entities", "getEntities()Ljava/util/Collection;", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new TNTBlock();
        fuse$delegate = Configurable.int$default(INSTANCE, "Fuse", 10, new IntRange(0, 80), null, null, 24, null);
        range$delegate = Configurable.float$default(INSTANCE, "Range", 9.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, 24, null);
        autoSword$delegate = Configurable.boolean$default(INSTANCE, "AutoSword", true, null, 4, null);
        Listenable $this$EntityLookup_u24default$iv = INSTANCE;
        int updateCycle$iv = 1;
        boolean $i$f$EntityLookup = false;
        entities$delegate = new EntityLookup<Object>($this$EntityLookup_u24default$iv, EntityTNTPrimed.class, updateCycle$iv, null, 8, null).filter(arg_0 -> TNTBlock.entities_delegate$lambda$1(TNTBlock::entities_delegate$lambda$0, arg_0)).filter(arg_0 -> TNTBlock.entities_delegate$lambda$3(TNTBlock::entities_delegate$lambda$2, arg_0));
        $this$EntityLookup_u24default$iv = INSTANCE;
        Function1<MotionEvent, Unit> action$iv = TNTBlock::onMotion$lambda$4;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(MotionEvent.class, new EventHook<MotionEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onMotion = Unit.INSTANCE;
    }
}

