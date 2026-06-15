/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.features.command.CommandManager;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.script.ScriptManager;
import net.ccbluex.avocado.ui.font.Fonts;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016\u00a2\u0006\u0002\u0010\t\u00a8\u0006\n"}, d2={"Lnet/ccbluex/avocado/features/command/commands/ReloadCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "<init>", "()V", "execute", "", "args", "", "", "([Ljava/lang/String;)V", "Avocado"})
public final class ReloadCommand
extends Command {
    @NotNull
    public static final ReloadCommand INSTANCE = new ReloadCommand();

    private ReloadCommand() {
        String[] stringArray = new String[]{"configreload"};
        super("reload", stringArray);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        this.chat("Reloading...");
        Avocado.INSTANCE.setStarting(true);
        this.chat("\u00a7c\u00a7lReloading commands...");
        CommandManager.INSTANCE.registerCommands();
        ScriptManager.INSTANCE.disableScripts();
        ScriptManager.INSTANCE.unloadScripts();
        for (Module module : Avocado.INSTANCE.getModuleManager()) {
            Avocado.INSTANCE.getModuleManager().generateCommand$Avocado(module);
        }
        this.chat("\u00a7c\u00a7lReloading scripts...");
        ScriptManager.INSTANCE.reloadScripts();
        this.chat("\u00a7c\u00a7lReloading fonts...");
        Fonts.INSTANCE.loadFonts();
        this.chat("\u00a7c\u00a7lReloading modules...");
        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getModulesConfig());
        this.chat("\u00a7c\u00a7lReloading values...");
        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getValuesConfig());
        this.chat("\u00a7c\u00a7lReloading accounts...");
        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getAccountsConfig());
        this.chat("\u00a7c\u00a7lReloading friends...");
        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getFriendsConfig());
        this.chat("\u00a7c\u00a7lReloading xray...");
        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getXrayConfig());
        this.chat("\u00a7c\u00a7lReloading HUD...");
        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getHudConfig());
        this.chat("\u00a7c\u00a7lReloading ClickGUI...");
        FileManager.INSTANCE.loadConfig(FileManager.INSTANCE.getClickGuiConfig());
        Avocado.INSTANCE.setStarting(false);
        this.chat("Reloaded.");
    }
}

