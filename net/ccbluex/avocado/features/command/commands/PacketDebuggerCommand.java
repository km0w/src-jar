/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.module.modules.misc.PacketDebugger;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0016\u00a2\u0006\u0002\u0010\u000bJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0016\u00a2\u0006\u0002\u0010\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lnet/ccbluex/avocado/features/command/commands/PacketDebuggerCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "packetList", "", "", "execute", "", "args", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPacketDebuggerCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PacketDebuggerCommand.kt\nnet/ccbluex/avocado/features/command/commands/PacketDebuggerCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1863#2,2:112\n774#2:114\n865#2,2:115\n774#2:117\n865#2,2:118\n774#2:120\n865#2,2:121\n*S KotlinDebug\n*F\n+ 1 PacketDebuggerCommand.kt\nnet/ccbluex/avocado/features/command/commands/PacketDebuggerCommand\n*L\n77#1:112,2\n90#1:114\n90#1:115,2\n95#1:117\n95#1:118,2\n100#1:120\n100#1:121,2\n*E\n"})
public final class PacketDebuggerCommand
extends Command {
    @NotNull
    public static final PacketDebuggerCommand INSTANCE;
    private static Set<String> packetList;

    private PacketDebuggerCommand() {
        String[] stringArray = new String[]{"debug"};
        super("packetdebugger", stringArray);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        if (!Intrinsics.areEqual(PacketDebugger.INSTANCE.getPacketType(), "Custom")) {
            this.chat("\u00a7cPlease select 'Custom' mode in PacketDebugger first.");
            return;
        }
        String string = args2[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String usedAlias = string;
        if (args2.length < 2) {
            this.chatSyntax(usedAlias + " <add/remove/list>");
            return;
        }
        String string2 = args2[1].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        switch (string2) {
            case "add": {
                if (args2.length < 3) {
                    this.chatSyntax(usedAlias + " add <packet>");
                    return;
                }
                String packetName = args2[2];
                if (PacketDebugger.INSTANCE.getSelectedPackets().contains(packetName)) {
                    this.chat("\u00a7cPacket \u00a7b" + packetName + " \u00a7cis already in the debug list.");
                    break;
                }
                PacketDebugger.INSTANCE.getSelectedPackets().add(packetName);
                this.chat("\u00a7b" + packetName + " \u00a7ahas been added to the list.");
                break;
            }
            case "remove": {
                if (args2.length < 3) {
                    this.chatSyntax(usedAlias + " remove <packet>");
                    return;
                }
                String packetName = args2[2];
                if (PacketDebugger.INSTANCE.getSelectedPackets().contains(packetName)) {
                    PacketDebugger.INSTANCE.getSelectedPackets().remove(packetName);
                    this.chat("\u00a7b" + packetName + " \u00a76has been removed from the list.");
                    break;
                }
                this.chat("\u00a7b" + packetName + " \u00a7cis not in the list.");
                break;
            }
            case "list": {
                Set<String> packets = PacketDebugger.INSTANCE.getSelectedPackets();
                this.chat("Packets List:");
                Iterable $this$forEach$iv = packets;
                boolean $i$f$forEach = false;
                for (Object element$iv : $this$forEach$iv) {
                    String it = (String)element$iv;
                    boolean bl = false;
                    INSTANCE.chat("\u00a7b" + it);
                }
                break;
            }
            default: {
                this.chatSyntax(usedAlias + " <add/remove/list>");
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
                    boolean $i$a$-filter-PacketDebuggerCommand$tabComplete$1 = false;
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
                    void $this$filterTo$iv$iv;
                    String v2 = args2[1].toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(v2, "toLowerCase(...)");
                    String input = v2;
                    Set<String> v3 = packetList;
                    if (v3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("packetList");
                        v3 = null;
                    }
                    Iterable $this$filter$iv = v3;
                    boolean $i$f$filter = false;
                    Iterable $i$f$filterTo = $this$filter$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        String it = (String)element$iv$iv;
                        boolean $i$a$-filter-PacketDebuggerCommand$tabComplete$2 = false;
                        String v4 = it.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(v4, "toLowerCase(...)");
                        if (!StringsKt.startsWith$default(v4, input, false, 2, null)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    yield (List)destination$iv$iv;
                }
                if (Intrinsics.areEqual(var2_3, "remove")) {
                    String v5 = args2[1].toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(v5, "toLowerCase(...)");
                    String input = v5;
                    Iterable $this$filter$iv = PacketDebugger.INSTANCE.getSelectedPackets();
                    boolean $i$f$filter = false;
                    Iterable $this$filterTo$iv$iv = $this$filter$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        String it = (String)element$iv$iv;
                        boolean $i$a$-filter-PacketDebuggerCommand$tabComplete$3 = false;
                        String v6 = it.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(v6, "toLowerCase(...)");
                        if (!StringsKt.startsWith$default(v6, input, false, 2, null)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    yield (List)destination$iv$iv;
                }
                yield CollectionsKt.emptyList();
            }
            default -> CollectionsKt.emptyList();
        };
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static {
        block8: {
            Object object;
            INSTANCE = new PacketDebuggerCommand();
            Object object2 = INSTANCE;
            try {
                PacketDebuggerCommand $this$_init__u24lambda_u241 = object2;
                boolean bl = false;
                InputStream inputStream2 = $this$_init__u24lambda_u241.getClass().getResourceAsStream("/assets/minecraft/avocado/packets.txt");
                Intrinsics.checkNotNull(inputStream2);
                Closeable closeable = inputStream2;
                Object object3 = Charsets.UTF_8;
                Object object4 = new InputStreamReader((InputStream)closeable, (Charset)object3);
                int n = 8192;
                closeable = object4 instanceof BufferedReader ? (BufferedReader)object4 : new BufferedReader((Reader)object4, n);
                object3 = null;
                try {
                    BufferedReader it = (BufferedReader)closeable;
                    boolean bl2 = false;
                    packetList = CollectionsKt.toSet((Iterable)TextStreamsKt.readLines(it));
                    object4 = Unit.INSTANCE;
                }
                catch (Throwable throwable) {
                    object3 = throwable;
                    throw throwable;
                }
                finally {
                    CloseableKt.closeFinally(closeable, (Throwable)object3);
                }
                object = Result.constructor-impl(Unit.INSTANCE);
            }
            catch (Throwable bl) {
                object = Result.constructor-impl(ResultKt.createFailure(bl));
            }
            object2 = object;
            Throwable throwable = Result.exceptionOrNull-impl(object2);
            if (throwable == null) break block8;
            Object it = object = throwable;
            boolean bl = false;
            ClientUtils.INSTANCE.getLOGGER().error("Failed to load packet list", (Throwable)it);
        }
    }
}

