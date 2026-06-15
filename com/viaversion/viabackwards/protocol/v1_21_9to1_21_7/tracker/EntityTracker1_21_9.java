/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.tracker;

import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.Protocol1_21_9To1_21_7;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.storage.MannequinData;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.entity.StoredEntityData;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ClientboundPackets1_21_6;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class EntityTracker1_21_9
extends EntityTrackerBase {
    public EntityTracker1_21_9(UserConnection connection, @Nullable EntityType playerType) {
        super(connection, playerType);
    }

    @Override
    public void removeEntity(int id) {
        this.sendRemovePacket(id);
        super.removeEntity(id);
    }

    public void sendRemovePacket(int id) {
        MannequinData trackedEntityId;
        StoredEntityData entityData = this.entityDataIfPresent(id);
        if (entityData != null && (trackedEntityId = entityData.get(MannequinData.class)) != null) {
            PacketWrapper playerInfoRemove = PacketWrapper.create(ClientboundPackets1_21_6.PLAYER_INFO_REMOVE, this.user());
            playerInfoRemove.write(Types.UUID_ARRAY, new UUID[]{trackedEntityId.uuid()});
            playerInfoRemove.send(Protocol1_21_9To1_21_7.class);
            PacketWrapper removePlayerTeam = PacketWrapper.create(ClientboundPackets1_21_6.SET_PLAYER_TEAM, this.user());
            removePlayerTeam.write(Types.STRING, trackedEntityId.name());
            removePlayerTeam.write(Types.BYTE, (byte)1);
            removePlayerTeam.send(Protocol1_21_9To1_21_7.class);
        }
    }
}

