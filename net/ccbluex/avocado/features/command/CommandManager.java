/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.command.commands.AutoDisableCommand;
import net.ccbluex.avocado.features.command.commands.BindCommand;
import net.ccbluex.avocado.features.command.commands.BindsCommand;
import net.ccbluex.avocado.features.command.commands.EnchantCommand;
import net.ccbluex.avocado.features.command.commands.FriendCommand;
import net.ccbluex.avocado.features.command.commands.GiveCommand;
import net.ccbluex.avocado.features.command.commands.HClipCommand;
import net.ccbluex.avocado.features.command.commands.HelpCommand;
import net.ccbluex.avocado.features.command.commands.HoloStandCommand;
import net.ccbluex.avocado.features.command.commands.HurtCommand;
import net.ccbluex.avocado.features.command.commands.LocalSettingsCommand;
import net.ccbluex.avocado.features.command.commands.LocalThemesCommand;
import net.ccbluex.avocado.features.command.commands.PacketDebuggerCommand;
import net.ccbluex.avocado.features.command.commands.PanicCommand;
import net.ccbluex.avocado.features.command.commands.PingCommand;
import net.ccbluex.avocado.features.command.commands.PrefixCommand;
import net.ccbluex.avocado.features.command.commands.ReloadCommand;
import net.ccbluex.avocado.features.command.commands.RemoteViewCommand;
import net.ccbluex.avocado.features.command.commands.RenameCommand;
import net.ccbluex.avocado.features.command.commands.SayCommand;
import net.ccbluex.avocado.features.command.commands.ScriptManagerCommand;
import net.ccbluex.avocado.features.command.commands.ServerInfoCommand;
import net.ccbluex.avocado.features.command.commands.ShortcutCommand;
import net.ccbluex.avocado.features.command.commands.TacoCommand;
import net.ccbluex.avocado.features.command.commands.TargetCommand;
import net.ccbluex.avocado.features.command.commands.TeleportCommand;
import net.ccbluex.avocado.features.command.commands.ToggleCommand;
import net.ccbluex.avocado.features.command.commands.UsernameCommand;
import net.ccbluex.avocado.features.command.commands.VClipCommand;
import net.ccbluex.avocado.features.command.shortcuts.Shortcut;
import net.ccbluex.avocado.features.command.shortcuts.ShortcutParser;
import net.ccbluex.avocado.features.command.special.XrayCommand;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u000e\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u000bJ\u001d\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002\u00a2\u0006\u0002\u0010\u001dJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001f\u001a\u00020\u000bJ\u000e\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0006J\u0016\u0010\"\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000bJ\u000e\u0010$\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u000bJ\u0010\u0010%\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006&"}, d2={"Lnet/ccbluex/avocado/features/command/CommandManager;", "", "<init>", "()V", "commands", "", "Lnet/ccbluex/avocado/features/command/Command;", "getCommands", "()Ljava/util/List;", "latestAutoComplete", "", "", "getLatestAutoComplete", "()[Ljava/lang/String;", "setLatestAutoComplete", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "prefix", "getPrefix", "()Ljava/lang/String;", "setPrefix", "(Ljava/lang/String;)V", "registerCommands", "", "executeCommands", "input", "autoComplete", "", "getCompletions", "(Ljava/lang/String;)[Ljava/lang/String;", "getCommand", "name", "registerCommand", "command", "registerShortcut", "script", "unregisterShortcut", "unregisterCommand", "Avocado"})
@SourceDebugExtension(value={"SMAP\nCommandManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommandManager.kt\nnet/ccbluex/avocado/features/command/CommandManager\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n37#2,2:173\n37#2,2:175\n37#2,2:177\n37#2,2:194\n37#2,2:201\n1611#3,9:179\n1863#3:188\n1864#3:192\n1620#3:193\n1557#3:198\n1628#3,2:199\n1630#3:203\n1310#4,2:189\n12574#4,2:196\n1#5:191\n*S KotlinDebug\n*F\n+ 1 CommandManager.kt\nnet/ccbluex/avocado/features/command/CommandManager\n*L\n68#1:173,2\n112#1:175,2\n118#1:177,2\n127#1:194,2\n148#1:201,2\n120#1:179,9\n120#1:188\n120#1:192\n120#1:193\n145#1:198\n145#1:199,2\n145#1:203\n123#1:189,2\n135#1:196,2\n120#1:191\n*E\n"})
public final class CommandManager {
    @NotNull
    public static final CommandManager INSTANCE = new CommandManager();
    @NotNull
    private static final List<Command> commands = new ArrayList();
    @NotNull
    private static String[] latestAutoComplete = new String[0];
    @NotNull
    private static String prefix = ".";

    private CommandManager() {
    }

    @NotNull
    public final List<Command> getCommands() {
        return commands;
    }

    @NotNull
    public final String[] getLatestAutoComplete() {
        return latestAutoComplete;
    }

    public final void setLatestAutoComplete(@NotNull String[] stringArray) {
        Intrinsics.checkNotNullParameter(stringArray, "<set-?>");
        latestAutoComplete = stringArray;
    }

    @NotNull
    public final String getPrefix() {
        return prefix;
    }

    public final void setPrefix(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        prefix = string;
    }

    public final void registerCommands() {
        commands.clear();
        this.registerCommand(AutoDisableCommand.INSTANCE);
        this.registerCommand(BindCommand.INSTANCE);
        this.registerCommand(VClipCommand.INSTANCE);
        this.registerCommand(HClipCommand.INSTANCE);
        this.registerCommand(HelpCommand.INSTANCE);
        this.registerCommand(SayCommand.INSTANCE);
        this.registerCommand(FriendCommand.INSTANCE);
        this.registerCommand(PacketDebuggerCommand.INSTANCE);
        this.registerCommand(LocalSettingsCommand.INSTANCE);
        this.registerCommand(LocalThemesCommand.INSTANCE);
        this.registerCommand(ServerInfoCommand.INSTANCE);
        this.registerCommand(ToggleCommand.INSTANCE);
        this.registerCommand(HurtCommand.INSTANCE);
        this.registerCommand(GiveCommand.INSTANCE);
        this.registerCommand(UsernameCommand.INSTANCE);
        this.registerCommand(TargetCommand.INSTANCE);
        this.registerCommand(TacoCommand.INSTANCE);
        this.registerCommand(BindsCommand.INSTANCE);
        this.registerCommand(HoloStandCommand.INSTANCE);
        this.registerCommand(PanicCommand.INSTANCE);
        this.registerCommand(PingCommand.INSTANCE);
        this.registerCommand(RenameCommand.INSTANCE);
        this.registerCommand(EnchantCommand.INSTANCE);
        this.registerCommand(ReloadCommand.INSTANCE);
        this.registerCommand(ScriptManagerCommand.INSTANCE);
        this.registerCommand(RemoteViewCommand.INSTANCE);
        this.registerCommand(PrefixCommand.INSTANCE);
        this.registerCommand(ShortcutCommand.INSTANCE);
        this.registerCommand(XrayCommand.INSTANCE);
        this.registerCommand(TeleportCommand.INSTANCE);
    }

    public final void executeCommands(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (!StringsKt.startsWith$default(input, prefix, false, 2, null)) {
            return;
        }
        Object object = new char[]{' '};
        Collection $this$toTypedArray$iv = StringsKt.split$default((CharSequence)StringsKt.removePrefix(input, (CharSequence)prefix), object, false, 0, 6, null);
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        String[] args2 = thisCollection$iv.toArray(new String[0]);
        object = commands.iterator();
        while (object.hasNext()) {
            Command command2 = (Command)object.next();
            if (StringsKt.equals(args2[0], command2.getCommand(), true)) {
                command2.execute(args2);
                return;
            }
            for (String alias : command2.getAlias()) {
                if (!StringsKt.equals(args2[0], alias, true)) continue;
                command2.execute(args2);
                return;
            }
        }
        ClientUtilsKt.chat("\u00a7cCommand not found. Type " + prefix + "help to view all commands.");
    }

    public final boolean autoComplete(@NotNull String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        String[] stringArray = this.getCompletions(input);
        if (stringArray == null) {
            stringArray = latestAutoComplete = new String[]{};
        }
        return StringsKt.startsWith$default(input, prefix, false, 2, null) && !(latestAutoComplete.length == 0);
    }

    /*
     * WARNING - void declaration
     */
    private final String[] getCompletions(String input) {
        String[] stringArray;
        if (!StringsKt.startsWith$default(input, prefix, false, 2, null)) {
            return null;
        }
        String rawInput = StringsKt.removePrefix(input, (CharSequence)prefix);
        char[] cArray = new char[]{' '};
        String[] $this$toTypedArray$iv = (String[])StringsKt.split$default((CharSequence)rawInput, cArray, false, 0, 6, null);
        boolean $i$f$toTypedArray = false;
        String[] thisCollection$iv = $this$toTypedArray$iv;
        String[] args2 = thisCollection$iv.toArray(new String[0]);
        if (args2.length > 1) {
            List<String> tabCompletions;
            List<String> list;
            Command command2;
            Command command3 = command2 = this.getCommand(args2[0]);
            if (command3 != null) {
                thisCollection$iv = args2;
                int n = 1;
                int n2 = args2.length;
                list = command3.tabComplete(ArraysKt.copyOfRange(thisCollection$iv, n, n2));
            } else {
                list = null;
            }
            List<String> list2 = tabCompletions = list;
            if (list2 != null) {
                $this$toTypedArray$iv = list2;
                boolean $i$f$toTypedArray2 = false;
                Iterable thisCollection$iv2 = $this$toTypedArray$iv;
                stringArray = thisCollection$iv2.toArray(new String[0]);
            } else {
                stringArray = null;
            }
        } else {
            void $this$mapNotNullTo$iv$iv;
            Iterable $this$mapNotNull$iv = commands;
            boolean $i$f$mapNotNull = false;
            $this$toTypedArray$iv = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator2 = $this$forEach$iv$iv$iv.iterator();
            while (iterator2.hasNext()) {
                String string;
                String string2;
                block13: {
                    Object element$iv$iv$iv;
                    Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                    boolean bl = false;
                    Command command4 = (Command)element$iv$iv;
                    boolean bl2 = false;
                    if (StringsKt.startsWith(command4.getCommand(), rawInput, true)) {
                        string2 = command4.getCommand();
                    } else {
                        String[] $this$firstOrNull$iv = command4.getAlias();
                        boolean $i$f$firstOrNull = false;
                        int n = $this$firstOrNull$iv.length;
                        for (int j = 0; j < n; ++j) {
                            String element$iv;
                            String alias = element$iv = $this$firstOrNull$iv[j];
                            boolean bl3 = false;
                            if (!StringsKt.startsWith(alias, rawInput, true)) continue;
                            string2 = element$iv;
                            break block13;
                        }
                        string2 = null;
                    }
                }
                if (string2 == null) {
                    string = null;
                } else {
                    String alias = string2;
                    string = prefix + alias;
                }
                if (string == null) continue;
                String it$iv$iv = string;
                boolean bl = false;
                destination$iv$iv.add(it$iv$iv);
            }
            $this$mapNotNull$iv = (List)destination$iv$iv;
            $i$f$toTypedArray = false;
            thisCollection$iv = $this$toTypedArray$iv;
            stringArray = thisCollection$iv.toArray(new String[0]);
        }
        return stringArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Nullable
    public final Command getCommand(@NotNull String name) {
        Object t;
        Object v0;
        boolean bl;
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable iterable = commands;
        Iterator iterator2 = iterable.iterator();
        do {
            block8: {
                block7: {
                    boolean bl2;
                    block6: {
                        if (!iterator2.hasNext()) {
                            v0 = null;
                            return v0;
                        }
                        t = iterator2.next();
                        Command it = (Command)t;
                        boolean bl3 = false;
                        if (StringsKt.equals(it.getCommand(), name, true)) break block7;
                        String[] $this$any$iv = it.getAlias();
                        boolean $i$f$any = false;
                        int n = $this$any$iv.length;
                        for (int j = 0; j < n; ++j) {
                            String element$iv;
                            String alias = element$iv = $this$any$iv[j];
                            boolean bl4 = false;
                            if (!StringsKt.equals(alias, name, true)) continue;
                            bl2 = true;
                            break block6;
                        }
                        bl2 = false;
                    }
                    if (!bl2) break block8;
                }
                bl = true;
                continue;
            }
            bl = false;
        } while (!bl);
        v0 = t;
        return v0;
    }

    public final boolean registerCommand(@NotNull Command command2) {
        Intrinsics.checkNotNullParameter(command2, "command");
        return commands.add(command2);
    }

    /*
     * WARNING - void declaration
     */
    public final void registerShortcut(@NotNull String name, @NotNull String script) {
        Collection<Pair<Command, String[]>> collection;
        Collection destination$iv$iv;
        CommandManager commandManager;
        String string;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(script, "script");
        if (this.getCommand(name) == null) {
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            Iterable iterable = ShortcutParser.INSTANCE.parse(script);
            string = name;
            commandManager = this;
            boolean $i$f$map = false;
            void var5_7 = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                Command command2;
                void it;
                List list = (List)item$iv$iv;
                collection = destination$iv$iv;
                boolean bl = false;
                if (INSTANCE.getCommand((String)it.get(0)) == null) {
                    throw new IllegalArgumentException("Command " + it.get(0) + " not found!");
                }
                Collection $this$toTypedArray$iv = (Collection)it;
                boolean $i$f$toTypedArray = false;
                Collection thisCollection$iv = $this$toTypedArray$iv;
                collection.add(TuplesKt.to(command2, thisCollection$iv.toArray(new String[0])));
            }
        } else {
            throw new IllegalArgumentException("Command already exists!");
        }
        collection = (List)destination$iv$iv;
        List list = collection;
        String string2 = string;
        commandManager.registerCommand(new Shortcut(string2, list));
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getShortcutsConfig(), false, 2, null);
    }

    public final boolean unregisterShortcut(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        boolean removed = commands.removeIf(arg_0 -> CommandManager.unregisterShortcut$lambda$6(arg_0 -> CommandManager.unregisterShortcut$lambda$5(name, arg_0), arg_0));
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getShortcutsConfig(), false, 2, null);
        return removed;
    }

    public final boolean unregisterCommand(@Nullable Command command2) {
        return TypeIntrinsics.asMutableCollection(commands).remove(command2);
    }

    private static final boolean unregisterShortcut$lambda$5(String $name, Command it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof Shortcut && StringsKt.equals(it.getCommand(), $name, true);
    }

    private static final boolean unregisterShortcut$lambda$6(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }
}

