/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/EnchantCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nEnchantCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnchantCommand.kt\nnet/ccbluex/avocado/features/command/commands/EnchantCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1557#2:80\n1628#2,3:81\n774#2:84\n865#2,2:85\n*S KotlinDebug\n*F\n+ 1 EnchantCommand.kt\nnet/ccbluex/avocado/features/command/commands/EnchantCommand\n*L\n72#1:80\n72#1:81,3\n73#1:84\n73#1:85,2\n*E\n"})
public final class EnchantCommand
extends Command {
    @NotNull
    public static final EnchantCommand INSTANCE = new EnchantCommand();

    private EnchantCommand() {
        super("enchant", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length > 2) {
            int n;
            int n2;
            ItemStack item;
            if (this.getMc().playerController.isNotCreative()) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to be in creative mode.");
                return;
            }
            EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
            ItemStack itemStack = item = entityPlayerSP != null ? entityPlayerSP.getHeldItem() : null;
            if ((itemStack != null ? itemStack.getItem() : null) == null) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to hold an item.");
                return;
            }
            try {
                n2 = Integer.parseInt(args2[1]);
            }
            catch (NumberFormatException e2) {
                Enchantment enchantment = Enchantment.getEnchantmentByLocation(args2[1]);
                if (enchantment == null) {
                    this.chat("There is no enchantment with the name '" + args2[1] + "'");
                    return;
                }
                n2 = enchantment.effectId;
            }
            int enchantID = n2;
            Enchantment enchantment = Enchantment.getEnchantmentById(enchantID);
            if (enchantment == null) {
                this.chat("There is no enchantment with the ID '" + enchantID + "'");
                return;
            }
            try {
                n = Integer.parseInt(args2[2]);
            }
            catch (NumberFormatException e3) {
                this.chatSyntaxError();
                return;
            }
            int level = n;
            item.addEnchantment(enchantment, level);
            PacketUtils.sendPacket$default(new C10PacketCreativeInventoryAction(36 + this.getMc().thePlayer.inventory.currentItem, item), false, 2, null);
            this.chat(enchantment.getTranslatedName(level) + " added to " + item.getDisplayName() + ".");
            return;
        }
        this.chatSyntax("enchant <type> [level]");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length == 0) {
            return CollectionsKt.emptyList();
        }
        if (args2.length == 1) {
            void $this$filterTo$iv$iv;
            String it;
            Iterable $this$mapTo$iv$iv;
            Set<ResourceLocation> set = Enchantment.func_181077_c();
            Intrinsics.checkNotNullExpressionValue(set, "func_181077_c(...)");
            Iterable $this$map$iv = set;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                ResourceLocation resourceLocation = (ResourceLocation)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                String string = ((ResourceLocation)((Object)it)).getResourcePath();
                Intrinsics.checkNotNullExpressionValue(string, "getResourcePath(...)");
                String string2 = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
                collection.add(string2);
            }
            Iterable $this$filter$iv = (List)destination$iv$iv;
            boolean $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                it = (String)element$iv$iv;
                boolean bl = false;
                if (!StringsKt.startsWith(it, args2[0], true)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            return (List)destination$iv$iv;
        }
        return CollectionsKt.emptyList();
    }
}

