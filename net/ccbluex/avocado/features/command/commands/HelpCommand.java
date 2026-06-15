/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.util.Comparator;
import java.util.List;
import joptsimple.internal.Strings;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/command/commands/HelpCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
@SourceDebugExtension(value={"SMAP\nHelpCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HelpCommand.kt\nnet/ccbluex/avocado/features/command/commands/HelpCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1053#2:67\n*S KotlinDebug\n*F\n+ 1 HelpCommand.kt\nnet/ccbluex/avocado/features/command/commands/HelpCommand\n*L\n47#1:67\n*E\n"})
public final class HelpCommand
extends Command {
    @NotNull
    public static final HelpCommand INSTANCE = new HelpCommand();

    private HelpCommand() {
        super("help", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        int maxPage;
        Intrinsics.checkNotNullParameter(args2, "args");
        int page = 1;
        if (args2.length > 1) {
            try {
                page = Integer.parseInt(args2[1]);
            }
            catch (NumberFormatException e2) {
                this.chatSyntaxError();
            }
        }
        if (page <= 0) {
            this.chat("The number you have entered is too low, it must be over 0");
            return;
        }
        double maxPageDouble = (double)Avocado.INSTANCE.getCommandManager().getCommands().size() / 8.0;
        int n = maxPage = maxPageDouble > (double)((int)maxPageDouble) ? (int)maxPageDouble + 1 : (int)maxPageDouble;
        if (page > maxPage) {
            this.chat("The number you have entered is too big, it must be under " + (maxPage - 1) + ".");
            return;
        }
        this.chat("\u00a7c\u00a7lHelp");
        this.chat("\u00a77> Page: \u00a78" + page + " / " + maxPage);
        Iterable $this$sortedBy$iv = Avocado.INSTANCE.getCommandManager().getCommands();
        boolean $i$f$sortedBy = false;
        List commands = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator(){

            public final int compare(T a2, T b2) {
                Command it = (Command)a2;
                boolean bl = false;
                Comparable comparable = (Comparable)((Object)it.getCommand());
                it = (Command)b2;
                Comparable comparable2 = comparable;
                bl = false;
                return ComparisonsKt.compareValues(comparable2, (Comparable)((Object)it.getCommand()));
            }
        });
        for (int i2 = 8 * (page - 1); i2 < 8 * page && i2 < commands.size(); ++i2) {
            Command command2 = (Command)commands.get(i2);
            this.chat("\u00a76> \u00a77" + Avocado.INSTANCE.getCommandManager().getPrefix() + command2.getCommand() + (String)(command2.getAlias().length == 0 ? "" : " \u00a77(\u00a78" + Strings.join(command2.getAlias(), "\u00a77, \u00a78") + "\u00a77)"));
        }
        this.chat("\u00a7a------------\n\u00a77> \u00a7c" + Avocado.INSTANCE.getCommandManager().getPrefix() + "help \u00a78<\u00a77\u00a7lpage\u00a78>");
    }
}

