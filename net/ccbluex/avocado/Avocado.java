/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado;

import com.formdev.flatlaf.themes.FlatMacLightLaf;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import javax.swing.UIManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import net.ccbluex.avocado.api.ClientUpdate;
import net.ccbluex.avocado.event.ClientShutdownEvent;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.StartupEvent;
import net.ccbluex.avocado.features.command.CommandManager;
import net.ccbluex.avocado.features.module.ModuleManager;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.file.configs.models.ClientConfiguration;
import net.ccbluex.avocado.lang.LanguageManager;
import net.ccbluex.avocado.script.ScriptManager;
import net.ccbluex.avocado.script.remapper.Remapper;
import net.ccbluex.avocado.tabs.BlocksTab;
import net.ccbluex.avocado.tabs.ExploitsTab;
import net.ccbluex.avocado.ui.client.altmanager.GuiAltManager;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.ClassUtils;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.JavaVersionKt;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.ccbluex.avocado.utils.render.shader.Background;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\n\u0010@\u001a\u0006\u0012\u0002\b\u00030AJ\u0006\u0010B\u001a\u00020CJ\u0006\u0010D\u001a\u00020CR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\u0005X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0014\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u001a\u0010\u001a\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020'\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020+\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010.\u001a\u00020/\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u00102\u001a\u000203\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u00106\u001a\u000207\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?\u00a8\u0006E"}, d2={"Lnet/ccbluex/avocado/Avocado;", "", "<init>", "()V", "CLIENT_NAME", "", "CLIENT_AUTHOR", "CLIENT_CLOUD", "CLIENT_WEBSITE", "CLIENT_GITHUB", "MINECRAFT_VERSION", "clientVersionText", "getClientVersionText", "()Ljava/lang/String;", "clientVersionNumber", "", "getClientVersionNumber", "()I", "clientCommit", "getClientCommit", "clientBranch", "getClientBranch", "IN_DEV", "", "clientTitle", "getClientTitle", "isStarting", "()Z", "setStarting", "(Z)V", "moduleManager", "Lnet/ccbluex/avocado/features/module/ModuleManager;", "getModuleManager", "()Lnet/ccbluex/avocado/features/module/ModuleManager;", "commandManager", "Lnet/ccbluex/avocado/features/command/CommandManager;", "getCommandManager", "()Lnet/ccbluex/avocado/features/command/CommandManager;", "eventManager", "Lnet/ccbluex/avocado/event/EventManager;", "getEventManager", "()Lnet/ccbluex/avocado/event/EventManager;", "fileManager", "Lnet/ccbluex/avocado/file/FileManager;", "getFileManager", "()Lnet/ccbluex/avocado/file/FileManager;", "scriptManager", "Lnet/ccbluex/avocado/script/ScriptManager;", "getScriptManager", "()Lnet/ccbluex/avocado/script/ScriptManager;", "hud", "Lnet/ccbluex/avocado/ui/client/hud/HUD;", "getHud", "()Lnet/ccbluex/avocado/ui/client/hud/HUD;", "clickGui", "Lnet/ccbluex/avocado/ui/client/clickgui/ClickGui;", "getClickGui", "()Lnet/ccbluex/avocado/ui/client/clickgui/ClickGui;", "background", "Lnet/ccbluex/avocado/utils/render/shader/Background;", "getBackground", "()Lnet/ccbluex/avocado/utils/render/shader/Background;", "setBackground", "(Lnet/ccbluex/avocado/utils/render/shader/Background;)V", "preload", "Ljava/util/concurrent/Future;", "startClient", "", "stopClient", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAvocado.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Avocado.kt\nnet/ccbluex/avocado/Avocado\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
public final class Avocado {
    @NotNull
    public static final Avocado INSTANCE;
    @NotNull
    public static final String CLIENT_NAME = "Avocado";
    @NotNull
    public static final String CLIENT_AUTHOR = "CCBlueX, BPM";
    @NotNull
    public static final String CLIENT_CLOUD = "";
    @NotNull
    public static final String CLIENT_WEBSITE = "https://github.com/AvocadoClient";
    @NotNull
    public static final String CLIENT_GITHUB = "https://github.com/AvocadoClient";
    @NotNull
    public static final String MINECRAFT_VERSION = "1.8.9";
    @NotNull
    private static final String clientVersionText;
    private static final int clientVersionNumber;
    @NotNull
    private static final String clientCommit;
    @NotNull
    private static final String clientBranch;
    public static final boolean IN_DEV = false;
    @NotNull
    private static final String clientTitle;
    private static boolean isStarting;
    @NotNull
    private static final ModuleManager moduleManager;
    @NotNull
    private static final CommandManager commandManager;
    @NotNull
    private static final EventManager eventManager;
    @NotNull
    private static final FileManager fileManager;
    @NotNull
    private static final ScriptManager scriptManager;
    @NotNull
    private static final HUD hud;
    @NotNull
    private static final ClickGui clickGui;
    @Nullable
    private static Background background;

    private Avocado() {
    }

    @NotNull
    public final String getClientVersionText() {
        return clientVersionText;
    }

    public final int getClientVersionNumber() {
        return clientVersionNumber;
    }

    @NotNull
    public final String getClientCommit() {
        return clientCommit;
    }

    @NotNull
    public final String getClientBranch() {
        return clientBranch;
    }

    @NotNull
    public final String getClientTitle() {
        return clientTitle;
    }

    public final boolean isStarting() {
        return isStarting;
    }

    public final void setStarting(boolean bl) {
        isStarting = bl;
    }

    @NotNull
    public final ModuleManager getModuleManager() {
        return moduleManager;
    }

    @NotNull
    public final CommandManager getCommandManager() {
        return commandManager;
    }

    @NotNull
    public final EventManager getEventManager() {
        return eventManager;
    }

    @NotNull
    public final FileManager getFileManager() {
        return fileManager;
    }

    @NotNull
    public final ScriptManager getScriptManager() {
        return scriptManager;
    }

    @NotNull
    public final HUD getHud() {
        return hud;
    }

    @NotNull
    public final ClickGui getClickGui() {
        return clickGui;
    }

    @Nullable
    public final Background getBackground() {
        return background;
    }

    public final void setBackground(@Nullable Background background) {
        Avocado.background = background;
    }

    @NotNull
    public final Future<?> preload() {
        JavaVersionKt.getJavaVersion();
        UIManager.setLookAndFeel(new FlatMacLightLaf());
        CompletableFuture<Unit> future = new CompletableFuture<Unit>();
        BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(future, null){
            int label;
            final /* synthetic */ CompletableFuture<Unit> $future;
            {
                this.$future = $future;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure(object);
                        try {
                            ClientUtils.INSTANCE.getLOGGER().info("Starting preload tasks of Avocado");
                            LanguageManager.INSTANCE.loadLanguages();
                            GuiAltManager.Companion.loadActiveGenerators();
                            Remapper.INSTANCE.loadSrg();
                            ClientUtils.INSTANCE.getLOGGER().info("Preload tasks of Avocado are completed!");
                            this.$future.complete(Unit.INSTANCE);
                        }
                        catch (Exception e2) {
                            this.$future.completeExceptionally(e2);
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }, 3, null);
        return future;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void startClient() {
        block10: {
            isStarting = true;
            ClientUtils.INSTANCE.getLOGGER().info("Starting Avocado " + clientVersionText + " " + clientCommit + ", by CCBlueX, BPM");
            try {
                Object object;
                Fonts.INSTANCE.loadFonts();
                CommandManager.INSTANCE.registerCommands();
                ModuleManager.INSTANCE.registerModules();
                Object object2 = this;
                try {
                    Avocado $this$startClient_u24lambda_u241 = object2;
                    boolean bl = false;
                    Remapper.INSTANCE.loadSrg();
                    if (!Remapper.INSTANCE.getMappingsLoaded()) {
                        throw new IllegalStateException("Failed to load SRG mappings.".toString());
                    }
                    ScriptManager.INSTANCE.loadScripts();
                    ScriptManager.INSTANCE.enableScripts();
                    object = Result.constructor-impl(Unit.INSTANCE);
                }
                catch (Throwable bl) {
                    object = Result.constructor-impl(ResultKt.createFailure(bl));
                }
                object2 = object;
                Throwable throwable = Result.exceptionOrNull-impl(object2);
                if (throwable != null) {
                    Object it = object = throwable;
                    boolean bl = false;
                    ClientUtils.INSTANCE.getLOGGER().error("Failed to load scripts.", (Throwable)it);
                }
                FileManager.INSTANCE.loadAllConfigs();
                ClientConfiguration.INSTANCE.updateClientWindow();
                if (ClassUtils.INSTANCE.hasForge()) {
                    new BlocksTab();
                    new ExploitsTab();
                }
                ClientUtils.INSTANCE.disableFastRender();
                FileManager.INSTANCE.loadBackground();
                isStarting = false;
                if (FileManager.INSTANCE.getFirstStart() || !FileManager.INSTANCE.getBackedup()) break block10;
            }
            catch (Exception e2) {
                block11: {
                    try {
                        ClientUtils.INSTANCE.getLOGGER().error("Failed to start client: " + e2.getMessage());
                        MiscUtils.showErrorPopup$default(e2, null, null, 3, null);
                        isStarting = false;
                        if (FileManager.INSTANCE.getFirstStart() || !FileManager.INSTANCE.getBackedup()) break block11;
                    }
                    catch (Throwable throwable) {
                        isStarting = false;
                        if (!FileManager.INSTANCE.getFirstStart() && FileManager.INSTANCE.getBackedup()) {
                            BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null){
                                int label;

                                public final Object invokeSuspend(Object object) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure(object);
                                            MiscUtils.showMessageDialog$default("Warning: backup triggered", "Client update detected! Please check the config folder.", 0, 4, null);
                                            return Unit.INSTANCE;
                                        }
                                    }
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }

                                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                    return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }, 3, null);
                        }
                        EventManager.INSTANCE.call((Event)StartupEvent.INSTANCE);
                        ClientUtils.INSTANCE.getLOGGER().info("Successfully started client");
                        throw throwable;
                    }
                    BuildersKt.launch$default(SharedScopes.IO, null, null, new /* invalid duplicate definition of identical inner class */, 3, null);
                }
                EventManager.INSTANCE.call((Event)StartupEvent.INSTANCE);
                ClientUtils.INSTANCE.getLOGGER().info("Successfully started client");
            }
            BuildersKt.launch$default(SharedScopes.IO, null, null, new /* invalid duplicate definition of identical inner class */, 3, null);
        }
        EventManager.INSTANCE.call((Event)StartupEvent.INSTANCE);
        ClientUtils.INSTANCE.getLOGGER().info("Successfully started client");
    }

    public final void stopClient() {
        EventManager.INSTANCE.call((Event)ClientShutdownEvent.INSTANCE);
        SharedScopes.INSTANCE.stop();
        FileManager.INSTANCE.saveAllConfigs();
    }

    static {
        Object v;
        block5: {
            Object object;
            block4: {
                INSTANCE = new Avocado();
                clientVersionText = "B3.5";
                String string = clientVersionText.substring(1);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                Integer n = StringsKt.toIntOrNull(string);
                clientVersionNumber = n != null ? n : 0;
                object = ClientUpdate.INSTANCE.getGitInfo().get("git.commit.id.abbrev");
                if (object == null) break block4;
                Object it = object;
                boolean bl = false;
                String string2 = "git-" + it;
                object = string2;
                if (string2 != null) break block5;
            }
            object = clientCommit = "(BETA)";
        }
        if ((v = ClientUpdate.INSTANCE.getGitInfo().get("git.branch")) == null || (v = v.toString()) == null) {
            v = "(BETA)";
        }
        clientBranch = v;
        clientTitle = "Avocado " + clientVersionText + "  (BETA) | 1.8.9" + CLIENT_CLOUD;
        isStarting = true;
        moduleManager = ModuleManager.INSTANCE;
        commandManager = CommandManager.INSTANCE;
        eventManager = EventManager.INSTANCE;
        fileManager = FileManager.INSTANCE;
        scriptManager = ScriptManager.INSTANCE;
        hud = HUD.INSTANCE;
        clickGui = ClickGui.INSTANCE;
    }
}

