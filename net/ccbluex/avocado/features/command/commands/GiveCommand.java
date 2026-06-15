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
import net.ccbluex.avocado.utils.inventory.ItemUtils;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/GiveCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGiveCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiveCommand.kt\nnet/ccbluex/avocado/features/command/commands/GiveCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1557#2:66\n1628#2,3:67\n774#2:70\n865#2,2:71\n*S KotlinDebug\n*F\n+ 1 GiveCommand.kt\nnet/ccbluex/avocado/features/command/commands/GiveCommand\n*L\n58#1:66\n58#1:67,3\n59#1:70\n59#1:71,2\n*E\n"})
public final class GiveCommand
extends Command {
    @NotNull
    public static final GiveCommand INSTANCE = new GiveCommand();

    private GiveCommand() {
        String[] stringArray = new String[]{"item", "i", "get"};
        super("give", stringArray);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
        if (entityPlayerSP == null) {
            return;
        }
        EntityPlayerSP thePlayer = entityPlayerSP;
        String string = args2[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String usedAlias = string;
        if (args2.length <= 1) {
            this.chatSyntax(usedAlias + " <item> [amount] [data] [datatag]");
            return;
        }
        if (this.getMc().playerController.isNotCreative()) {
            this.chat("\u00a7c\u00a7lError: \u00a73You need to be in creative mode.");
            return;
        }
        ItemStack itemStack = ItemUtils.INSTANCE.createItem(StringUtils.INSTANCE.toCompleteString(args2, 1));
        if (itemStack == null) {
            this.chatSyntaxError();
            return;
        }
        int emptySlot = thePlayer.inventory.getFirstEmptyStack();
        if (emptySlot != -1) {
            PacketUtils.sendPacket$default(new C10PacketCreativeInventoryAction(emptySlot, itemStack), false, 2, null);
            this.chat("\u00a77Given [\u00a78" + itemStack.getDisplayName() + "\u00a77] * \u00a78" + itemStack.stackSize + "\u00a77 to \u00a78" + this.getMc().session.getUsername() + "\u00a77.");
        } else {
            this.chat("Your inventory is full.");
        }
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
            Set set = Item.itemRegistry.getKeys();
            Intrinsics.checkNotNullExpressionValue(set, "getKeys(...)");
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

