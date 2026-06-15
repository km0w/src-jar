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
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/PanicCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPanicCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PanicCommand.kt\nnet/ccbluex/avocado/features/command/commands/PanicCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n774#2:57\n865#2,2:58\n774#2:60\n865#2,2:61\n774#2:63\n865#2,2:64\n774#2:66\n865#2,2:67\n774#2:69\n865#2,2:70\n*S KotlinDebug\n*F\n+ 1 PanicCommand.kt\nnet/ccbluex/avocado/features/command/commands/PanicCommand\n*L\n10#1:57\n10#1:58,2\n18#1:60\n18#1:61,2\n23#1:63\n23#1:64,2\n31#1:66\n31#1:67,2\n51#1:69\n51#1:70,2\n*E\n"})
public final class PanicCommand
extends Command {
    @NotNull
    public static final PanicCommand INSTANCE = new PanicCommand();

    private PanicCommand() {
        super("panic", new String[0]);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void execute(@NotNull String[] args2) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter(args2, "args");
        Iterable $this$filter$iv = Avocado.INSTANCE.getModuleManager();
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo2 = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            Module it = (Module)element$iv$iv;
            boolean bl = false;
            if (!it.getState()) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        List modules = (List)destination$iv$iv;
        Object msg = null;
        if (args2.length > 1 && ((CharSequence)args2[1]).length() > 0) {
            String string = args2[1].toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            String string2 = string;
            if (Intrinsics.areEqual(string2, "all")) {
                msg = "all";
            } else if (Intrinsics.areEqual(string2, "nonrender")) {
                void $this$filterTo$iv$iv2;
                Iterable $this$filter$iv2 = modules;
                boolean $i$f$filter2 = false;
                Iterable $i$f$filterTo2 = $this$filter$iv2;
                destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo3 = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv2) {
                    Module it = (Module)element$iv$iv;
                    boolean bl = false;
                    if (!(it.getCategory() != Category.RENDER)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                modules = (List)destination$iv$iv;
                msg = "all non-render";
            } else {
                void $this$filterTo$iv$iv3;
                void $this$filterTo$iv$iv4;
                Iterable $this$filter$iv3 = Category.getEntries();
                boolean $i$f$filter3 = false;
                destination$iv$iv = $this$filter$iv3;
                Iterable destination$iv$iv2 = new ArrayList();
                boolean $i$f$filterTo4 = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv4) {
                    Category it = (Category)((Object)element$iv$iv);
                    boolean bl = false;
                    if (!StringsKt.equals(it.getDisplayName(), args2[1], true)) continue;
                    destination$iv$iv2.add(element$iv$iv);
                }
                List categories = (List)destination$iv$iv2;
                if (categories.isEmpty()) {
                    this.chat("Category " + args2[1] + " not found");
                    return;
                }
                Category category = (Category)((Object)categories.get(0));
                Iterable $this$filter$iv4 = modules;
                boolean $i$f$filter4 = false;
                destination$iv$iv2 = $this$filter$iv4;
                Collection destination$iv$iv3 = new ArrayList();
                boolean $i$f$filterTo5 = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv3) {
                    Module it = (Module)element$iv$iv;
                    boolean bl = false;
                    if (!(it.getCategory() == category)) continue;
                    destination$iv$iv3.add(element$iv$iv);
                }
                modules = (List)destination$iv$iv3;
                msg = "all " + category.getDisplayName();
            }
        } else {
            this.chatSyntax("panic <all/nonrender/combat/player/movement/render/world/misc/exploit/fun>");
            return;
        }
        for (Module module : modules) {
            module.setState(false);
        }
        this.chat("Disabled " + (String)msg + " modules.");
    }

    /*
     * WARNING - void declaration
     */
    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        List list;
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length == 0) {
            return CollectionsKt.emptyList();
        }
        if (args2.length == 1) {
            void $this$filterTo$iv$iv;
            String[] stringArray = new String[]{"all", "nonrender", "combat", "player", "movement", "render", "world", "misc", "exploit", "fun"};
            Iterable $this$filter$iv = CollectionsKt.listOf(stringArray);
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                String it = (String)element$iv$iv;
                boolean bl = false;
                if (!StringsKt.startsWith(it, args2[0], true)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            list = (List)destination$iv$iv;
        } else {
            list = CollectionsKt.emptyList();
        }
        return list;
    }
}

