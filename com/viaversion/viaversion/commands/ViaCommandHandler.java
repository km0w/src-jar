/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.commands;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.command.ViaCommandSender;
import com.viaversion.viaversion.api.command.ViaSubCommand;
import com.viaversion.viaversion.api.command.ViaVersionCommand;
import com.viaversion.viaversion.commands.defaultsubs.AutoTeamSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.DebugSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.DisplayLeaksSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.DontBugMeSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.DumpSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.ListSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.PPSSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.PlayerSubCmd;
import com.viaversion.viaversion.commands.defaultsubs.ReloadSubCmd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class ViaCommandHandler
implements ViaVersionCommand {
    private final Map<String, ViaSubCommand> commandMap = new HashMap<String, ViaSubCommand>();

    @Deprecated
    public ViaCommandHandler() {
        this(true);
    }

    public ViaCommandHandler(boolean checkForUpdates) {
        this.registerSubCommand(new ListSubCmd());
        this.registerSubCommand(new PPSSubCmd());
        this.registerSubCommand(new DebugSubCmd());
        this.registerSubCommand(new DumpSubCmd());
        this.registerSubCommand(new DisplayLeaksSubCmd());
        this.registerSubCommand(new AutoTeamSubCmd());
        this.registerSubCommand(new ReloadSubCmd());
        this.registerSubCommand(new PlayerSubCmd());
        if (checkForUpdates) {
            this.registerSubCommand(new DontBugMeSubCmd());
        }
    }

    @Override
    public void registerSubCommand(ViaSubCommand command2) {
        Preconditions.checkArgument(command2.name().matches("^[a-z0-9_-]{3,15}$"), ViaCommandHandler.jvmdowngrader$concat$registerSubCommand$1(command2.name()));
        Preconditions.checkArgument(!this.hasSubCommand(command2.name()), ViaCommandHandler.jvmdowngrader$concat$registerSubCommand$2(command2.name()));
        this.commandMap.put(command2.name().toLowerCase(Locale.ROOT), command2);
    }

    @Override
    public void removeSubCommand(String name) {
        this.commandMap.remove(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public boolean hasSubCommand(String name) {
        return this.commandMap.containsKey(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public ViaSubCommand getSubCommand(String name) {
        return this.commandMap.get(name.toLowerCase(Locale.ROOT));
    }

    @Override
    public boolean onCommand(ViaCommandSender sender, String[] args2) {
        boolean hasPermissions = sender.hasPermission("viaversion.admin");
        for (ViaSubCommand command2 : this.commandMap.values()) {
            if (!sender.hasPermission(command2.permission())) continue;
            hasPermissions = true;
            break;
        }
        if (!hasPermissions) {
            sender.sendMessage(ViaSubCommand.color("&cYou are not allowed to use this command!"));
            return false;
        }
        if (args2.length == 0) {
            this.showHelp(sender);
            return false;
        }
        if (!this.hasSubCommand(args2[0])) {
            sender.sendMessage(ViaSubCommand.color("&cThis command does not exist."));
            this.showHelp(sender);
            return false;
        }
        ViaSubCommand handler2 = this.getSubCommand(args2[0]);
        if (!this.hasPermission(sender, handler2.permission())) {
            sender.sendMessage(ViaSubCommand.color("&cYou are not allowed to use this command!"));
            return false;
        }
        String[] subArgs = Arrays.copyOfRange(args2, 1, args2.length);
        boolean result2 = handler2.execute(sender, subArgs);
        if (!result2) {
            sender.sendMessage(ViaCommandHandler.jvmdowngrader$concat$onCommand$1(handler2.usage()));
        }
        return result2;
    }

    @Override
    public List<String> onTabComplete(ViaCommandSender sender, String[] args2) {
        Set<ViaSubCommand> allowed = this.calculateAllowedCommands(sender);
        ArrayList<String> output = new ArrayList<String>();
        if (args2.length == 1) {
            if (!args2[0].isEmpty()) {
                for (ViaSubCommand sub : allowed) {
                    if (!sub.name().toLowerCase(Locale.ROOT).startsWith(args2[0].toLowerCase(Locale.ROOT))) continue;
                    output.add(sub.name());
                }
            } else {
                for (ViaSubCommand sub : allowed) {
                    output.add(sub.name());
                }
            }
        } else if (args2.length >= 2 && this.getSubCommand(args2[0]) != null) {
            ViaSubCommand sub = this.getSubCommand(args2[0]);
            if (!allowed.contains(sub)) {
                return output;
            }
            String[] subArgs = Arrays.copyOfRange(args2, 1, args2.length);
            List<String> tab = sub.onTabComplete(sender, subArgs);
            Collections.sort(tab);
            if (!tab.isEmpty()) {
                String currArg = subArgs[subArgs.length - 1];
                for (String s : tab) {
                    if (!s.toLowerCase(Locale.ROOT).startsWith(currArg.toLowerCase(Locale.ROOT))) continue;
                    output.add(s);
                }
            }
            return output;
        }
        return output;
    }

    @Override
    public void showHelp(ViaCommandSender sender) {
        Set<ViaSubCommand> allowed = this.calculateAllowedCommands(sender);
        if (allowed.isEmpty()) {
            sender.sendMessage(ViaSubCommand.color("&cYou are not allowed to use these commands!"));
            return;
        }
        sender.sendMessage(ViaSubCommand.color(ViaCommandHandler.jvmdowngrader$concat$showHelp$1(Via.getPlatform().getPluginVersion())));
        sender.sendMessage(ViaSubCommand.color("&6Commands:"));
        for (ViaSubCommand cmd : allowed) {
            sender.sendMessage(ViaSubCommand.color(String.format("&2/viaversion %s &7- &6%s", cmd.usage(), cmd.description())));
        }
        allowed.clear();
    }

    private Set<ViaSubCommand> calculateAllowedCommands(ViaCommandSender sender) {
        HashSet<ViaSubCommand> cmds = new HashSet<ViaSubCommand>();
        for (ViaSubCommand sub : this.commandMap.values()) {
            if (!this.hasPermission(sender, sub.permission())) continue;
            cmds.add(sub);
        }
        return cmds;
    }

    private boolean hasPermission(ViaCommandSender sender, String permission) {
        return permission == null || sender.hasPermission("viaversion.admin") || sender.hasPermission(permission);
    }

    private static /* synthetic */ String jvmdowngrader$concat$registerSubCommand$1(String string) {
        return string + " is not a valid sub-command name.";
    }

    private static /* synthetic */ String jvmdowngrader$concat$registerSubCommand$2(String string) {
        return "ViaSubCommand " + string + " does already exists!";
    }

    private static /* synthetic */ String jvmdowngrader$concat$onCommand$1(String string) {
        return "Usage: /viaversion " + string;
    }

    private static /* synthetic */ String jvmdowngrader$concat$showHelp$1(String string) {
        return "&aViaVersion &c" + string;
    }
}

