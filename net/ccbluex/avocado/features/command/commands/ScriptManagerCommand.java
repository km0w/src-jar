/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.swing.filechooser.FileFilter;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.command.CommandManager;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.script.Script;
import net.ccbluex.avocado.script.ScriptManager;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.FileFilters;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.io.ZipExtensionsKt;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.Sys;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\tJ!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\f\u00a8\u0006\r"}, d2={"Lnet/ccbluex/avocado/features/command/commands/ScriptManagerCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nScriptManagerCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScriptManagerCommand.kt\nnet/ccbluex/avocado/features/command/commands/ScriptManagerCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n4154#2:169\n4254#2,2:170\n1863#3,2:172\n1872#3,3:174\n774#3:177\n865#3,2:178\n*S KotlinDebug\n*F\n+ 1 ScriptManagerCommand.kt\nnet/ccbluex/avocado/features/command/commands/ScriptManagerCommand\n*L\n59#1:169\n59#1:170,2\n61#1:172,2\n143#1:174,3\n162#1:177\n162#1:178,2\n*E\n"})
public final class ScriptManagerCommand
extends Command {
    @NotNull
    public static final ScriptManagerCommand INSTANCE = new ScriptManagerCommand();

    private ScriptManagerCommand() {
        String[] stringArray = new String[]{"scripts"};
        super("scriptmanager", stringArray);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        String string = args2[0].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String usedAlias = string;
        if (args2.length < 2) {
            this.chatSyntax(usedAlias + " <import/delete/reload/folder>");
            return;
        }
        String string2 = args2[1].toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        switch (string2) {
            case "import": {
                try {
                    FileFilter[] fileFilterArray = new FileFilter[]{FileFilters.JAVASCRIPT, FileFilters.ARCHIVE};
                    File file = MiscUtils.openFileChooser$default(fileFilterArray, false, 2, null);
                    if (file == null) {
                        return;
                    }
                    File file2 = file;
                    String string3 = FilesKt.getExtension(file2).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
                    String string4 = string3;
                    if (Intrinsics.areEqual(string4, "js")) {
                        Avocado.INSTANCE.getScriptManager().importScript(file2);
                        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getClickGuiConfig());
                        this.chat("Successfully imported script.");
                        break;
                    }
                    if (Intrinsics.areEqual(string4, "zip")) {
                        void $this$forEach$iv;
                        void $this$filterNotTo$iv$iv;
                        Set<File> existingFiles = ArraysKt.toSet(ScriptManager.INSTANCE.getAvailableScriptFiles());
                        ZipExtensionsKt.extractZipTo(file2, ScriptManager.INSTANCE.getScriptsFolder());
                        Object $this$filterNot$iv = ScriptManager.INSTANCE.getAvailableScriptFiles();
                        boolean $i$f$filterNot = false;
                        File[] fileArray = $this$filterNot$iv;
                        Collection destination$iv$iv = new ArrayList();
                        boolean $i$f$filterNotTo = false;
                        int n = ((void)$this$filterNotTo$iv$iv).length;
                        for (int j = 0; j < n; ++j) {
                            void element$iv$iv;
                            void it = element$iv$iv = $this$filterNotTo$iv$iv[j];
                            boolean bl = false;
                            if (existingFiles.contains(it)) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filterNot$iv = (List)destination$iv$iv;
                        ScriptManager scriptManager = Avocado.INSTANCE.getScriptManager();
                        boolean $i$f$forEach = false;
                        for (Object element$iv : $this$forEach$iv) {
                            File p0 = (File)element$iv;
                            boolean $i$f$execute$stub_for_inlining = false;
                            boolean bl = false;
                            scriptManager.loadScript(p0);
                        }
                        FileConfig[] fileConfigArray = new FileConfig[]{FileManager.INSTANCE.getClickGuiConfig(), FileManager.INSTANCE.getHudConfig()};
                        FileManager.INSTANCE.loadConfigs(fileConfigArray);
                        this.chat("Successfully imported script.");
                        break;
                    }
                    this.chat("The file extension has to be .js or .zip");
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while importing a script.", t);
                    this.chat(t.getClass().getName() + ": " + t.getMessage());
                }
                break;
            }
            case "delete": {
                try {
                    if (args2.length <= 2) {
                        this.chatSyntax(usedAlias + " delete <index>");
                        return;
                    }
                    int scriptIndex = Integer.parseInt(args2[2]);
                    if (scriptIndex >= ScriptManager.INSTANCE.size()) {
                        this.chat("Index " + scriptIndex + " is too high.");
                        return;
                    }
                    Script script = ScriptManager.INSTANCE.get(scriptIndex);
                    Avocado.INSTANCE.getScriptManager().deleteScript(script);
                    FileConfig[] fileConfigArray = new FileConfig[]{FileManager.INSTANCE.getClickGuiConfig(), FileManager.INSTANCE.getHudConfig()};
                    FileManager.INSTANCE.loadConfigs(fileConfigArray);
                    this.chat("Successfully deleted script.");
                }
                catch (NumberFormatException numberFormat) {
                    this.chatSyntaxError();
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while deleting a script.", t);
                    this.chat(t.getClass().getName() + ": " + t.getMessage());
                }
                break;
            }
            case "reload": {
                try {
                    CommandManager.INSTANCE.registerCommands();
                    Avocado.INSTANCE.setStarting(true);
                    ScriptManager.INSTANCE.reloadScripts();
                    for (Module module : Avocado.INSTANCE.getModuleManager()) {
                        Avocado.INSTANCE.getModuleManager().generateCommand$Avocado(module);
                    }
                    FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getModulesConfig());
                    Avocado.INSTANCE.setStarting(false);
                    FileConfig[] t = new FileConfig[]{FileManager.INSTANCE.getValuesConfig(), FileManager.INSTANCE.getClickGuiConfig(), FileManager.INSTANCE.getHudConfig()};
                    FileManager.INSTANCE.loadConfigs(t);
                    this.chat("Successfully reloaded all scripts.");
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while reloading all scripts.", t);
                    this.chat(t.getClass().getName() + ": " + t.getMessage());
                }
                break;
            }
            case "folder": {
                try {
                    Sys.openURL(ScriptManager.INSTANCE.getScriptsFolder().getAbsolutePath());
                    this.chat("Successfully opened scripts folder.");
                    break;
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to open your scripts folder.", t);
                    this.chat(t.getClass().getName() + ": " + t.getMessage());
                }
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
        if (args2.length == 1) {
            void $this$filterTo$iv$iv;
            String[] stringArray = new String[]{"delete", "import", "folder", "reload"};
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

