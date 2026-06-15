/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.file.configs;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.clickgui.Panel;
import net.ccbluex.avocado.ui.client.clickgui.elements.Element;
import net.ccbluex.avocado.ui.client.clickgui.elements.ModuleElement;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/file/configs/ClickGuiConfig;", "Lnet/ccbluex/avocado/file/FileConfig;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "loadDefault", "", "loadConfig", "saveConfig", "Avocado"})
public final class ClickGuiConfig
extends FileConfig {
    public ClickGuiConfig(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(file);
    }

    @Override
    public void loadDefault() {
        ClickGui.INSTANCE.setDefault();
    }

    @Override
    public void loadConfig() throws IOException {
        this.loadDefault();
        JsonElement jsonElement = FileExtensionsKt.readJson(this.getFile());
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject)jsonElement : null;
        if (jsonObject == null) {
            return;
        }
        JsonObject json = jsonObject;
        Iterator iterator2 = Avocado.INSTANCE.getClickGui().getPanels().iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Object e2 = iterator3.next();
            Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
            Panel panel = (Panel)e2;
            if (!json.has(panel.getName())) continue;
            try {
                JsonObject panelObject = json.getAsJsonObject(panel.getName());
                panel.setOpen(panelObject.get("open").getAsBoolean());
                panel.setVisible(panelObject.get("visible").getAsBoolean());
                panel.setX(panelObject.get("posX").getAsInt());
                panel.setY(panelObject.get("posY").getAsInt());
                for (Element element : panel.getElements()) {
                    if (!(element instanceof ModuleElement) || !panelObject.has(((ModuleElement)element).getModule().getName())) continue;
                    try {
                        JsonObject elementObject = panelObject.getAsJsonObject(((ModuleElement)element).getModule().getName());
                        ((ModuleElement)element).setShowSettings(elementObject.get("Settings").getAsBoolean());
                    }
                    catch (Exception e3) {
                        ClientUtils.INSTANCE.getLOGGER().error("Error while loading clickgui module element with the name '" + Module.getName$default(((ModuleElement)element).getModule(), false, 1, null) + "' (Panel Name: " + panel.getName() + ").", (Throwable)e3);
                    }
                }
            }
            catch (Exception e4) {
                ClientUtils.INSTANCE.getLOGGER().error("Error while loading clickgui panel with the name '" + panel.getName() + "'.", (Throwable)e4);
            }
        }
    }

    @Override
    public void saveConfig() throws IOException {
        JsonObject jsonObject = new JsonObject();
        Iterator iterator2 = Avocado.INSTANCE.getClickGui().getPanels().iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            JsonObject panelObject;
            Object e2 = iterator3.next();
            Intrinsics.checkNotNullExpressionValue(e2, "next(...)");
            Panel panel = (Panel)e2;
            JsonObject $this$saveConfig_u24lambda_u240 = panelObject = new JsonObject();
            boolean bl = false;
            $this$saveConfig_u24lambda_u240.addProperty("open", panel.getOpen());
            $this$saveConfig_u24lambda_u240.addProperty("visible", panel.isVisible());
            $this$saveConfig_u24lambda_u240.addProperty("posX", panel.getX());
            $this$saveConfig_u24lambda_u240.addProperty("posY", panel.getY());
            for (Element element : panel.getElements()) {
                if (!(element instanceof ModuleElement)) continue;
                JsonObject elementObject = new JsonObject();
                elementObject.addProperty("Settings", ((ModuleElement)element).getShowSettings());
                panelObject.add(((ModuleElement)element).getModule().getName(), elementObject);
            }
            jsonObject.add(panel.getName(), panelObject);
        }
        File file = this.getFile();
        String string = FileManager.INSTANCE.getPRETTY_GSON().toJson(jsonObject);
        Intrinsics.checkNotNullExpressionValue(string, "toJson(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
    }
}

