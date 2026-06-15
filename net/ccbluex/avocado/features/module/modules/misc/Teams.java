/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u001b\u0010\u0010\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0011\u0010\u0007\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/Teams;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "scoreboard", "", "getScoreboard", "()Z", "scoreboard$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "nameColor", "getNameColor", "nameColor$delegate", "armorColor", "getArmorColor", "armorColor$delegate", "gommeSW", "getGommeSW", "gommeSW$delegate", "isInYourTeam", "entity", "Lnet/minecraft/entity/EntityLivingBase;", "Avocado"})
public final class Teams
extends Module {
    @NotNull
    public static final Teams INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final BoolValue scoreboard$delegate;
    @NotNull
    private static final BoolValue nameColor$delegate;
    @NotNull
    private static final BoolValue armorColor$delegate;
    @NotNull
    private static final BoolValue gommeSW$delegate;

    private Teams() {
        super("Teams", Category.MISC, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final boolean getScoreboard() {
        return (Boolean)scoreboard$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[0]);
    }

    private final boolean getNameColor() {
        return (Boolean)nameColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[1]);
    }

    private final boolean getArmorColor() {
        return (Boolean)armorColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[2]);
    }

    private final boolean getGommeSW() {
        return (Boolean)gommeSW$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[3]);
    }

    public final boolean isInYourTeam(@NotNull EntityLivingBase entity) {
        String clientName;
        String targetName;
        Intrinsics.checkNotNullParameter(entity, "entity");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return false;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        if (this.getScoreboard() && thePlayer.getTeam() != null && entity.getTeam() != null && thePlayer.getTeam().isSameTeam(entity.getTeam())) {
            return true;
        }
        IChatComponent displayName = thePlayer.getDisplayName();
        if (this.getGommeSW() && displayName != null && entity.getDisplayName() != null) {
            String string = entity.getDisplayName().getFormattedText();
            Intrinsics.checkNotNullExpressionValue(string, "getFormattedText(...)");
            targetName = StringsKt.replace$default(string, "\u00a7r", "", false, 4, null);
            String string2 = displayName.getFormattedText();
            Intrinsics.checkNotNullExpressionValue(string2, "getFormattedText(...)");
            clientName = StringsKt.replace$default(string2, "\u00a7r", "", false, 4, null);
            if (StringsKt.startsWith$default(targetName, "T", false, 2, null) && StringsKt.startsWith$default(clientName, "T", false, 2, null) && Character.isDigit(targetName.charAt(1)) && Character.isDigit(clientName.charAt(1))) {
                return targetName.charAt(1) == clientName.charAt(1);
            }
        }
        if (this.getNameColor() && displayName != null && entity.getDisplayName() != null) {
            String string = entity.getDisplayName().getFormattedText();
            Intrinsics.checkNotNullExpressionValue(string, "getFormattedText(...)");
            targetName = StringsKt.replace$default(string, "\u00a7r", "", false, 4, null);
            String string3 = displayName.getFormattedText();
            Intrinsics.checkNotNullExpressionValue(string3, "getFormattedText(...)");
            clientName = StringsKt.replace$default(string3, "\u00a7r", "", false, 4, null);
            return StringsKt.startsWith$default(targetName, "\u00a7" + clientName.charAt(1), false, 2, null);
        }
        if (this.getArmorColor()) {
            for (int i2 = 0; i2 < 4; ++i2) {
                ItemArmor entityItem;
                ItemStack entityArmor;
                ItemArmor playerItem;
                ItemStack playerArmor;
                Item item;
                if (thePlayer.getCurrentArmor(i2) == null || entity.getCurrentArmor(i2) == null || ((item = playerArmor.getItem()) instanceof ItemArmor ? (ItemArmor)item : null) == null) continue;
                playerItem = playerItem;
                Item item2 = entityArmor.getItem();
                if ((item2 instanceof ItemArmor ? (ItemArmor)item2 : null) == null) continue;
                entityItem = entityItem;
                if (playerItem.getColor(playerArmor) != entityItem.getColor(entityArmor) || entityItem.getArmorMaterial() != ItemArmor.ArmorMaterial.LEATHER) continue;
                return true;
            }
        }
        return false;
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Teams.class, "scoreboard", "getScoreboard()Z", 0)), Reflection.property1(new PropertyReference1Impl(Teams.class, "nameColor", "getNameColor()Z", 0)), Reflection.property1(new PropertyReference1Impl(Teams.class, "armorColor", "getArmorColor()Z", 0)), Reflection.property1(new PropertyReference1Impl(Teams.class, "gommeSW", "getGommeSW()Z", 0))};
        $$delegatedProperties = kPropertyArray;
        INSTANCE = new Teams();
        scoreboard$delegate = Configurable.boolean$default(INSTANCE, "ScoreboardTeam", true, null, 4, null);
        nameColor$delegate = Configurable.boolean$default(INSTANCE, "NameColor", true, null, 4, null);
        armorColor$delegate = Configurable.boolean$default(INSTANCE, "ArmorColor", true, null, 4, null);
        gommeSW$delegate = Configurable.boolean$default(INSTANCE, "GommeSW", false, null, 4, null);
    }
}

