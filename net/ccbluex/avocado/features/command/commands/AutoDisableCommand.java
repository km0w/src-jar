/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.ModuleManager;
import net.ccbluex.avocado.features.module.modules.misc.AutoDisable;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/AutoDisableCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAutoDisableCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoDisableCommand.kt\nnet/ccbluex/avocado/features/command/commands/AutoDisableCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n1863#2,2:103\n774#2:105\n865#2,2:106\n774#2:108\n865#2,2:109\n1557#2:111\n1628#2,3:112\n774#2:115\n865#2,2:116\n1557#2:118\n1628#2,3:119\n*S KotlinDebug\n*F\n+ 1 AutoDisableCommand.kt\nnet/ccbluex/avocado/features/command/commands/AutoDisableCommand\n*L\n69#1:103,2\n82#1:105\n82#1:106,2\n87#1:108\n87#1:109,2\n87#1:111\n87#1:112,3\n92#1:115\n92#1:116,2\n92#1:118\n92#1:119,3\n*E\n"})
public final class AutoDisableCommand
extends Command {
    @NotNull
    public static final AutoDisableCommand INSTANCE = new AutoDisableCommand();

    private AutoDisableCommand() {
        super("autodisable", new String[0]);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length < 2) {
            this.chatSyntax("autodisable <add/remove/list>");
            return;
        }
        String string = args2[1].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        switch (string) {
            case "add": {
                if (args2.length < 3) {
                    this.chatSyntax("autodisable add <module>");
                    return;
                }
                String moduleName = args2[2];
                Module module = ModuleManager.INSTANCE.get(moduleName);
                if (module != null) {
                    if (AutoDisable.INSTANCE.getModules().contains(module)) {
                        this.chat("\u00a7cModule \u00a7b" + moduleName + " \u00a7cis already in the auto-disable list.");
                        break;
                    }
                    AutoDisable.INSTANCE.addModule(module);
                    this.chat("\u00a7b" + moduleName + " \u00a7ahas been added to the auto-disable list.");
                    break;
                }
                this.chat("\u00a7cModule \u00a7b" + moduleName + " \u00a7cnot found.");
                break;
            }
            case "remove": {
                if (args2.length < 3) {
                    this.chatSyntax("autodisable remove <module>");
                    return;
                }
                String moduleName = args2[2];
                Module module = ModuleManager.INSTANCE.get(moduleName);
                if (module != null) {
                    if (AutoDisable.INSTANCE.getModules().contains(module)) {
                        AutoDisable.INSTANCE.removeModule(module);
                        this.chat("\u00a7b" + moduleName + " \u00a76has been removed from the auto-disable list.");
                        break;
                    }
                    this.chat("\u00a7cModule \u00a7b" + moduleName + " \u00a7cis not in the auto-disable list.");
                    break;
                }
                this.chat("\u00a7cModule \u00a7b" + moduleName + " \u00a7cnot found.");
                break;
            }
            case "list": {
                Collection<Module> modules = AutoDisable.INSTANCE.getModules();
                this.chat("Modules in the auto-disable list:");
                Iterable $this$forEach$iv = modules;
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    Module it = (Module)element$iv;
                    boolean bl = false;
                    INSTANCE.chat(it.getName());
                }
                break;
            }
            default: {
                this.chatSyntax("autodisable <add/remove/list>");
            }
        }
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length == 0) {
            return CollectionsKt.emptyList();
        }
        return switch (args2.length) {
            case 1 -> {
                void $this$filterTo$iv$iv;
                String[] var2_2 = new String[]{"add", "remove", "list"};
                Iterable $this$filter$iv = CollectionsKt.listOf(var2_2);
                boolean $i$f$filter = false;
                Iterable var4_7 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    String it = (String)element$iv$iv;
                    boolean $i$a$-filter-AutoDisableCommand$tabComplete$1 = false;
                    if (!StringsKt.startsWith(it, args2[0], true)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                yield (List)destination$iv$iv;
            }
            case 2 -> {
                String v1 = args2[0].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(v1, "toLowerCase(...)");
                String var2_3 = v1;
                if (Intrinsics.areEqual(var2_3, "add")) {
                    void $this$mapTo$iv$iv;
                    void $this$map$iv;
                    Module it;
                    void $this$filterTo$iv$iv;
                    String v2 = args2[1].toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(v2, "toLowerCase(...)");
                    String input = v2;
                    Iterable $this$filter$iv = ModuleManager.INSTANCE;
                    boolean $i$f$filter = false;
                    Iterable $i$f$filterTo = $this$filter$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (Module)element$iv$iv;
                        boolean $i$a$-filter-AutoDisableCommand$tabComplete$2 = false;
                        String v3 = it.getName().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(v3, "toLowerCase(...)");
                        if (!StringsKt.startsWith$default(v3, input, false, 2, null)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv;
                    boolean $i$f$map = false;
                    $this$filterTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    boolean $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        it = (Module)item$iv$iv;
                        Collection var13_32 = destination$iv$iv;
                        boolean $i$a$-map-AutoDisableCommand$tabComplete$3 = false;
                        var13_32.add(it.getName());
                    }
                    yield (List)destination$iv$iv;
                }
                if (Intrinsics.areEqual(var2_3, "remove")) {
                    void $this$map$iv;
                    Module it;
                    void $this$filterTo$iv$iv;
                    String v4 = args2[1].toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(v4, "toLowerCase(...)");
                    String input = v4;
                    Iterable $this$filter$iv = AutoDisable.INSTANCE.getModules();
                    boolean $i$f$filter = false;
                    Iterable $this$mapTo$iv$iv = $this$filter$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (Module)element$iv$iv;
                        boolean $i$a$-filter-AutoDisableCommand$tabComplete$4 = false;
                        String v5 = it.getName().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(v5, "toLowerCase(...)");
                        if (!StringsKt.startsWith$default(v5, input, false, 2, null)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = (List)destination$iv$iv;
                    boolean $i$f$map = false;
                    $this$filterTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    boolean $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        it = (Module)item$iv$iv;
                        Collection var13_33 = destination$iv$iv;
                        boolean $i$a$-map-AutoDisableCommand$tabComplete$5 = false;
                        var13_33.add(it.getName());
                    }
                    yield (List)destination$iv$iv;
                }
                yield CollectionsKt.emptyList();
            }
            default -> CollectionsKt.emptyList();
        };
    }
}

