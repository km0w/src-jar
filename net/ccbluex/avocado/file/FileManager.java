/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.file;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManagerKt;
import net.ccbluex.avocado.file.configs.AccountsConfig;
import net.ccbluex.avocado.file.configs.ClickGuiConfig;
import net.ccbluex.avocado.file.configs.FriendsConfig;
import net.ccbluex.avocado.file.configs.HudConfig;
import net.ccbluex.avocado.file.configs.ModulesConfig;
import net.ccbluex.avocado.file.configs.ShortcutsConfig;
import net.ccbluex.avocado.file.configs.ValuesConfig;
import net.ccbluex.avocado.file.configs.XRayConfig;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.io.ZipExtensionsKt;
import net.ccbluex.avocado.utils.render.shader.Background;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0010(\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010?\u001a\u0002H@\"\b\b\u0000\u0010@*\u00020\u0003*\u0002H@H\u0082\n\u00a2\u0006\u0002\u0010AJ\b\u0010B\u001a\u00020CH\u0002J\u0016\u0010D\u001a\u00020C2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020FJ\u0006\u0010H\u001a\u00020CJ\u001f\u0010I\u001a\u00020C2\u0012\u0010J\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030K\"\u00020\u0003\u00a2\u0006\u0002\u0010LJ\u000e\u0010M\u001a\u00020C2\u0006\u0010N\u001a\u00020\u0003J\u0006\u0010O\u001a\u00020CJ\u001f\u0010P\u001a\u00020C2\u0012\u0010J\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030K\"\u00020\u0003\u00a2\u0006\u0002\u0010LJ\u0018\u0010Q\u001a\u00020C2\u0006\u0010N\u001a\u00020\u00032\b\b\u0002\u0010R\u001a\u000205J\u0006\u0010S\u001a\u00020CJ\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030UH\u0096\u0003R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020%\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010(\u001a\u00020)\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020-\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u00100\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\tR\u0011\u00102\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\tR\u001e\u00106\u001a\u0002052\u0006\u00104\u001a\u000205@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001e\u00109\u001a\u0002052\u0006\u00104\u001a\u000205@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u00108R\u0011\u0010;\u001a\u00020<\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010>\u00a8\u0006V"}, d2={"Lnet/ccbluex/avocado/file/FileManager;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "", "Lnet/ccbluex/avocado/file/FileConfig;", "<init>", "()V", "dir", "Ljava/io/File;", "getDir", "()Ljava/io/File;", "fontsDir", "getFontsDir", "settingsDir", "getSettingsDir", "themesDir", "getThemesDir", "modulesConfig", "Lnet/ccbluex/avocado/file/configs/ModulesConfig;", "getModulesConfig", "()Lnet/ccbluex/avocado/file/configs/ModulesConfig;", "valuesConfig", "Lnet/ccbluex/avocado/file/configs/ValuesConfig;", "getValuesConfig", "()Lnet/ccbluex/avocado/file/configs/ValuesConfig;", "clickGuiConfig", "Lnet/ccbluex/avocado/file/configs/ClickGuiConfig;", "getClickGuiConfig", "()Lnet/ccbluex/avocado/file/configs/ClickGuiConfig;", "accountsConfig", "Lnet/ccbluex/avocado/file/configs/AccountsConfig;", "getAccountsConfig", "()Lnet/ccbluex/avocado/file/configs/AccountsConfig;", "friendsConfig", "Lnet/ccbluex/avocado/file/configs/FriendsConfig;", "getFriendsConfig", "()Lnet/ccbluex/avocado/file/configs/FriendsConfig;", "xrayConfig", "Lnet/ccbluex/avocado/file/configs/XRayConfig;", "getXrayConfig", "()Lnet/ccbluex/avocado/file/configs/XRayConfig;", "hudConfig", "Lnet/ccbluex/avocado/file/configs/HudConfig;", "getHudConfig", "()Lnet/ccbluex/avocado/file/configs/HudConfig;", "shortcutsConfig", "Lnet/ccbluex/avocado/file/configs/ShortcutsConfig;", "getShortcutsConfig", "()Lnet/ccbluex/avocado/file/configs/ShortcutsConfig;", "backgroundImageFile", "getBackgroundImageFile", "backgroundShaderFile", "getBackgroundShaderFile", "value", "", "firstStart", "getFirstStart", "()Z", "backedup", "getBackedup", "PRETTY_GSON", "Lcom/google/gson/Gson;", "getPRETTY_GSON", "()Lcom/google/gson/Gson;", "unaryPlus", "T", "(Lnet/ccbluex/avocado/file/FileConfig;)Lnet/ccbluex/avocado/file/FileConfig;", "setupFolder", "", "backupAllConfigs", "previousVersion", "", "currentVersion", "loadAllConfigs", "loadConfigs", "configs", "", "([Lnet/ccbluex/avocado/file/FileConfig;)V", "loadConfig", "config", "saveAllConfigs", "saveConfigs", "saveConfig", "ignoreStarting", "loadBackground", "iterator", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nFileManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileManager.kt\nnet/ccbluex/avocado/file/FileManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n63#1,3:210\n63#1,3:213\n63#1,3:216\n63#1,3:219\n63#1,3:222\n63#1,3:225\n63#1,3:228\n63#1,3:231\n1611#2,9:192\n1863#2:201\n1864#2:204\n1620#2:205\n1863#2,2:206\n1863#2,2:208\n1#3:202\n1#3:203\n*S KotlinDebug\n*F\n+ 1 FileManager.kt\nnet/ccbluex/avocado/file/FileManager\n*L\n30#1:210,3\n31#1:213,3\n32#1:216,3\n33#1:219,3\n34#1:222,3\n35#1:225,3\n36#1:228,3\n37#1:231,3\n86#1:192,9\n86#1:201\n86#1:204\n86#1:205\n98#1:206,2\n141#1:208,2\n86#1:203\n*E\n"})
public final class FileManager
implements MinecraftInstance,
Iterable<FileConfig>,
KMappedMarker {
    @NotNull
    public static final FileManager INSTANCE;
    private final /* synthetic */ ArrayList<FileConfig> $$delegate_0;
    @NotNull
    private static final File dir;
    @NotNull
    private static final File fontsDir;
    @NotNull
    private static final File settingsDir;
    @NotNull
    private static final File themesDir;
    @NotNull
    private static final ModulesConfig modulesConfig;
    @NotNull
    private static final ValuesConfig valuesConfig;
    @NotNull
    private static final ClickGuiConfig clickGuiConfig;
    @NotNull
    private static final AccountsConfig accountsConfig;
    @NotNull
    private static final FriendsConfig friendsConfig;
    @NotNull
    private static final XRayConfig xrayConfig;
    @NotNull
    private static final HudConfig hudConfig;
    @NotNull
    private static final ShortcutsConfig shortcutsConfig;
    @NotNull
    private static final File backgroundImageFile;
    @NotNull
    private static final File backgroundShaderFile;
    private static boolean firstStart;
    private static boolean backedup;
    @NotNull
    private static final Gson PRETTY_GSON;

    private FileManager() {
        this.$$delegate_0 = FileManagerKt.access$getFILE_CONFIGS$p();
    }

    @NotNull
    public final File getDir() {
        return dir;
    }

    @NotNull
    public final File getFontsDir() {
        return fontsDir;
    }

    @NotNull
    public final File getSettingsDir() {
        return settingsDir;
    }

    @NotNull
    public final File getThemesDir() {
        return themesDir;
    }

    @NotNull
    public final ModulesConfig getModulesConfig() {
        return modulesConfig;
    }

    @NotNull
    public final ValuesConfig getValuesConfig() {
        return valuesConfig;
    }

    @NotNull
    public final ClickGuiConfig getClickGuiConfig() {
        return clickGuiConfig;
    }

    @NotNull
    public final AccountsConfig getAccountsConfig() {
        return accountsConfig;
    }

    @NotNull
    public final FriendsConfig getFriendsConfig() {
        return friendsConfig;
    }

    @NotNull
    public final XRayConfig getXrayConfig() {
        return xrayConfig;
    }

    @NotNull
    public final HudConfig getHudConfig() {
        return hudConfig;
    }

    @NotNull
    public final ShortcutsConfig getShortcutsConfig() {
        return shortcutsConfig;
    }

    @NotNull
    public final File getBackgroundImageFile() {
        return backgroundImageFile;
    }

    @NotNull
    public final File getBackgroundShaderFile() {
        return backgroundShaderFile;
    }

    public final boolean getFirstStart() {
        return firstStart;
    }

    public final boolean getBackedup() {
        return backedup;
    }

    @NotNull
    public final Gson getPRETTY_GSON() {
        return PRETTY_GSON;
    }

    private final <T extends FileConfig> T unaryPlus(T $this$unaryPlus) {
        T t;
        Intrinsics.checkNotNullParameter($this$unaryPlus, "<this>");
        boolean $i$f$unaryPlus = false;
        T $this$unaryPlus_u24lambda_u240 = t = $this$unaryPlus;
        boolean bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240);
        return t;
    }

    private final void setupFolder() {
        if (!dir.exists()) {
            dir.mkdir();
            firstStart = true;
        }
        if (!fontsDir.exists()) {
            fontsDir.mkdir();
        }
        if (!settingsDir.exists()) {
            settingsDir.mkdir();
        }
        if (!themesDir.exists()) {
            themesDir.mkdir();
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void backupAllConfigs(@NotNull String previousVersion, @NotNull String currentVersion) {
        Intrinsics.checkNotNullParameter(previousVersion, "previousVersion");
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        try {
            void $this$mapNotNullTo$iv$iv;
            Iterable $this$mapNotNull$iv = FileManagerKt.access$getFILE_CONFIGS$p();
            boolean $i$f$mapNotNull = false;
            Iterable iterable = $this$mapNotNull$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$mapNotNullTo = false;
            void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
            boolean $i$f$forEach = false;
            Iterator iterator2 = $this$forEach$iv$iv$iv.iterator();
            while (iterator2.hasNext()) {
                File it$iv$iv;
                File file;
                Object element$iv$iv$iv;
                Object element$iv$iv = element$iv$iv$iv = iterator2.next();
                boolean bl = false;
                FileConfig it = (FileConfig)element$iv$iv;
                boolean bl2 = false;
                File p0 = file = it.getFile();
                boolean bl3 = false;
                boolean $i$f$backupAllConfigs$lambda$1$stub_for_inlining = false;
                if ((p0.isFile() ? file : null) == null) continue;
                it$iv$iv = it$iv$iv;
                boolean bl4 = false;
                destination$iv$iv.add(it$iv$iv);
            }
            ZipExtensionsKt.zipFilesTo((List)destination$iv$iv, new File(dir, "backup_" + previousVersion + "_" + currentVersion + ".zip"));
            backedup = true;
            ClientUtils.INSTANCE.getLOGGER().info("[FileManager] Successfully backed up all configs.");
        }
        catch (Exception e2) {
            ClientUtils.INSTANCE.getLOGGER().error("[FileManager] Failed backup configs!", (Throwable)e2);
        }
    }

    public final void loadAllConfigs() {
        Iterable $this$forEach$iv = FileManagerKt.access$getFILE_CONFIGS$p();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            FileConfig it = (FileConfig)element$iv;
            boolean bl = false;
            try {
                INSTANCE.loadConfig(it);
            }
            catch (Exception e2) {
                ClientUtils.INSTANCE.getLOGGER().error("[FileManager] Failed to load config file of " + it.getFile().getName() + ".", (Throwable)e2);
            }
        }
    }

    public final void loadConfigs(FileConfig ... configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        for (FileConfig fileConfig : configs) {
            this.loadConfig(fileConfig);
        }
    }

    public final void loadConfig(@NotNull FileConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.hasConfig()) {
            ClientUtils.INSTANCE.getLOGGER().info("[FileManager] Skipped loading config: " + config.getFile().getName() + ".");
            config.loadDefault();
            this.saveConfig(config, false);
            return;
        }
        try {
            config.loadConfig();
            ClientUtils.INSTANCE.getLOGGER().info("[FileManager] Loaded config: " + config.getFile().getName() + ".");
        }
        catch (Throwable t) {
            ClientUtils.INSTANCE.getLOGGER().error("[FileManager] Failed to load config file: " + config.getFile().getName() + ".", t);
        }
    }

    public final void saveAllConfigs() {
        Iterable $this$forEach$iv = FileManagerKt.access$getFILE_CONFIGS$p();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            FileConfig it = (FileConfig)element$iv;
            boolean bl = false;
            try {
                FileManager.saveConfig$default(INSTANCE, it, false, 2, null);
            }
            catch (Exception e2) {
                ClientUtils.INSTANCE.getLOGGER().error("[FileManager] Failed to save config file of " + it.getFile().getName() + ".", (Throwable)e2);
            }
        }
    }

    public final void saveConfigs(FileConfig ... configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        for (FileConfig fileConfig : configs) {
            FileManager.saveConfig$default(this, fileConfig, false, 2, null);
        }
    }

    public final void saveConfig(@NotNull FileConfig config, boolean ignoreStarting) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (ignoreStarting && Avocado.INSTANCE.isStarting()) {
            return;
        }
        try {
            if (!config.hasConfig()) {
                config.createConfig();
            }
            config.saveConfig();
            ClientUtils.INSTANCE.getLOGGER().info("[FileManager] Saved config: " + config.getFile().getName() + ".");
        }
        catch (Throwable t) {
            ClientUtils.INSTANCE.getLOGGER().error("[FileManager] Failed to save config file: " + config.getFile().getName() + ".", t);
        }
    }

    public static /* synthetic */ void saveConfig$default(FileManager fileManager, FileConfig fileConfig, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        fileManager.saveConfig(fileConfig, bl);
    }

    public final void loadBackground() {
        File backgroundFile;
        File file = backgroundImageFile.exists() ? backgroundImageFile : (backgroundFile = backgroundShaderFile.exists() ? backgroundShaderFile : null);
        if (backgroundFile != null) {
            Avocado.INSTANCE.setBackground(Background.Companion.fromFile(backgroundFile));
        }
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Override
    @NotNull
    public Iterator<FileConfig> iterator() {
        Iterator<FileConfig> iterator2 = this.$$delegate_0.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        return iterator2;
    }

    static {
        FileConfig fileConfig;
        INSTANCE = new FileManager();
        dir = new File(FileManager.INSTANCE.getMc().mcDataDir, "Avocado-1.8.9");
        fontsDir = new File(dir, "fonts");
        settingsDir = new File(dir, "settings");
        themesDir = new File(dir, "themes");
        FileManager fileManager = INSTANCE;
        FileConfig $this$unaryPlus$iv = new ModulesConfig(new File(dir, "modules.json"));
        boolean $i$f$unaryPlus = false;
        FileConfig $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        boolean bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        modulesConfig = (ModulesConfig)fileConfig;
        FileManager this_$iv = INSTANCE;
        $this$unaryPlus$iv = new ValuesConfig(new File(dir, "values.json"));
        $i$f$unaryPlus = false;
        $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        valuesConfig = (ValuesConfig)fileConfig;
        this_$iv = INSTANCE;
        $this$unaryPlus$iv = new ClickGuiConfig(new File(dir, "clickgui.json"));
        $i$f$unaryPlus = false;
        $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        clickGuiConfig = (ClickGuiConfig)fileConfig;
        this_$iv = INSTANCE;
        $this$unaryPlus$iv = new AccountsConfig(new File(dir, "accounts.json"));
        $i$f$unaryPlus = false;
        $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        accountsConfig = (AccountsConfig)fileConfig;
        this_$iv = INSTANCE;
        $this$unaryPlus$iv = new FriendsConfig(new File(dir, "friends.json"));
        $i$f$unaryPlus = false;
        $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        friendsConfig = (FriendsConfig)fileConfig;
        this_$iv = INSTANCE;
        $this$unaryPlus$iv = new XRayConfig(new File(dir, "xray-blocks.json"));
        $i$f$unaryPlus = false;
        $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        xrayConfig = (XRayConfig)fileConfig;
        this_$iv = INSTANCE;
        $this$unaryPlus$iv = new HudConfig(new File(dir, "hud.json"));
        $i$f$unaryPlus = false;
        $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        hudConfig = (HudConfig)fileConfig;
        this_$iv = INSTANCE;
        $this$unaryPlus$iv = new ShortcutsConfig(new File(dir, "shortcuts.json"));
        $i$f$unaryPlus = false;
        $this$unaryPlus_u24lambda_u240$iv = fileConfig = $this$unaryPlus$iv;
        bl = false;
        FileManagerKt.access$getFILE_CONFIGS$p().add($this$unaryPlus_u24lambda_u240$iv);
        shortcutsConfig = (ShortcutsConfig)fileConfig;
        backgroundImageFile = new File(dir, "userbackground.png");
        backgroundShaderFile = new File(dir, "userbackground.frag");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Intrinsics.checkNotNullExpressionValue(gson, "create(...)");
        PRETTY_GSON = gson;
        INSTANCE.setupFolder();
    }
}

