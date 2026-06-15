/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.file.configs.FriendsConfig;
import net.ccbluex.avocado.utils.kotlin.StringUtils;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/FriendCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFriendCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendCommand.kt\nnet/ccbluex/avocado/features/command/commands/FriendCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,113:1\n774#2:114\n865#2,2:115\n1611#2,9:117\n1863#2:126\n1864#2:129\n1620#2:130\n1611#2,9:131\n1863#2:140\n1864#2:142\n1620#2:143\n1#3:127\n1#3:128\n1#3:141\n*S KotlinDebug\n*F\n+ 1 FriendCommand.kt\nnet/ccbluex/avocado/features/command/commands/FriendCommand\n*L\n94#1:114\n94#1:115,2\n99#1:117,9\n99#1:126\n99#1:129\n99#1:130\n104#1:131,9\n104#1:140\n104#1:142\n104#1:143\n99#1:128\n104#1:141\n*E\n"})
public final class FriendCommand
extends Command {
    @NotNull
    public static final FriendCommand INSTANCE = new FriendCommand();

    private FriendCommand() {
        String[] stringArray = new String[]{"friends"};
        super("friend", stringArray);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        String string = args2[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String usedAlias = string;
        if (args2.length <= 1) {
            this.chatSyntax(usedAlias + " <add/remove/list/clear>");
            return;
        }
        FriendsConfig friendsConfig = FileManager.INSTANCE.getFriendsConfig();
        String string2 = args2[1].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        switch (string2) {
            case "add": {
                if (args2.length <= 2) {
                    this.chatSyntax(usedAlias + " add <name> [alias]");
                    return;
                }
                String name = args2[2];
                if (((CharSequence)name).length() == 0) {
                    this.chat("The name is empty.");
                    return;
                }
                if (args2.length > 3 ? friendsConfig.addFriend(name, StringUtils.INSTANCE.toCompleteString(args2, 3)) : FriendsConfig.addFriend$default(friendsConfig, name, null, 2, null)) {
                    FileManager.saveConfig$default(FileManager.INSTANCE, friendsConfig, false, 2, null);
                    this.chat("\u00a7a\u00a7l" + name + "\u00a73 was added to your friend list.");
                    this.playEdit();
                    break;
                }
                this.chat("The name is already in the list.");
                break;
            }
            case "remove": {
                if (args2.length <= 2) {
                    this.chatSyntax(usedAlias + " remove <name>");
                    return;
                }
                String name = args2[2];
                if (friendsConfig.removeFriend(name)) {
                    FileManager.saveConfig$default(FileManager.INSTANCE, friendsConfig, false, 2, null);
                    this.chat("\u00a7a\u00a7l" + name + "\u00a73 was removed from your friend list.");
                    this.playEdit();
                    break;
                }
                this.chat("This name is not in the list.");
                break;
            }
            case "clear": {
                int friends = friendsConfig.getFriends().size();
                friendsConfig.clearFriends();
                FileManager.saveConfig$default(FileManager.INSTANCE, friendsConfig, false, 2, null);
                this.chat("Removed " + friends + " friend(s).");
                break;
            }
            case "list": {
                this.chat("Your Friends:");
                for (FriendsConfig.Friend friend : friendsConfig.getFriends()) {
                    this.chat("\u00a77> \u00a7a\u00a7l" + friend.getPlayerName() + " \u00a7c(\u00a77\u00a7l" + friend.getAlias() + "\u00a7c)");
                }
                this.chat("You have \u00a7c" + friendsConfig.getFriends().size() + "\u00a73 friends.");
            }
        }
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
        switch (args2.length) {
            case 1: {
                void $this$filterTo$iv$iv;
                String[] stringArray = new String[]{"add", "remove", "list", "clear"};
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
                break;
            }
            case 2: {
                String string = args2[0].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                String string2 = string;
                if (Intrinsics.areEqual(string2, "add")) {
                    void $this$mapNotNullTo$iv$iv;
                    List list2 = this.getMc().theWorld.playerEntities;
                    Intrinsics.checkNotNullExpressionValue(list2, "playerEntities");
                    Iterable $this$mapNotNull$iv = list2;
                    boolean $i$f$mapNotNull = false;
                    Iterable destination$iv$iv = $this$mapNotNull$iv;
                    Collection destination$iv$iv2 = new ArrayList();
                    boolean $i$f$mapNotNullTo = false;
                    void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                    boolean $i$f$forEach = false;
                    Iterator iterator2 = $this$forEach$iv$iv$iv.iterator();
                    while (iterator2.hasNext()) {
                        String string3;
                        Object element$iv$iv$iv;
                        Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                        boolean bl = false;
                        EntityPlayer it = (EntityPlayer)element$iv$iv;
                        boolean bl2 = false;
                        if (it.getName() != null) {
                            String string4;
                            String name = string4;
                            boolean bl3 = false;
                            string3 = StringsKt.startsWith(name, args2[1], true) ? string4 : null;
                        } else {
                            string3 = null;
                        }
                        if (string3 == null) continue;
                        String it$iv$iv = string3;
                        boolean bl4 = false;
                        destination$iv$iv2.add(it$iv$iv);
                    }
                    return (List)destination$iv$iv2;
                }
                if (Intrinsics.areEqual(string2, "remove")) {
                    Iterable $this$mapNotNull$iv = FileManager.INSTANCE.getFriendsConfig().getFriends();
                    boolean $i$f$mapNotNull = false;
                    Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$mapNotNullTo = false;
                    Iterable $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                    boolean $i$f$forEach = false;
                    Iterator iterator3 = $this$forEach$iv$iv$iv.iterator();
                    while (iterator3.hasNext()) {
                        String it$iv$iv;
                        String string5;
                        Object element$iv$iv$iv;
                        Object element$iv$iv = element$iv$iv$iv = iterator3.next();
                        boolean bl = false;
                        FriendsConfig.Friend it = (FriendsConfig.Friend)element$iv$iv;
                        boolean bl5 = false;
                        String name = string5 = it.getPlayerName();
                        boolean bl6 = false;
                        if ((StringsKt.startsWith(name, args2[1], true) ? string5 : null) == null) continue;
                        it$iv$iv = it$iv$iv;
                        boolean bl7 = false;
                        destination$iv$iv.add(it$iv$iv);
                    }
                    return (List)destination$iv$iv;
                }
                return CollectionsKt.emptyList();
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }
}

