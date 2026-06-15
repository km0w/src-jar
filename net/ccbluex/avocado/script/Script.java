/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.script.ScriptEngine;
import jdk.internal.dynalink.beans.StaticClass;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.NashornScriptEngineFactory;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.script.ScriptManager;
import net.ccbluex.avocado.script.api.ScriptCommand;
import net.ccbluex.avocado.script.api.ScriptModule;
import net.ccbluex.avocado.script.api.ScriptTab;
import net.ccbluex.avocado.script.api.global.Chat;
import net.ccbluex.avocado.script.api.global.Item;
import net.ccbluex.avocado.script.api.global.Setting;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001:\u00017B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001fJ\u0016\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001fJ\u000e\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\u001fJ\u0012\u0010.\u001a\u0004\u0018\u00010\u000b2\u0006\u0010/\u001a\u00020\u000bH\u0002J\u0016\u00100\u001a\u00020&2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u001fJ\u0006\u00103\u001a\u00020&J\u0006\u00104\u001a\u00020&J\u000e\u00105\u001a\u00020&2\u0006\u0010\u0002\u001a\u00020\u000bJ\u0010\u00106\u001a\u00020&2\u0006\u00101\u001a\u00020\u000bH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u000bX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u000bX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\"\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015X\u0086.\u00a2\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0!X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00068"}, d2={"Lnet/ccbluex/avocado/script/Script;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "scriptFile", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getScriptFile", "()Ljava/io/File;", "scriptEngine", "Ljavax/script/ScriptEngine;", "scriptText", "", "scriptName", "getScriptName", "()Ljava/lang/String;", "setScriptName", "(Ljava/lang/String;)V", "scriptVersion", "getScriptVersion", "setScriptVersion", "scriptAuthors", "", "getScriptAuthors", "()[Ljava/lang/String;", "setScriptAuthors", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "state", "", "events", "", "Ljdk/nashorn/api/scripting/JSObject;", "registeredModules", "", "Lnet/ccbluex/avocado/features/module/Module;", "registeredCommands", "Lnet/ccbluex/avocado/features/command/Command;", "initScript", "", "registerModule", "moduleObject", "callback", "registerCommand", "commandObject", "registerTab", "tabObject", "getMagicComment", "name", "on", "eventName", "handler", "onEnable", "onDisable", "import", "callEvent", "RegisterScript", "Avocado"})
@SourceDebugExtension(value={"SMAP\nScript.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Script.kt\nnet/ccbluex/avocado/script/Script\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,215:1\n37#2,2:216\n1317#3,2:218\n1863#4,2:220\n1863#4,2:222\n*S KotlinDebug\n*F\n+ 1 Script.kt\nnet/ccbluex/avocado/script/Script\n*L\n49#1:216,2\n148#1:218,2\n187#1:220,2\n188#1:222,2\n*E\n"})
public final class Script
implements MinecraftInstance {
    @NotNull
    private final File scriptFile;
    @NotNull
    private final ScriptEngine scriptEngine;
    @NotNull
    private final String scriptText;
    public String scriptName;
    public String scriptVersion;
    public String[] scriptAuthors;
    private boolean state;
    @NotNull
    private final Map<String, JSObject> events;
    @NotNull
    private final List<Module> registeredModules;
    @NotNull
    private final List<Command> registeredCommands;

    public Script(@NotNull File scriptFile) {
        Object object;
        block3: {
            block2: {
                char[] cArray;
                Intrinsics.checkNotNullParameter(scriptFile, "scriptFile");
                this.scriptFile = scriptFile;
                this.scriptText = FilesKt.readText$default(this.scriptFile, null, 1, null);
                this.events = new LinkedHashMap();
                this.registeredModules = new ArrayList();
                this.registeredCommands = new ArrayList();
                object = this.getMagicComment("engine_flags");
                if (object == null || (object = StringsKt.split$default((CharSequence)object, cArray = new char[]{','}, false, 0, 6, null)) == null) break block2;
                Collection $this$toTypedArray$iv = (Collection)object;
                boolean $i$f$toTypedArray = false;
                Collection thisCollection$iv = $this$toTypedArray$iv;
                object = thisCollection$iv.toArray(new String[0]);
                if (object != null) break block3;
            }
            object = new String[]{};
        }
        String[] engineFlags = object;
        ScriptEngine $this$_init__u24lambda_u240 = this.scriptEngine = new NashornScriptEngineFactory().getScriptEngine(Arrays.copyOf(engineFlags, engineFlags.length));
        boolean bl = false;
        $this$_init__u24lambda_u240.put("Chat", StaticClass.forClass(Chat.class));
        $this$_init__u24lambda_u240.put("Setting", StaticClass.forClass(Setting.class));
        $this$_init__u24lambda_u240.put("Item", StaticClass.forClass(Item.class));
        $this$_init__u24lambda_u240.put("mc", this.getMc());
        $this$_init__u24lambda_u240.put("moduleManager", Avocado.INSTANCE.getModuleManager());
        $this$_init__u24lambda_u240.put("commandManager", Avocado.INSTANCE.getCommandManager());
        $this$_init__u24lambda_u240.put("scriptManager", Avocado.INSTANCE.getScriptManager());
        $this$_init__u24lambda_u240.put("registerScript", new RegisterScript());
    }

    @NotNull
    public final File getScriptFile() {
        return this.scriptFile;
    }

    @NotNull
    public final String getScriptName() {
        String string = this.scriptName;
        if (string != null) {
            return string;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scriptName");
        return null;
    }

    public final void setScriptName(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.scriptName = string;
    }

    @NotNull
    public final String getScriptVersion() {
        String string = this.scriptVersion;
        if (string != null) {
            return string;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scriptVersion");
        return null;
    }

    public final void setScriptVersion(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.scriptVersion = string;
    }

    @NotNull
    public final String[] getScriptAuthors() {
        if (this.scriptAuthors != null) {
            return this.scriptAuthors;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scriptAuthors");
        return null;
    }

    public final void setScriptAuthors(@NotNull String[] stringArray) {
        Intrinsics.checkNotNullParameter(stringArray, "<set-?>");
        this.scriptAuthors = stringArray;
    }

    public final void initScript() {
        this.scriptEngine.eval(this.scriptText);
        this.callEvent("load");
        ClientUtils.INSTANCE.getLOGGER().info("[ScriptAPI] Successfully loaded script '" + this.scriptFile.getName() + "'.");
    }

    public final void registerModule(@NotNull JSObject moduleObject, @NotNull JSObject callback) {
        Category category;
        Object v3;
        String description;
        String name;
        block2: {
            Intrinsics.checkNotNullParameter(moduleObject, "moduleObject");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Object object = moduleObject.getMember("name");
            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
            name = (String)object;
            Object object2 = moduleObject.getMember("description");
            Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.String");
            description = (String)object2;
            Object object3 = moduleObject.getMember("category");
            Intrinsics.checkNotNull(object3, "null cannot be cast to non-null type kotlin.String");
            String categoryString = (String)object3;
            Iterable iterable = Category.getEntries();
            for (Object t : iterable) {
                Category it = (Category)((Object)t);
                boolean bl = false;
                if (!StringsKt.equals(it.getDisplayName(), categoryString, true)) continue;
                v3 = t;
                break block2;
            }
            v3 = null;
        }
        if ((category = (Category)v3) == null) {
            category = Category.FUN;
        }
        Category category2 = category;
        ScriptModule module = new ScriptModule(name, category2, description, moduleObject);
        Avocado.INSTANCE.getModuleManager().registerModule(module);
        ((Collection)this.registeredModules).add(module);
        Object[] objectArray = new Object[]{module};
        callback.call(moduleObject, objectArray);
    }

    public final void registerCommand(@NotNull JSObject commandObject, @NotNull JSObject callback) {
        Intrinsics.checkNotNullParameter(commandObject, "commandObject");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ScriptCommand command2 = new ScriptCommand(commandObject);
        Avocado.INSTANCE.getCommandManager().registerCommand(command2);
        ((Collection)this.registeredCommands).add(command2);
        Object[] objectArray = new Object[]{command2};
        callback.call(commandObject, objectArray);
    }

    public final void registerTab(@NotNull JSObject tabObject) {
        Intrinsics.checkNotNullParameter(tabObject, "tabObject");
        new ScriptTab(tabObject);
    }

    private final String getMagicComment(String name) {
        String magicPrefix = "///";
        Sequence<String> $this$forEach$iv = StringsKt.lineSequence(this.scriptText);
        boolean $i$f$forEach = false;
        Iterator<String> iterator2 = $this$forEach$iv.iterator();
        while (iterator2.hasNext()) {
            String element$iv;
            String it = element$iv = iterator2.next();
            boolean bl = false;
            if (!StringsKt.startsWith$default(it, magicPrefix, false, 2, null)) {
                return null;
            }
            String[] stringArray = new String[]{"="};
            List commentData = StringsKt.split$default(it.subSequence(magicPrefix.length(), it.length()), stringArray, false, 2, 2, null);
            if (!Intrinsics.areEqual(((Object)StringsKt.trim((CharSequence)((String)CollectionsKt.first(commentData)))).toString(), name)) continue;
            return ((Object)StringsKt.trim((CharSequence)((String)CollectionsKt.last(commentData)))).toString();
        }
        return null;
    }

    public final void on(@NotNull String eventName, @NotNull JSObject handler2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(handler2, "handler");
        this.events.put(eventName, handler2);
    }

    public final void onEnable() {
        if (this.state) {
            return;
        }
        this.callEvent("enable");
        this.state = true;
    }

    public final void onDisable() {
        MinecraftInstance it;
        if (!this.state) {
            return;
        }
        Iterable $this$forEach$iv = this.registeredModules;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            it = (Module)element$iv;
            boolean bl = false;
            Avocado.INSTANCE.getModuleManager().unregisterModule((Module)it);
        }
        $this$forEach$iv = this.registeredCommands;
        $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            it = (Command)element$iv;
            boolean bl = false;
            Avocado.INSTANCE.getCommandManager().unregisterCommand((Command)it);
        }
        this.callEvent("disable");
        this.state = false;
    }

    public final void import(@NotNull String scriptFile) {
        Intrinsics.checkNotNullParameter(scriptFile, "scriptFile");
        String scriptText = FilesKt.readText$default(new File(ScriptManager.INSTANCE.getScriptsFolder(), scriptFile), null, 1, null);
        this.scriptEngine.eval(scriptText);
    }

    private final void callEvent(String eventName) {
        try {
            JSObject jSObject = this.events.get(eventName);
            if (jSObject != null) {
                jSObject.call(null, new Object[0]);
            }
        }
        catch (Throwable throwable) {
            ClientUtils.INSTANCE.getLOGGER().error("[ScriptAPI] Exception in script '" + this.getScriptName() + "'!", throwable);
        }
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\b"}, d2={"Lnet/ccbluex/avocado/script/Script$RegisterScript;", "Ljava/util/function/Function;", "Ljdk/nashorn/api/scripting/JSObject;", "Lnet/ccbluex/avocado/script/Script;", "<init>", "(Lnet/ccbluex/avocado/script/Script;)V", "apply", "scriptObject", "Avocado"})
    public final class RegisterScript
    implements Function<JSObject, Script> {
        @Override
        @NotNull
        public Script apply(@NotNull JSObject scriptObject) {
            Intrinsics.checkNotNullParameter(scriptObject, "scriptObject");
            Object object = scriptObject.getMember("name");
            Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
            Script.this.setScriptName((String)object);
            Object object2 = scriptObject.getMember("version");
            Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.String");
            Script.this.setScriptVersion((String)object2);
            Object object3 = ScriptUtils.convert(scriptObject.getMember("authors"), String[].class);
            Intrinsics.checkNotNull(object3, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            Script.this.setScriptAuthors((String[])object3);
            return Script.this;
        }
    }
}

