/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.file.configs;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.command.shortcuts.Shortcut;
import net.ccbluex.avocado.file.FileConfig;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.io.FileExtensionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016\u00a8\u0006\t"}, d2={"Lnet/ccbluex/avocado/file/configs/ShortcutsConfig;", "Lnet/ccbluex/avocado/file/FileConfig;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "loadConfig", "", "saveConfig", "Avocado"})
@SourceDebugExtension(value={"SMAP\nShortcutsConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutsConfig.kt\nnet/ccbluex/avocado/file/configs/ShortcutsConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,94:1\n1557#2:95\n1628#2,3:96\n37#3,2:99\n*S KotlinDebug\n*F\n+ 1 ShortcutsConfig.kt\nnet/ccbluex/avocado/file/configs/ShortcutsConfig\n*L\n47#1:95\n47#1:96,3\n47#1:99,2\n*E\n"})
public final class ShortcutsConfig
extends FileConfig {
    public ShortcutsConfig(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        super(file);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void loadConfig() {
        JsonElement jsonElement = FileExtensionsKt.readJson(this.getFile());
        JsonArray jsonArray = jsonElement instanceof JsonArray ? (JsonArray)jsonElement : null;
        if (jsonArray == null) {
            return;
        }
        JsonArray json = jsonArray;
        Iterator<JsonElement> iterator2 = json.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
        Iterator<JsonElement> iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Iterator<JsonElement> iterator4;
            Object object;
            JsonElement shortcutJson = iterator3.next();
            if (!(shortcutJson instanceof JsonObject) || (object = ((JsonObject)shortcutJson).get("name")) == null || (object = ((JsonElement)object).getAsString()) == null) continue;
            Object name = object;
            JsonElement jsonElement2 = ((JsonObject)shortcutJson).get("script");
            if (jsonElement2 == null || (jsonElement2 = jsonElement2.getAsJsonArray()) == null) continue;
            JsonElement scriptJson = jsonElement2;
            List script = new ArrayList();
            Intrinsics.checkNotNullExpressionValue(((JsonArray)scriptJson).iterator(), "iterator(...)");
            while (iterator4.hasNext()) {
                void $this$toTypedArray$iv;
                void $this$mapTo$iv$iv;
                Collection $this$map$iv;
                Command command2;
                Object object2;
                JsonElement scriptCommand = iterator4.next();
                if (!(scriptCommand instanceof JsonObject) || (object2 = ((JsonObject)scriptCommand).get("name")) == null || (object2 = ((JsonElement)object2).getAsString()) == null) continue;
                Object commandName = object2;
                JsonElement jsonElement3 = ((JsonObject)scriptCommand).get("arguments");
                if (jsonElement3 == null || (jsonElement3 = jsonElement3.getAsJsonArray()) == null) continue;
                JsonElement arguments = jsonElement3;
                if (Avocado.INSTANCE.getCommandManager().getCommand((String)commandName) == null) continue;
                Collection collection = script;
                Iterable iterable = (Iterable)((Object)arguments);
                Command command3 = command2;
                boolean $i$f$map = false;
                void var15_15 = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    JsonElement jsonElement4 = (JsonElement)item$iv$iv;
                    Collection collection2 = destination$iv$iv;
                    boolean bl = false;
                    collection2.add(it.getAsString());
                }
                $this$map$iv = (List)destination$iv$iv;
                boolean $i$f$toTypedArray = false;
                void thisCollection$iv = $this$toTypedArray$iv;
                collection.add(TuplesKt.to(command3, thisCollection$iv.toArray(new String[0])));
            }
            Avocado.INSTANCE.getCommandManager().registerCommand(new Shortcut((String)name, script));
        }
    }

    @Override
    public void saveConfig() {
        JsonArray jsonArray = new JsonArray();
        for (Command command2 : Avocado.INSTANCE.getCommandManager().getCommands()) {
            if (!(command2 instanceof Shortcut)) continue;
            JsonObject jsonCommand = new JsonObject();
            jsonCommand.addProperty("name", command2.getCommand());
            JsonArray scriptArray = new JsonArray();
            for (Pair<Command, String[]> pair : ((Shortcut)command2).getScript()) {
                JsonObject pairObject = new JsonObject();
                pairObject.addProperty("name", pair.getFirst().getCommand());
                JsonArray argumentsObject = new JsonArray();
                pairObject.add("arguments", argumentsObject);
                scriptArray.add(pairObject);
            }
            jsonCommand.add("script", scriptArray);
            jsonArray.add(jsonCommand);
        }
        File file = this.getFile();
        String string = FileManager.INSTANCE.getPRETTY_GSON().toJson(jsonArray);
        Intrinsics.checkNotNullExpressionValue(string, "toJson(...)");
        FilesKt.writeText$default(file, string, null, 2, null);
    }
}

