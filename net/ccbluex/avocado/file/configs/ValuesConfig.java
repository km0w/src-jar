/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.file.configs;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.ModuleManager;
import net.ccbluex.avocado.features.special.ClientFixes;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.file.configs.models.ClientConfiguration;
import net.ccbluex.avocado.ui.client.altmanager.menus.altgenerator.GuiTheAltening;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/file/configs/ValuesConfig;", "Lnet/ccbluex/avocado/file/FileConfig;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "loadConfig", "", "saveConfig", "Avocado"})
public final class ValuesConfig
extends FileConfig {
    public ValuesConfig(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(file);
    }

    @Override
    public void loadConfig() throws IOException {
        Object prevVersion;
        JsonElement jsonElement = FileExtensionsKt.readJson(this.getFile());
        JsonObject jsonObject = jsonElement instanceof JsonObject ? (JsonObject)jsonElement : null;
        if (jsonObject == null) {
            return;
        }
        JsonObject json = jsonObject;
        Object object = json.get("ClientVersion");
        if (object == null || (object = ((JsonElement)object).getAsString()) == null) {
            object = "unknown";
        }
        if (!Intrinsics.areEqual(prevVersion = object, Avocado.INSTANCE.getClientVersionText())) {
            FileManager.INSTANCE.backupAllConfigs((String)prevVersion, Avocado.INSTANCE.getClientVersionText());
        }
        for (Map.Entry entry : json.entrySet()) {
            Module module;
            JsonObject jsonValue;
            Intrinsics.checkNotNull(entry);
            String key = (String)entry.getKey();
            JsonElement value = (JsonElement)entry.getValue();
            if (StringsKt.equals(key, "CommandPrefix", true)) {
                Avocado.INSTANCE.getCommandManager().setPrefix(value.getAsString());
                continue;
            }
            if (StringsKt.equals(key, EntityUtils.Targets.INSTANCE.getName(), true)) {
                Intrinsics.checkNotNull(value);
                EntityUtils.Targets.INSTANCE.fromJson(value);
                continue;
            }
            if (StringsKt.equals(key, ClientFixes.INSTANCE.getName(), true)) {
                Intrinsics.checkNotNull(value);
                ClientFixes.INSTANCE.fromJson(value);
                continue;
            }
            if (StringsKt.equals(key, "thealtening", true)) {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.google.gson.JsonObject");
                jsonValue = (JsonObject)value;
                if (!jsonValue.has("API-Key")) continue;
                GuiTheAltening.Companion.setApiKey(jsonValue.get("API-Key").getAsString());
                continue;
            }
            if (StringsKt.equals(key, ClientConfiguration.INSTANCE.getName(), true)) {
                Intrinsics.checkNotNull(value);
                ClientConfiguration.INSTANCE.fromJson(value);
                continue;
            }
            if (StringsKt.equals(key, "background", true)) {
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.google.gson.JsonObject");
                jsonValue = (JsonObject)value;
                if (jsonValue.has("Enabled")) {
                    ClientConfiguration.INSTANCE.setCustomBackground(jsonValue.get("Enabled").getAsBoolean());
                }
                if (!jsonValue.has("Particles")) continue;
                ClientConfiguration.INSTANCE.setParticles(jsonValue.get("Particles").getAsBoolean());
                continue;
            }
            ModuleManager moduleManager = Avocado.INSTANCE.getModuleManager();
            Intrinsics.checkNotNull(key);
            if (moduleManager.get(key) == null) continue;
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.google.gson.JsonObject");
            JsonObject jsonModule = (JsonObject)value;
            for (Value<?> moduleValue : module.getValues()) {
                JsonElement element = jsonModule.get(moduleValue.getName());
                if (element == null) continue;
                moduleValue.fromJson(element);
            }
        }
    }

    @Override
    public void saveConfig() {
        JsonObject jsonObject;
        JsonObject $this$saveConfig_u24lambda_u240 = jsonObject = new JsonObject();
        boolean bl = false;
        $this$saveConfig_u24lambda_u240.addProperty("CommandPrefix", Avocado.INSTANCE.getCommandManager().getPrefix());
        $this$saveConfig_u24lambda_u240.addProperty("ClientVersion", Avocado.INSTANCE.getClientVersionText());
        jsonObject.add(EntityUtils.Targets.INSTANCE.getName(), EntityUtils.Targets.INSTANCE.toJson());
        jsonObject.add(ClientFixes.INSTANCE.getName(), ClientFixes.INSTANCE.toJson());
        JsonObject theAlteningObject = new JsonObject();
        theAlteningObject.addProperty("API-Key", GuiTheAltening.Companion.getApiKey());
        jsonObject.add("thealtening", theAlteningObject);
        jsonObject.add(ClientConfiguration.INSTANCE.getName(), ClientConfiguration.INSTANCE.toJson());
        for (Module module : Avocado.INSTANCE.getModuleManager()) {
            if (module.getValues().isEmpty()) continue;
            JsonObject jsonModule = new JsonObject();
            for (Value<?> value : module.getValues()) {
                jsonModule.add(value.getName(), value.toJson());
            }
            jsonObject.add(module.getName(), jsonModule);
        }
        File file = this.getFile();
        String string = FileManager.INSTANCE.getPRETTY_GSON().toJson(jsonObject);
        Intrinsics.checkNotNullExpressionValue(string, "toJson(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
    }
}

