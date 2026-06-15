/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.attack;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.potion.Potion;
import net.minecraft.util.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u0007J\u0006\u0010\u000e\u001a\u00020\tJ\u0006\u0010\u000f\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lnet/ccbluex/avocado/utils/attack/CooldownHelper;", "", "<init>", "()V", "lastAttackedTicks", "", "genericAttackSpeed", "", "updateGenericAttackSpeed", "", "itemStack", "Lnet/minecraft/item/ItemStack;", "getAttackCooldownProgressPerTick", "getAttackCooldownProgress", "resetLastAttackedTicks", "incrementLastAttackedTicks", "Avocado"})
public final class CooldownHelper {
    @NotNull
    public static final CooldownHelper INSTANCE = new CooldownHelper();
    private static int lastAttackedTicks;
    private static double genericAttackSpeed;

    private CooldownHelper() {
    }

    /*
     * Unable to fully structure code
     */
    public final void updateGenericAttackSpeed(@Nullable ItemStack itemStack) {
        block13: {
            block17: {
                block18: {
                    block19: {
                        block16: {
                            block15: {
                                block14: {
                                    block12: {
                                        v0 = itemStack;
                                        v1 = var2_2 = v0 != null ? v0.getItem() : null;
                                        if (!(var2_2 instanceof ItemSword)) break block12;
                                        v2 = 1.6;
                                        break block13;
                                    }
                                    if (!(var2_2 instanceof ItemAxe)) break block14;
                                    v3 = itemStack.getItem();
                                    Intrinsics.checkNotNull(v3, "null cannot be cast to non-null type net.minecraft.item.ItemAxe");
                                    axe = (ItemAxe)v3;
                                    v4 = axe.getToolMaterial();
                                    switch (v4 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[v4.ordinal()]) {
                                        case 1: {
                                            v2 = 0.9;
                                            break;
                                        }
                                        case 2: 
                                        case 3: {
                                            v2 = 0.8;
                                            break;
                                        }
                                        default: {
                                            v2 = 1.0;
                                            break;
                                        }
                                    }
                                    break block13;
                                }
                                if (!(var2_2 instanceof ItemPickaxe)) break block15;
                                v2 = 1.2;
                                break block13;
                            }
                            if (!(var2_2 instanceof ItemSpade)) break block16;
                            v2 = 1.0;
                            break block13;
                        }
                        if (!(var2_2 instanceof ItemHoe)) break block17;
                        v5 = itemStack.getItem();
                        Intrinsics.checkNotNull(v5, "null cannot be cast to non-null type net.minecraft.item.ItemHoe");
                        hoe = (ItemHoe)v5;
                        var4_5 = hoe.getMaterialName();
                        if (var4_5 == null) break block18;
                        switch (var4_5.hashCode()) {
                            case -1921929932: {
                                if (!var4_5.equals("DIAMOND")) {
                                    ** break;
                                }
                                break block19;
                            }
                            case 2256072: {
                                if (var4_5.equals("IRON")) break;
                                ** break;
                            }
                            case 79233093: {
                                if (!var4_5.equals("STONE")) ** break;
                                v2 = 2.0;
                                break block13;
                            }
                        }
                        v2 = 3.0;
                        break block13;
                    }
                    v2 = 4.0;
                    break block13;
                }
                v2 = 1.0;
                break block13;
            }
            v2 = CooldownHelper.genericAttackSpeed = 4.0;
        }
        if (MinecraftInstance.mc.thePlayer.isPotionActive(Potion.digSlowdown)) {
            CooldownHelper.genericAttackSpeed *= 1.0 - Math.min(1.0, 0.1 * (double)(MinecraftInstance.mc.thePlayer.getActivePotionEffect(Potion.digSlowdown).getAmplifier() + 1));
        }
        if (MinecraftInstance.mc.thePlayer.isPotionActive(Potion.digSpeed)) {
            CooldownHelper.genericAttackSpeed *= 1.0 + 0.1 * (double)(MinecraftInstance.mc.thePlayer.getActivePotionEffect(Potion.digSpeed).getAmplifier() + 1);
        }
    }

    public final double getAttackCooldownProgressPerTick() {
        return 1.0 / genericAttackSpeed * 20.0;
    }

    public final double getAttackCooldownProgress() {
        return MathHelper.clamp_double((double)((float)lastAttackedTicks + MinecraftInstance.mc.timer.renderPartialTicks) / this.getAttackCooldownProgressPerTick(), 0.0, 1.0);
    }

    public final void resetLastAttackedTicks() {
        lastAttackedTicks = 0;
    }

    public final void incrementLastAttackedTicks() {
        int n = lastAttackedTicks;
        lastAttackedTicks = n + 1;
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[Item.ToolMaterial.values().length];
            try {
                nArray[Item.ToolMaterial.IRON.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Item.ToolMaterial.WOOD.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Item.ToolMaterial.STONE.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

