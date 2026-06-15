/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.command.Command;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/command/commands/VClipCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
public final class VClipCommand
extends Command {
    @NotNull
    public static final VClipCommand INSTANCE = new VClipCommand();

    private VClipCommand() {
        super("vclip", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length > 1) {
            try {
                double y = Double.parseDouble(args2[1]);
                EntityPlayerSP entityPlayerSP = this.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return;
                }
                EntityPlayerSP player = entityPlayerSP;
                Entity entity = player.isRiding() ? player.ridingEntity : (Entity)player;
                entity.setPosition(entity.posX, entity.posY + y, entity.posZ);
                this.chat("You were teleported.");
            }
            catch (NumberFormatException ex) {
                this.chatSyntaxError();
            }
            return;
        }
        this.chatSyntax("vclip <value>");
    }
}

