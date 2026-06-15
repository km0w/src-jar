/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command;

import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.MinecraftInstanceKt;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\t\b&\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005\"\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H&\u00a2\u0006\u0002\u0010\u0010J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0016\u00a2\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0003H\u0004J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0003H\u0004J\u001b\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0004\u00a2\u0006\u0002\u0010\u0010J\b\u0010\u0019\u001a\u00020\u000eH\u0004J\b\u0010\u001a\u001a\u00020\u000eH\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u001b"}, d2={"Lnet/ccbluex/avocado/features/command/Command;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "command", "", "alias", "", "<init>", "(Ljava/lang/String;[Ljava/lang/String;)V", "getCommand", "()Ljava/lang/String;", "getAlias", "()[Ljava/lang/String;", "[Ljava/lang/String;", "execute", "", "args", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "chat", "msg", "chatSyntax", "syntax", "syntaxes", "chatSyntaxError", "playEdit", "Avocado"})
public abstract class Command
implements MinecraftInstance {
    @NotNull
    private final String command;
    @NotNull
    private final String[] alias;

    public Command(@NotNull String command2, String ... alias) {
        Intrinsics.checkNotNullParameter(command2, "command");
        Intrinsics.checkNotNullParameter(alias, "alias");
        this.command = command2;
        this.alias = alias;
    }

    @NotNull
    public final String getCommand() {
        return this.command;
    }

    @NotNull
    public final String[] getAlias() {
        return this.alias;
    }

    public abstract void execute(@NotNull String[] var1);

    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        return CollectionsKt.emptyList();
    }

    protected final void chat(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ClientUtilsKt.chat("\u00a73" + msg);
    }

    protected final void chatSyntax(@NotNull String syntax) {
        Intrinsics.checkNotNullParameter(syntax, "syntax");
        this.chat("\u00a73Syntax: \u00a77" + Avocado.INSTANCE.getCommandManager().getPrefix() + syntax);
    }

    protected final void chatSyntax(@NotNull String[] syntaxes) {
        Intrinsics.checkNotNullParameter(syntaxes, "syntaxes");
        this.chat("\u00a73Syntax:");
        for (String syntax : syntaxes) {
            String string = Avocado.INSTANCE.getCommandManager().getPrefix();
            String string2 = syntax.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
            this.chat("\u00a78> \u00a77" + string + this.command + " " + string2);
        }
    }

    protected final void chatSyntaxError() {
        this.chat("\u00a73Syntax error");
    }

    protected final void playEdit() {
        MinecraftInstanceKt.playSound$default(this.getMc(), MinecraftInstanceKt.asResourceLocation("random.anvil_use"), 0.0f, 2, null);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }
}

