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
import net.ccbluex.avocado.utils.attack.EntityUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/TargetCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTargetCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TargetCommand.kt\nnet/ccbluex/avocado/features/command/commands/TargetCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n774#2:58\n865#2,2:59\n*S KotlinDebug\n*F\n+ 1 TargetCommand.kt\nnet/ccbluex/avocado/features/command/commands/TargetCommand\n*L\n52#1:58\n52#1:59,2\n*E\n"})
public final class TargetCommand
extends Command {
    @NotNull
    public static final TargetCommand INSTANCE = new TargetCommand();

    private TargetCommand() {
        super("target", new String[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void execute(@NotNull String[] args2) {
        block10: {
            block9: {
                Intrinsics.checkNotNullParameter(args2, "args");
                if (args2.length <= 1) {
                    this.chatSyntax("target <player/mob/animal/invisible>");
                }
                String string = args2[1].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                switch (string2.hashCode()) {
                    case 108288: {
                        if (string2.equals("mob")) break;
                        return;
                    }
                    case -1413116420: {
                        if (!string2.equals("animal")) {
                            return;
                        }
                        break block9;
                    }
                    case -1901805651: {
                        if (!string2.equals("invisible")) {
                            return;
                        }
                        break block10;
                    }
                    case -985752863: {
                        if (!string2.equals("player")) return;
                        EntityUtils.Targets.INSTANCE.setPlayer(!EntityUtils.Targets.INSTANCE.getPlayer());
                        this.chat("\u00a77Target player toggled " + (EntityUtils.Targets.INSTANCE.getPlayer() ? "on" : "off") + ".");
                        this.playEdit();
                        return;
                    }
                }
                EntityUtils.Targets.INSTANCE.setMob(!EntityUtils.Targets.INSTANCE.getMob());
                this.chat("\u00a77Target mob toggled " + (EntityUtils.Targets.INSTANCE.getMob() ? "on" : "off") + ".");
                this.playEdit();
                return;
            }
            EntityUtils.Targets.INSTANCE.setAnimal(!EntityUtils.Targets.INSTANCE.getAnimal());
            this.chat("\u00a77Target animal toggled " + (EntityUtils.Targets.INSTANCE.getAnimal() ? "on" : "off") + ".");
            this.playEdit();
            return;
        }
        EntityUtils.Targets.INSTANCE.setInvisible(!EntityUtils.Targets.INSTANCE.getInvisible());
        this.chat("\u00a77Target Invisible toggled " + (EntityUtils.Targets.INSTANCE.getInvisible() ? "on" : "off") + ".");
        this.playEdit();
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
            String[] stringArray = new String[]{"player", "mob", "animal", "invisible"};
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

