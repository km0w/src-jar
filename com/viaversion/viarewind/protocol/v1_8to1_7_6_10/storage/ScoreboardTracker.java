/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viarewind.protocol.v1_8to1_7_6_10.storage;

import com.viaversion.viarewind.protocol.v1_7_6_10to1_7_2_5.packet.ClientboundPackets1_7_2_5;
import com.viaversion.viarewind.protocol.v1_8to1_7_6_10.Protocol1_8To1_7_6_10;
import com.viaversion.viaversion.api.connection.StoredObject;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={ScoreTeam.class})
public class ScoreboardTracker
extends StoredObject {
    private final HashMap<String, List<String>> teams = new HashMap();
    private final HashSet<String> objectives = new HashSet();
    private final HashMap<String, ScoreTeam> scoreTeams = new HashMap();
    private final HashMap<String, Byte> teamColors = new HashMap();
    private final HashSet<String> scoreTeamNames = new HashSet();
    private final HashMap<Byte, String> colorDependentSidebar = new HashMap();
    private String colorIndependentSidebar;

    public ScoreboardTracker(UserConnection user) {
        super(user);
    }

    public void addPlayerToTeam(String player, String team) {
        this.teams.computeIfAbsent(team, key -> new ArrayList()).add(player);
    }

    public void setTeamColor(String team, Byte color) {
        this.teamColors.put(team, color);
    }

    public Optional<Byte> getTeamColor(String team) {
        return Optional.ofNullable(this.teamColors.get(team));
    }

    public void addTeam(String team) {
        this.teams.computeIfAbsent(team, key -> new ArrayList());
    }

    public void removeTeam(String team) {
        this.teams.remove(team);
        this.scoreTeams.remove(team);
        this.teamColors.remove(team);
    }

    public boolean teamExists(String team) {
        return this.teams.containsKey(team);
    }

    public void removePlayerFromTeam(String player, String team) {
        List<String> teamPlayers = this.teams.get(team);
        if (teamPlayers != null) {
            teamPlayers.remove(player);
        }
    }

    public boolean isPlayerInTeam(String player, String team) {
        List<String> teamPlayers = this.teams.get(team);
        return teamPlayers != null && teamPlayers.contains(player);
    }

    public boolean isPlayerInTeam(String player) {
        for (List<String> teamPlayers : this.teams.values()) {
            if (!teamPlayers.contains(player)) continue;
            return true;
        }
        return false;
    }

    public Optional<Byte> getPlayerTeamColor(String player) {
        Optional<String> team = this.getTeam(player);
        return team.isPresent() ? this.getTeamColor(team.get()) : Optional.empty();
    }

    public Optional<String> getTeam(String player) {
        for (Map.Entry<String, List<String>> entry : this.teams.entrySet()) {
            if (!entry.getValue().contains(player)) continue;
            return Optional.of(entry.getKey());
        }
        return Optional.empty();
    }

    public void addObjective(String name) {
        this.objectives.add(name);
    }

    public void removeObjective(String name) {
        this.objectives.remove(name);
        this.colorDependentSidebar.values().remove(name);
        if (name.equals(this.colorIndependentSidebar)) {
            this.colorIndependentSidebar = null;
        }
    }

    public boolean objectiveExists(String name) {
        return this.objectives.contains(name);
    }

    public String sendTeamForScore(String score) {
        if (score.length() <= 16) {
            return score;
        }
        if (this.scoreTeams.containsKey(score)) {
            return this.scoreTeams.get(score).jvmdowngrader$nest$com_viaversion_viarewind_protocol_v1_8to1_7_6_10_storage_ScoreboardTracker$ScoreTeam$get$name();
        }
        int l = 16;
        int i2 = Math.min(16, score.length() - 16);
        String name = score.substring(i2, i2 + l);
        while (this.scoreTeamNames.contains(name) || this.teams.containsKey(name)) {
            --i2;
            while (score.length() - l - i2 > 16) {
                if (--l < 1) {
                    return score;
                }
                i2 = Math.min(16, score.length() - l);
            }
            name = score.substring(i2, i2 + l);
        }
        String prefix = score.substring(0, i2);
        String suffix = i2 + l >= score.length() ? "" : score.substring(i2 + l);
        ScoreTeam scoreTeam = new ScoreTeam(name, prefix, suffix);
        this.scoreTeams.put(score, scoreTeam);
        this.scoreTeamNames.add(name);
        PacketWrapper teamPacket = PacketWrapper.create(ClientboundPackets1_7_2_5.SET_PLAYER_TEAM, this.getUser());
        teamPacket.write(Types.STRING, name);
        teamPacket.write(Types.BYTE, (byte)0);
        teamPacket.write(Types.STRING, "ViaRewind");
        teamPacket.write(Types.STRING, prefix);
        teamPacket.write(Types.STRING, suffix);
        teamPacket.write(Types.BYTE, (byte)0);
        teamPacket.write(Types.SHORT, (short)1);
        teamPacket.write(Types.STRING, name);
        teamPacket.send(Protocol1_8To1_7_6_10.class);
        return name;
    }

    public String removeTeamForScore(String score) {
        ScoreTeam scoreTeam = this.scoreTeams.remove(score);
        if (scoreTeam == null) {
            return score;
        }
        this.scoreTeamNames.remove(scoreTeam.jvmdowngrader$nest$com_viaversion_viarewind_protocol_v1_8to1_7_6_10_storage_ScoreboardTracker$ScoreTeam$get$name());
        PacketWrapper teamPacket = PacketWrapper.create(ClientboundPackets1_7_2_5.SET_PLAYER_TEAM, this.getUser());
        teamPacket.write(Types.STRING, scoreTeam.jvmdowngrader$nest$com_viaversion_viarewind_protocol_v1_8to1_7_6_10_storage_ScoreboardTracker$ScoreTeam$get$name());
        teamPacket.write(Types.BYTE, (byte)1);
        teamPacket.send(Protocol1_8To1_7_6_10.class);
        return scoreTeam.jvmdowngrader$nest$com_viaversion_viarewind_protocol_v1_8to1_7_6_10_storage_ScoreboardTracker$ScoreTeam$get$name();
    }

    public String getColorIndependentSidebar() {
        return this.colorIndependentSidebar;
    }

    public void setColorIndependentSidebar(String colorIndependentSidebar) {
        this.colorIndependentSidebar = colorIndependentSidebar;
    }

    public HashMap<Byte, String> getColorDependentSidebar() {
        return this.colorDependentSidebar;
    }

    @NestHost(value=ScoreboardTracker.class)
    private static class ScoreTeam {
        private final String prefix;
        private final String suffix;
        private final String name;

        public ScoreTeam(String name, String prefix, String suffix) {
            this.prefix = prefix;
            this.suffix = suffix;
            this.name = name;
        }

        public /* synthetic */ String jvmdowngrader$nest$com_viaversion_viarewind_protocol_v1_8to1_7_6_10_storage_ScoreboardTracker$ScoreTeam$get$name() {
            return this.name;
        }

        public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viarewind_protocol_v1_8to1_7_6_10_storage_ScoreboardTracker$ScoreTeam$set$name(String string) {
            this.name = string;
        }
    }
}

