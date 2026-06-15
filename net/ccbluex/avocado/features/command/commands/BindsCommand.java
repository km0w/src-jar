/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/command/commands/BindsCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
@SourceDebugExtension(value={"SMAP\nBindsCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindsCommand.kt\nnet/ccbluex/avocado/features/command/commands/BindsCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1863#2,2:36\n*S KotlinDebug\n*F\n+ 1 BindsCommand.kt\nnet/ccbluex/avocado/features/command/commands/BindsCommand\n*L\n28#1:36,2\n*E\n"})
public final class BindsCommand
extends Command {
    @NotNull
    public static final BindsCommand INSTANCE = new BindsCommand();

    private BindsCommand() {
        super("binds", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length > 1 && StringsKt.equals(args2[1], "clear", true)) {
            for (Module module : Avocado.INSTANCE.getModuleManager()) {
                module.setKeyBind(0);
            }
            this.chat("Removed all binds.");
            return;
        }
        this.chat("\u00a7c\u00a7lBinds");
        Iterable $this$forEach$iv = Avocado.INSTANCE.getModuleManager();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Module it = (Module)element$iv;
            boolean bl = false;
            if (it.getKeyBind() == 0) continue;
            INSTANCE.chat("\u00a76> \u00a7c" + Module.getName$default(it, false, 1, null) + ": \u00a7a\u00a7l" + Keyboard.getKeyName(it.getKeyBind()));
        }
        this.chatSyntax("binds clear");
    }
}

