/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.Sys;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\fJ3\u0010\r\u001a(\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e \u000f*\u0014\u0012\u000e\b\u0001\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u00070\u0007H\u0002\u00a2\u0006\u0002\u0010\u0010\u00a8\u0006\u0011"}, d2={"Lnet/ccbluex/avocado/features/command/commands/LocalThemesCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "getLocalThemes", "Ljava/io/File;", "kotlin.jvm.PlatformType", "()[Ljava/io/File;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nLocalThemesCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalThemesCommand.kt\nnet/ccbluex/avocado/features/command/commands/LocalThemesCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,149:1\n774#2:150\n865#2,2:151\n774#2:157\n865#2,2:158\n11165#3:153\n11500#3,3:154\n*S KotlinDebug\n*F\n+ 1 LocalThemesCommand.kt\nnet/ccbluex/avocado/features/command/commands/LocalThemesCommand\n*L\n128#1:150\n128#1:151,2\n137#1:157\n137#1:158,2\n136#1:153\n136#1:154,3\n*E\n"})
public final class LocalThemesCommand
extends Command {
    @NotNull
    public static final LocalThemesCommand INSTANCE = new LocalThemesCommand();

    private LocalThemesCommand() {
        String[] stringArray = new String[]{"localtheme"};
        super("localthemes", stringArray);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        String string = args2[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String usedAlias = string;
        if (args2.length <= 1) {
            this.chatSyntax(usedAlias + " <load/save/list/delete/folder>");
            return;
        }
        String string2 = args2[1].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        switch (string2) {
            case "load": {
                if (args2.length <= 2) {
                    this.chatSyntax(usedAlias + " load <name>");
                    return;
                }
                File themeFile = new File(FileManager.INSTANCE.getThemesDir(), args2[2] + ".json");
                File hudFile = new File(FileManager.INSTANCE.getDir(), "hud.json");
                if (!themeFile.exists()) {
                    this.chat("\u00a7cTheme file does not exist!");
                    return;
                }
                try {
                    this.chat("\u00a79Loading theme...");
                    FilesKt.copyTo$default(themeFile, hudFile, true, 0, 4, null);
                    FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getHudConfig());
                    this.chat("\u00a76Theme applied successfully.");
                    HUD.INSTANCE.addNotification(new Notification("Local Themes Command", "Updated Theme", 0L, null, 12, null));
                    this.playEdit();
                }
                catch (IOException e2) {
                    e2.printStackTrace();
                }
                break;
            }
            case "save": {
                if (args2.length <= 2) {
                    this.chatSyntax(usedAlias + " save <name>...");
                    return;
                }
                File themeFile = new File(FileManager.INSTANCE.getThemesDir(), args2[2] + ".json");
                try {
                    if (themeFile.exists()) {
                        themeFile.delete();
                    }
                    this.chat("\u00a79Creating theme...");
                    themeFile.createNewFile();
                    this.chat("\u00a79Saving theme...");
                    FilesKt.copyTo$default(new File(FileManager.INSTANCE.getDir(), "hud.json"), themeFile, true, 0, 4, null);
                    FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getHudConfig());
                    this.chat("\u00a76Theme saved successfully.");
                }
                catch (Throwable throwable) {
                    this.chat("\u00a7cFailed to create local theme: \u00a73" + throwable.getMessage());
                    ClientUtils.INSTANCE.getLOGGER().error("Failed to create local theme.", throwable);
                }
                break;
            }
            case "delete": {
                if (args2.length <= 2) {
                    this.chatSyntax(usedAlias + " delete <name>");
                    return;
                }
                File themeFile = new File(FileManager.INSTANCE.getThemesDir(), args2[2] + ".json");
                if (!themeFile.exists()) {
                    this.chat("\u00a7cTheme file does not exist!");
                    return;
                }
                themeFile.delete();
                this.chat("\u00a76Theme file deleted successfully.");
                break;
            }
            case "list": {
                this.chat("\u00a7cThemes:");
                File[] fileArray = this.getLocalThemes();
                if (fileArray == null) {
                    return;
                }
                for (File file : fileArray) {
                    String string3 = file.getName();
                    Intrinsics.checkNotNullExpressionValue(string3, "getName(...)");
                    String fileName = StringsKt.removeSuffix(string3, (CharSequence)".json");
                    this.chat("> " + fileName);
                }
                break;
            }
            case "folder": {
                try {
                    Sys.openURL(FileManager.INSTANCE.getThemesDir().getAbsolutePath());
                    break;
                }
                catch (Exception e3) {
                    this.chat("\u00a7cFailed to open folder.");
                }
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.length == 0) {
            return CollectionsKt.emptyList();
        }
        block0 : switch (args.length) {
            case 1: {
                var2_2 = new String[]{"delete", "list", "load", "save", "folder"};
                $this$filter$iv = CollectionsKt.listOf(var2_2);
                $i$f$filter = false;
                var4_6 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (String)element$iv$iv;
                    $i$a$-filter-LocalThemesCommand$tabComplete$1 = false;
                    if (!StringsKt.startsWith(it, args[0], true)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                v0 /* !! */  = (List)destination$iv$iv;
                break;
            }
            case 2: {
                v1 = args[0].toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(v1, "toLowerCase(...)");
                var2_3 = v1;
                switch (var2_3.hashCode()) {
                    case 3327206: {
                        if (!var2_3.equals("load")) {
                            break;
                        }
                        ** GOTO lbl37
                    }
                    case 3522941: {
                        if (!var2_3.equals("save")) {
                            break;
                        }
                        ** GOTO lbl37
                    }
                    case -1335458389: {
                        if (!var2_3.equals("delete")) break;
lbl37:
                        // 3 sources

                        v2 = this.getLocalThemes();
                        if (v2 == null) {
                            return CollectionsKt.emptyList();
                        }
                        $this$filterTo$iv$iv = themes = v2;
                        $i$f$map = false;
                        $i$f$filterTo = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(((void)$this$map$iv).length);
                        $i$f$mapTo = false;
                        $i$a$-filter-LocalThemesCommand$tabComplete$1 = ((void)$this$mapTo$iv$iv).length;
                        for (var9_17 = 0; var9_17 < $i$a$-filter-LocalThemesCommand$tabComplete$1; ++var9_17) {
                            var12_23 = item$iv$iv = $this$mapTo$iv$iv[var9_17];
                            var14_26 = destination$iv$iv;
                            $i$a$-map-LocalThemesCommand$tabComplete$2 = false;
                            v3 = it.getName();
                            Intrinsics.checkNotNullExpressionValue(v3, "getName(...)");
                            var14_26.add(StringsKt.replace$default(v3, ".json", "", false, 4, null));
                        }
                        $this$map$iv = (List)destination$iv$iv;
                        $i$f$filter = false;
                        $this$mapTo$iv$iv = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            it = (String)element$iv$iv;
                            $i$a$-filter-LocalThemesCommand$tabComplete$3 = false;
                            if (!StringsKt.startsWith(it, args[1], true)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        v0 /* !! */  = (List)destination$iv$iv;
                        break block0;
                    }
                }
                v0 /* !! */  = CollectionsKt.emptyList();
                break;
            }
            default: {
                v0 /* !! */  = CollectionsKt.emptyList();
            }
        }
        return v0 /* !! */ ;
    }

    private final File[] getLocalThemes() {
        return FileManager.INSTANCE.getThemesDir().listFiles(LocalThemesCommand::getLocalThemes$lambda$3);
    }

    private static final boolean getLocalThemes$lambda$3(File it) {
        Intrinsics.checkNotNull(it);
        return Intrinsics.areEqual(FilesKt.getExtension(it), "json");
    }
}

