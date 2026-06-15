/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/RemoteViewCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nRemoteViewCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteViewCommand.kt\nnet/ccbluex/avocado/features/command/commands/RemoteViewCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1611#2,9:50\n1863#2:59\n1864#2:62\n1620#2:63\n1#3:60\n1#3:61\n*S KotlinDebug\n*F\n+ 1 RemoteViewCommand.kt\nnet/ccbluex/avocado/features/command/commands/RemoteViewCommand\n*L\n42#1:50,9\n42#1:59\n42#1:62\n42#1:63\n42#1:61\n*E\n"})
public final class RemoteViewCommand
extends Command {
    @NotNull
    public static final RemoteViewCommand INSTANCE = new RemoteViewCommand();

    private RemoteViewCommand() {
        String[] stringArray = new String[]{"rv"};
        super("remoteview", stringArray);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (args2.length < 2) {
            if (!Intrinsics.areEqual(this.getMc().getRenderViewEntity(), this.getMc().thePlayer)) {
                this.getMc().setRenderViewEntity(this.getMc().thePlayer);
                return;
            }
            this.chatSyntax("remoteview <username>");
            return;
        }
        String targetName = args2[1];
        for (Entity entity : this.getMc().theWorld.loadedEntityList) {
            if (!Intrinsics.areEqual(targetName, entity.getName())) continue;
            this.getMc().setRenderViewEntity(entity);
            this.chat("Now viewing perspective of \u00a78" + entity.getName() + "\u00a73.");
            this.chat("Execute \u00a78" + Avocado.INSTANCE.getCommandManager().getPrefix() + "remoteview \u00a73again to go back to yours.");
            break;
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
            void $this$mapNotNullTo$iv$iv;
            List list = this.getMc().theWorld.playerEntities;
            Intrinsics.checkNotNullExpressionValue(list, "playerEntities");
            Iterable $this$mapNotNull$iv = list;
            boolean $i$f$mapNotNull = false;
            Iterable iterable = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator2 = $this$forEach$iv$iv$iv.iterator();
            while (iterator2.hasNext()) {
                String string;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                boolean bl = false;
                EntityPlayer it = (EntityPlayer)element$iv$iv;
                boolean bl2 = false;
                if (it.getName() != null) {
                    String string2;
                    String name = string2;
                    boolean bl3 = false;
                    string = StringsKt.startsWith(name, args2[0], true) ? string2 : null;
                } else {
                    string = null;
                }
                if (string == null) continue;
                String it$iv$iv = string;
                boolean bl4 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            return (List)destination$iv$iv;
        }
        return CollectionsKt.emptyList();
    }
}

