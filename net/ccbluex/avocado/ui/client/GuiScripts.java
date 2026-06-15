/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client;

import java.awt.Color;
import java.awt.Desktop;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.swing.filechooser.FileFilter;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.script.Script;
import net.ccbluex.avocado.script.ScriptManager;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.FileFilters;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.io.ZipExtensionsKt;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\fH\u0014J\b\u0010\u0017\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00060\u0007R\u00020\u0000X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiScripts;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "list", "Lnet/ccbluex/avocado/ui/client/GuiScripts$GuiList;", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "actionPerformed", "button", "Lnet/minecraft/client/gui/GuiButton;", "keyTyped", "typedChar", "", "keyCode", "handleMouseInput", "GuiList", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiScripts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiScripts.kt\nnet/ccbluex/avocado/ui/client/GuiScripts\n+ 2 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n47#2,7:190\n4154#3:197\n4254#3,2:198\n1863#4,2:200\n*S KotlinDebug\n*F\n+ 1 GuiScripts.kt\nnet/ccbluex/avocado/ui/client/GuiScripts\n*L\n50#1:190,7\n79#1:197\n79#1:198,2\n81#1:200,2\n*E\n"})
public final class GuiScripts
extends AbstractScreen {
    @NotNull
    private final GuiScreen prevGui;
    private GuiList list;

    public GuiScripts(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
    }

    @Override
    public void initGui() {
        this.list = new GuiList(this);
        GuiList guiList = this.list;
        if (guiList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
            guiList = null;
        }
        guiList.registerScrollButtons(7, 8);
        GuiList guiList2 = this.list;
        if (guiList2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
            guiList2 = null;
        }
        guiList2.elementClicked(-1, false, 0, 0);
        int j = 22;
        this.unaryPlus(new GuiButton(0, this.width - 80, this.height - 65, 70, 20, "Back"));
        this.unaryPlus(new GuiButton(1, this.width - 80, j + 24, 70, 20, "Import"));
        this.unaryPlus(new GuiButton(2, this.width - 80, j + 48, 70, 20, "Delete"));
        this.unaryPlus(new GuiButton(3, this.width - 80, j + 72, 70, 20, "Reload"));
        this.unaryPlus(new GuiButton(4, this.width - 80, j + 96, 70, 20, "Folder"));
        this.unaryPlus(new GuiButton(5, this.width - 80, j + 120, 70, 20, "Docs"));
        this.unaryPlus(new GuiButton(6, this.width - 80, j + 144, 70, 20, "Find Scripts"));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            boolean bl = false;
            this.drawBackground(0);
            GuiList guiList = this.list;
            if (guiList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("list");
                guiList = null;
            }
            guiList.drawScreen(mouseX, mouseY, partialTicks);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a79\u00a7lScripts", (float)this.width / 2.0f, 28.0f, 0xFFFFFF);
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        switch (button.id) {
            case 0: {
                this.mc.displayGuiScreen(this.prevGui);
                break;
            }
            case 1: {
                try {
                    FileFilter[] fileFilterArray = new FileFilter[]{FileFilters.JAVASCRIPT, FileFilters.ARCHIVE};
                    File file = MiscUtils.openFileChooser$default(fileFilterArray, false, 2, null);
                    if (file == null) {
                        return;
                    }
                    File file2 = file;
                    String string = FilesKt.getExtension(file2).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
                    String string2 = string;
                    if (Intrinsics.areEqual(string2, "js")) {
                        Avocado.INSTANCE.getScriptManager().importScript(file2);
                        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getClickGuiConfig());
                        break;
                    }
                    if (Intrinsics.areEqual(string2, "zip")) {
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
                            boolean $i$f$actionPerformed$stub_for_inlining = false;
                            boolean bl = false;
                            scriptManager.loadScript(p0);
                        }
                        FileConfig[] fileConfigArray = new FileConfig[]{FileManager.INSTANCE.getClickGuiConfig(), FileManager.INSTANCE.getHudConfig()};
                        FileManager.INSTANCE.loadConfigs(fileConfigArray);
                        break;
                    }
                    MiscUtils.showMessageDialog$default("Wrong file extension", "The file extension has to be .js or .zip", 0, 4, null);
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while importing a script.", t);
                    String string = t.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                    String string3 = t.getMessage();
                    Intrinsics.checkNotNull(string3);
                    MiscUtils.showMessageDialog$default(string, string3, 0, 4, null);
                }
                break;
            }
            case 2: {
                try {
                    GuiList guiList = this.list;
                    if (guiList == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("list");
                        guiList = null;
                    }
                    if (guiList.getSelectedSlot() == -1) break;
                    GuiList guiList2 = this.list;
                    if (guiList2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("list");
                        guiList2 = null;
                    }
                    Script script = ScriptManager.INSTANCE.get(guiList2.getSelectedSlot());
                    Avocado.INSTANCE.getScriptManager().deleteScript(script);
                    FileConfig[] fileConfigArray = new FileConfig[]{FileManager.INSTANCE.getClickGuiConfig(), FileManager.INSTANCE.getHudConfig()};
                    FileManager.INSTANCE.loadConfigs(fileConfigArray);
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while deleting a script.", t);
                    String string = t.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                    String string4 = t.getMessage();
                    Intrinsics.checkNotNull(string4);
                    MiscUtils.showMessageDialog$default(string, string4, 0, 4, null);
                }
                break;
            }
            case 3: {
                try {
                    ScriptManager.INSTANCE.reloadScripts();
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while reloading all scripts.", t);
                    String string = t.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                    String string5 = t.getMessage();
                    Intrinsics.checkNotNull(string5);
                    MiscUtils.showMessageDialog$default(string, string5, 0, 4, null);
                }
                break;
            }
            case 4: {
                try {
                    Desktop.getDesktop().open(ScriptManager.INSTANCE.getScriptsFolder());
                }
                catch (Throwable t) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to open your scripts folder.", t);
                    String string = t.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                    String string6 = t.getMessage();
                    Intrinsics.checkNotNull(string6);
                    MiscUtils.showMessageDialog$default(string, string6, 0, 4, null);
                }
                break;
            }
            case 5: {
                try {
                    MiscUtils.showURL("https://github.com/CCBlueX/Documentation/blob/master/md/scriptapi_v2/getting_started.md");
                }
                catch (Exception e2) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to open the web scripts docs.", (Throwable)e2);
                    MiscUtils.showMessageDialog$default("Scripts Error | Manual Link", "github.com/CCBlueX/Documentation/blob/master/md/scriptapi_v2/getting_started.md", 0, 4, null);
                }
                break;
            }
            case 6: {
                try {
                    MiscUtils.showURL("https://forums.ccbluex.net/category/9/scripts");
                    break;
                }
                catch (Exception e3) {
                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to open web scripts forums", (Throwable)e3);
                    MiscUtils.showMessageDialog$default("Scripts Error | Manual Link", "forums.ccbluex.net/category/9/scripts", 0, 4, null);
                }
            }
        }
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        if (1 == keyCode) {
            this.mc.displayGuiScreen(this.prevGui);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        GuiList guiList = this.list;
        if (guiList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("list");
            guiList = null;
        }
        guiList.handleMouseInput();
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0014J\u0006\u0010\u000b\u001a\u00020\u0007J\b\u0010\f\u001a\u00020\u0007H\u0014J(\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J8\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0014J\b\u0010\u0017\u001a\u00020\u000eH\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lnet/ccbluex/avocado/ui/client/GuiScripts$GuiList;", "Lnet/minecraft/client/gui/GuiSlot;", "gui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/ccbluex/avocado/ui/client/GuiScripts;Lnet/minecraft/client/gui/GuiScreen;)V", "selectedSlot", "", "isSelected", "", "id", "getSelectedSlot", "getSize", "elementClicked", "", "doubleClick", "var3", "var4", "drawSlot", "x", "y", "var5", "var6", "drawBackground", "Avocado"})
    private final class GuiList
    extends GuiSlot {
        private int selectedSlot;

        public GuiList(GuiScreen gui) {
            Intrinsics.checkNotNullParameter(gui, "gui");
            super(GuiScripts.this.mc, gui.width, gui.height, 40, gui.height - 40, 30);
        }

        @Override
        protected boolean isSelected(int id) {
            return this.selectedSlot == id;
        }

        public final int getSelectedSlot() {
            return this.selectedSlot > ScriptManager.INSTANCE.size() ? -1 : this.selectedSlot;
        }

        @Override
        protected int getSize() {
            return ScriptManager.INSTANCE.size();
        }

        @Override
        public void elementClicked(int id, boolean doubleClick, int var3, int var4) {
            this.selectedSlot = id;
        }

        @Override
        protected void drawSlot(int id, int x, int y, int var4, int var5, int var6) {
            Script script = ScriptManager.INSTANCE.get(id);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString("\u00a79" + script.getScriptName() + " \u00a77v" + script.getScriptVersion(), (float)this.width / 2.0f, (float)y + 2.0f, Color.LIGHT_GRAY.getRGB());
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString("by \u00a7c" + ArraysKt.joinToString$default(script.getScriptAuthors(), (CharSequence)", ", null, null, 0, null, null, 62, null), (float)this.width / 2.0f, (float)y + 15.0f, Color.LIGHT_GRAY.getRGB());
        }

        @Override
        protected void drawBackground() {
        }
    }
}

