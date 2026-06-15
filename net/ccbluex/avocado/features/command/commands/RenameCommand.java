/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.client.PacketUtils;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/command/commands/RenameCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
public final class RenameCommand
extends Command {
    @NotNull
    public static final RenameCommand INSTANCE = new RenameCommand();

    private RenameCommand() {
        super("rename", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length > 1) {
            ItemStack item;
            if (this.getMc().playerController.isNotCreative()) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to be in creative mode.");
                return;
            }
            ItemStack itemStack = item = this.getMc().thePlayer.getHeldItem();
            if ((itemStack != null ? itemStack.getItem() : null) == null) {
                this.chat("\u00a7c\u00a7lError: \u00a73You need to hold a item.");
                return;
            }
            item.setStackDisplayName(ColorUtils.INSTANCE.translateAlternateColorCodes(StringUtils.INSTANCE.toCompleteString(args2, 1)));
            PacketUtils.sendPacket$default(new C10PacketCreativeInventoryAction(36 + this.getMc().thePlayer.inventory.currentItem, item), false, 2, null);
            this.chat("\u00a73Item renamed to '" + item.getDisplayName() + "\u00a73'");
            return;
        }
        this.chatSyntax("rename <name>");
    }
}

