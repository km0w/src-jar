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
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.ModuleManager;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import net.ccbluex.avocado.utils.io.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/file/configs/ModulesConfig;", "Lnet/ccbluex/avocado/file/FileConfig;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "loadConfig", "", "saveConfig", "Avocado"})
@SourceDebugExtension(value={"SMAP\nModulesConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModulesConfig.kt\nnet/ccbluex/avocado/file/configs/ModulesConfig\n+ 2 GsonExtensions.kt\nnet/ccbluex/avocado/utils/io/GsonExtensionsKt\n*L\n1#1,53:1\n71#2:54\n71#2:55\n*S KotlinDebug\n*F\n+ 1 ModulesConfig.kt\nnet/ccbluex/avocado/file/configs/ModulesConfig\n*L\n43#1:54\n45#1:55\n*E\n"})
public final class ModulesConfig
extends FileConfig {
    public ModulesConfig(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(file);
    }

    @Override
    public void loadConfig() throws IOException {
        JsonElement object2 = FileExtensionsKt.readJson(this.getFile());
        JsonObject jsonObject = object2 instanceof JsonObject ? (JsonObject)object2 : null;
        if (jsonObject == null) {
            return;
        }
        JsonObject json = jsonObject;
        for (Map.Entry<String, JsonElement> entry : json.entrySet()) {
            Module module;
            Intrinsics.checkNotNull(entry);
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            ModuleManager moduleManager = Avocado.INSTANCE.getModuleManager();
            Intrinsics.checkNotNull(key);
            if (moduleManager.get(key) == null) continue;
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.google.gson.JsonObject");
            JsonObject jsonModule = (JsonObject)value;
            module.setState(jsonModule.get("State").getAsBoolean());
            module.setKeyBind(jsonModule.get("KeyBind").getAsInt());
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void saveConfig() throws IOException {
        JsonObjectBuilder jsonObjectBuilder;
        boolean $i$f$json = false;
        JsonObjectBuilder $this$saveConfig_u24lambda_u241 = jsonObjectBuilder = new JsonObjectBuilder();
        boolean bl = false;
        for (Module module : Avocado.INSTANCE.getModuleManager()) {
            void $this$saveConfig_u24lambda_u241_u24lambda_u240;
            JsonObjectBuilder jsonObjectBuilder2;
            boolean $i$f$json2 = false;
            JsonObjectBuilder jsonObjectBuilder3 = jsonObjectBuilder2 = new JsonObjectBuilder();
            String string = module.getName();
            JsonObjectBuilder jsonObjectBuilder4 = $this$saveConfig_u24lambda_u241;
            boolean bl2 = false;
            $this$saveConfig_u24lambda_u241_u24lambda_u240.to("State", module.getState());
            $this$saveConfig_u24lambda_u241_u24lambda_u240.to("KeyBind", module.getKeyBind());
            Unit unit = Unit.INSTANCE;
            jsonObjectBuilder4.to(string, jsonObjectBuilder2.build());
        }
        JsonObject jsonObject = jsonObjectBuilder.build();
        File file = this.getFile();
        String string = FileManager.INSTANCE.getPRETTY_GSON().toJson(jsonObject);
        Intrinsics.checkNotNullExpressionValue(string, "toJson(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
    }
}

