/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.file.configs;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/file/configs/FriendsConfig;", "Lnet/ccbluex/avocado/file/FileConfig;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "friends", "", "Lnet/ccbluex/avocado/file/configs/FriendsConfig$Friend;", "getFriends", "()Ljava/util/List;", "loadConfig", "", "saveConfig", "addFriend", "", "playerName", "", "alias", "removeFriend", "isFriend", "clearFriends", "Friend", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFriendsConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FriendsConfig.kt\nnet/ccbluex/avocado/file/configs/FriendsConfig\n+ 2 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n80#2:77\n1755#3,3:78\n*S KotlinDebug\n*F\n+ 1 FriendsConfig.kt\nnet/ccbluex/avocado/file/configs/FriendsConfig\n*L\n26#1:77\n64#1:78,3\n*E\n"})
public final class FriendsConfig
extends FileConfig {
    @NotNull
    private final List<Friend> friends;

    public FriendsConfig(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(file);
        this.friends = new ArrayList();
    }

    @NotNull
    public final List<Friend> getFriends() {
        return this.friends;
    }

    @Override
    public void loadConfig() throws IOException {
        this.clearFriends();
        JsonElement $this$decode_u24default$iv = FileExtensionsKt.readJson(this.getFile());
        Gson gson$iv = FileManager.INSTANCE.getPRETTY_GSON();
        boolean $i$f$decode = false;
        ArraysKt.toCollection((Object[])gson$iv.fromJson($this$decode_u24default$iv, new TypeToken<Friend[]>(){}.getType()), (Collection)this.friends);
    }

    @Override
    public void saveConfig() throws IOException {
        FileExtensionsKt.writeJson$default(this.getFile(), this.friends, null, 2, null);
    }

    public final boolean addFriend(@NotNull String playerName, @NotNull String alias) {
        Intrinsics.checkNotNullParameter(playerName, "playerName");
        Intrinsics.checkNotNullParameter(alias, "alias");
        if (this.isFriend(playerName)) {
            return false;
        }
        ((Collection)this.friends).add(new Friend(playerName, alias));
        return true;
    }

    public static /* synthetic */ boolean addFriend$default(FriendsConfig friendsConfig, String string, String string2, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = string;
        }
        return friendsConfig.addFriend(string, string2);
    }

    public final boolean removeFriend(@NotNull String playerName) {
        Intrinsics.checkNotNullParameter(playerName, "playerName");
        return this.friends.removeIf(arg_0 -> FriendsConfig.removeFriend$lambda$1(arg_0 -> FriendsConfig.removeFriend$lambda$0(playerName, arg_0), arg_0));
    }

    public final boolean isFriend(@NotNull String playerName) {
        boolean bl;
        block3: {
            Intrinsics.checkNotNullParameter(playerName, "playerName");
            Iterable $this$any$iv = this.friends;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Friend it = (Friend)element$iv;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual(it.getPlayerName(), playerName)) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    public final void clearFriends() {
        this.friends.clear();
    }

    private static final boolean removeFriend$lambda$0(String $playerName, Friend it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getPlayerName(), $playerName);
    }

    private static final boolean removeFriend$lambda$1(Function1 $tmp0, Object p0) {
        return (Boolean)$tmp0.invoke(p0);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00a8\u0006\u0013"}, d2={"Lnet/ccbluex/avocado/file/configs/FriendsConfig$Friend;", "", "playerName", "", "alias", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getPlayerName", "()Ljava/lang/String;", "getAlias", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Avocado"})
    public static final class Friend {
        @NotNull
        private final String playerName;
        @NotNull
        private final String alias;

        public Friend(@NotNull String playerName, @NotNull String alias) {
            Intrinsics.checkNotNullParameter(playerName, "playerName");
            Intrinsics.checkNotNullParameter(alias, "alias");
            this.playerName = playerName;
            this.alias = alias;
        }

        @NotNull
        public final String getPlayerName() {
            return this.playerName;
        }

        @NotNull
        public final String getAlias() {
            return this.alias;
        }

        @NotNull
        public final String component1() {
            return this.playerName;
        }

        @NotNull
        public final String component2() {
            return this.alias;
        }

        @NotNull
        public final Friend copy(@NotNull String playerName, @NotNull String alias) {
            Intrinsics.checkNotNullParameter(playerName, "playerName");
            Intrinsics.checkNotNullParameter(alias, "alias");
            return new Friend(playerName, alias);
        }

        public static /* synthetic */ Friend copy$default(Friend friend, String string, String string2, int n, Object object) {
            if ((n & 1) != 0) {
                string = friend.playerName;
            }
            if ((n & 2) != 0) {
                string2 = friend.alias;
            }
            return friend.copy(string, string2);
        }

        @NotNull
        public String toString() {
            return "Friend(playerName=" + this.playerName + ", alias=" + this.alias + ")";
        }

        public int hashCode() {
            int result2 = this.playerName.hashCode();
            result2 = result2 * 31 + this.alias.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Friend)) {
                return false;
            }
            Friend friend = (Friend)other;
            if (!Intrinsics.areEqual(this.playerName, friend.playerName)) {
                return false;
            }
            return Intrinsics.areEqual(this.alias, friend.alias);
        }
    }
}

