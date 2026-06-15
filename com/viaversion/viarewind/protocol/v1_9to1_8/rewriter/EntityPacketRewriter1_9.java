/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viarewind.protocol.v1_9to1_8.rewriter;

import com.viaversion.viarewind.api.minecraft.math.RelativeMoveUtil;
import com.viaversion.viarewind.api.rewriter.VREntityRewriter;
import com.viaversion.viarewind.protocol.v1_9to1_8.Protocol1_9To1_8;
import com.viaversion.viarewind.protocol.v1_9to1_8.data.EntityDataIndex1_8;
import com.viaversion.viarewind.protocol.v1_9to1_8.storage.CooldownStorage;
import com.viaversion.viarewind.protocol.v1_9to1_8.storage.EntityTracker1_9;
import com.viaversion.viarewind.protocol.v1_9to1_8.storage.LevitationStorage;
import com.viaversion.viarewind.protocol.v1_9to1_8.storage.PlayerPositionTracker;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.minecraft.EulerAngle;
import com.viaversion.viaversion.api.minecraft.Vector;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_9;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_8;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.libs.fastutil.ints.IntArrayList;
import com.viaversion.viaversion.libs.fastutil.ints.IntList;
import com.viaversion.viaversion.protocols.v1_8to1_9.data.EntityDataIndex1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_8;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandlerEvent;
import com.viaversion.viaversion.util.IdAndData;
import com.viaversion.viaversion.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={12.class, 11.class, 10.class, 9.class, 8.class, 7.class, 6.class, 5.class, 4.class, 3.class, 2.class, 1.class})
public class EntityPacketRewriter1_9
extends VREntityRewriter<ClientboundPackets1_9, Protocol1_9To1_8> {
    private static final byte HAND_ACTIVE_BIT = 0;
    private static final byte STATUS_USE_BIT = 4;

    public EntityPacketRewriter1_9(Protocol1_9To1_8 protocol) {
        super(protocol);
    }

    @Override
    protected void registerPackets() {
        this.registerRemoveEntities(ClientboundPackets1_9.REMOVE_ENTITIES);
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.LOGIN, wrapper -> {
            int entityId = wrapper.passthrough(Types.INT);
            wrapper.passthrough(Types.UNSIGNED_BYTE);
            byte dimension = wrapper.passthrough(Types.BYTE);
            this.trackPlayer(wrapper.user(), entityId);
            Object clientWorld = wrapper.user().getClientWorld(Protocol1_9To1_8.class);
            ((ClientWorld)clientWorld).setEnvironment(dimension);
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.SET_ENTITY_DATA, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            if (!this.tracker(wrapper.user()).hasEntity(entityId)) {
                wrapper.cancel();
                return;
            }
            List<EntityData> entityData = wrapper.read(Types.ENTITY_DATA_LIST1_9);
            this.handleEntityData(entityId, entityData, wrapper.user());
            wrapper.write(Types.ENTITY_DATA_LIST1_8, entityData);
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.ADD_ENTITY, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.read(Types.UUID);
                this.map(Types.BYTE);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.BYTE);
                this.map(Types.BYTE);
                this.map(Types.INT);
                this.handler(EntityPacketRewriter1_9.this.getObjectTrackerHandler());
                this.handler(EntityPacketRewriter1_9.this.getObjectRewriter(EntityTypes1_9.ObjectType::findById));
                this.handler(wrapper -> {
                    int data;
                    int entityId = wrapper.get(Types.VAR_INT, 0);
                    byte entityType = wrapper.get(Types.BYTE, 0);
                    EntityTypes1_9.EntityType type = EntityTypes1_9.ObjectType.getEntityType(entityType, data = wrapper.get(Types.INT, 3).intValue());
                    if (type == null || type == EntityTypes1_9.EntityType.AREA_EFFECT_CLOUD || type == EntityTypes1_9.EntityType.SPECTRAL_ARROW || type == EntityTypes1_9.EntityType.DRAGON_FIREBALL) {
                        wrapper.cancel();
                        return;
                    }
                    if (type.is(EntityTypes1_9.EntityType.BOAT)) {
                        byte yaw = wrapper.get(Types.BYTE, 1);
                        yaw = (byte)(yaw - 64);
                        wrapper.set(Types.BYTE, 1, yaw);
                        int y = wrapper.get(Types.INT, 1);
                        wrapper.set(Types.INT, 1, y += 6);
                    }
                    if (type.isOrHasParent(EntityTypes1_9.EntityType.ARROW) && data != 0) {
                        wrapper.set(Types.INT, 3, --data);
                    }
                    if (type.is(EntityTypes1_9.EntityType.FALLING_BLOCK)) {
                        int blockId = data & 0xFFF;
                        int blockData = data >> 12 & 0xF;
                        IdAndData replace = ((Protocol1_9To1_8)EntityPacketRewriter1_9.this.protocol).getItemRewriter().handleBlock(blockId, blockData);
                        if (replace != null) {
                            wrapper.set(Types.INT, 3, replace.getId() | replace.getData() << 12);
                        }
                    }
                    if (data > 0) {
                        wrapper.passthrough(Types.SHORT);
                        wrapper.passthrough(Types.SHORT);
                        wrapper.passthrough(Types.SHORT);
                    } else {
                        short velocityX = wrapper.read(Types.SHORT);
                        short velocityY = wrapper.read(Types.SHORT);
                        short velocityZ = wrapper.read(Types.SHORT);
                        PacketWrapper setEntityMotion = PacketWrapper.create(ClientboundPackets1_8.SET_ENTITY_MOTION, wrapper.user());
                        setEntityMotion.write(Types.VAR_INT, entityId);
                        setEntityMotion.write(Types.SHORT, velocityX);
                        setEntityMotion.write(Types.SHORT, velocityY);
                        setEntityMotion.write(Types.SHORT, velocityZ);
                        setEntityMotion.scheduleSend(Protocol1_9To1_8.class);
                    }
                });
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.ADD_EXPERIENCE_ORB, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.SHORT);
                this.handler(wrapper -> {
                    int entityId = wrapper.get(Types.VAR_INT, 0);
                    wrapper.user().getEntityTracker(Protocol1_9To1_8.class).addEntity(entityId, EntityTypes1_9.EntityType.EXPERIENCE_ORB);
                });
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.ADD_GLOBAL_ENTITY, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.map(Types.BYTE);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.handler(wrapper -> {
                    int entityId = wrapper.get(Types.VAR_INT, 0);
                    wrapper.user().getEntityTracker(Protocol1_9To1_8.class).addEntity(entityId, EntityTypes1_9.EntityType.LIGHTNING_BOLT);
                });
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.ADD_MOB, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.read(Types.UUID);
                this.map(Types.UNSIGNED_BYTE);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.BYTE);
                this.map(Types.BYTE);
                this.map(Types.BYTE);
                this.map(Types.SHORT);
                this.map(Types.SHORT);
                this.map(Types.SHORT);
                this.map(Types.ENTITY_DATA_LIST1_9, Types.ENTITY_DATA_LIST1_8);
                this.handler(EntityPacketRewriter1_9.this.getTrackerHandler(Types.UNSIGNED_BYTE, 0));
                this.handler(EntityPacketRewriter1_9.this.getMobSpawnRewriter(Types.ENTITY_DATA_LIST1_8));
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.ADD_PAINTING, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.read(Types.UUID);
                this.map(Types.STRING);
                this.map(Types.BLOCK_POSITION1_8);
                this.map(Types.BYTE, Types.UNSIGNED_BYTE);
                this.handler(wrapper -> {
                    int entityId = wrapper.get(Types.VAR_INT, 0);
                    wrapper.user().getEntityTracker(Protocol1_9To1_8.class).addEntity(entityId, EntityTypes1_9.EntityType.PAINTING);
                });
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.ADD_PLAYER, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.map(Types.UUID);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.BYTE);
                this.map(Types.BYTE);
                this.create(Types.SHORT, (short)0);
                this.map(Types.ENTITY_DATA_LIST1_9, Types.ENTITY_DATA_LIST1_8);
                this.handler(EntityPacketRewriter1_9.this.getTrackerAndDataHandler(Types.ENTITY_DATA_LIST1_8, EntityTypes1_9.EntityType.PLAYER));
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.ENTITY_EVENT, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.INT);
                this.handler(wrapper -> {
                    byte status = wrapper.read(Types.BYTE);
                    if (status > 23) {
                        wrapper.cancel();
                        return;
                    }
                    wrapper.write(Types.BYTE, status);
                });
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.MOVE_ENTITY_POS, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            short deltaX = wrapper.read(Types.SHORT);
            short deltaY = wrapper.read(Types.SHORT);
            short deltaZ = wrapper.read(Types.SHORT);
            Vector[] moves = RelativeMoveUtil.calculateRelativeMoves(wrapper.user(), entityId, deltaX, deltaY, deltaZ);
            wrapper.write(Types.BYTE, (byte)moves[0].blockX());
            wrapper.write(Types.BYTE, (byte)moves[0].blockY());
            wrapper.write(Types.BYTE, (byte)moves[0].blockZ());
            boolean onGround = wrapper.passthrough(Types.BOOLEAN);
            if (moves.length > 1) {
                PacketWrapper secondPacket = PacketWrapper.create(ClientboundPackets1_8.MOVE_ENTITY_POS, wrapper.user());
                secondPacket.write(Types.VAR_INT, entityId);
                secondPacket.write(Types.BYTE, (byte)moves[1].blockX());
                secondPacket.write(Types.BYTE, (byte)moves[1].blockY());
                secondPacket.write(Types.BYTE, (byte)moves[1].blockZ());
                secondPacket.write(Types.BOOLEAN, onGround);
                secondPacket.scheduleSend(Protocol1_9To1_8.class);
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.MOVE_ENTITY_POS_ROT, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            short deltaX = wrapper.read(Types.SHORT);
            short deltaY = wrapper.read(Types.SHORT);
            short deltaZ = wrapper.read(Types.SHORT);
            Vector[] moves = RelativeMoveUtil.calculateRelativeMoves(wrapper.user(), entityId, deltaX, deltaY, deltaZ);
            wrapper.write(Types.BYTE, (byte)moves[0].blockX());
            wrapper.write(Types.BYTE, (byte)moves[0].blockY());
            wrapper.write(Types.BYTE, (byte)moves[0].blockZ());
            byte yaw = wrapper.passthrough(Types.BYTE);
            byte pitch = wrapper.passthrough(Types.BYTE);
            boolean onGround = wrapper.passthrough(Types.BOOLEAN);
            EntityType type = wrapper.user().getEntityTracker(Protocol1_9To1_8.class).entityType(entityId);
            if (type == EntityTypes1_9.EntityType.BOAT) {
                yaw = (byte)(yaw - 64);
                wrapper.set(Types.BYTE, 3, yaw);
            }
            if (moves.length > 1) {
                PacketWrapper secondPacket = PacketWrapper.create(ClientboundPackets1_8.MOVE_ENTITY_POS_ROT, wrapper.user());
                secondPacket.write(Types.VAR_INT, entityId);
                secondPacket.write(Types.BYTE, (byte)moves[1].blockX());
                secondPacket.write(Types.BYTE, (byte)moves[1].blockY());
                secondPacket.write(Types.BYTE, (byte)moves[1].blockZ());
                secondPacket.write(Types.BYTE, yaw);
                secondPacket.write(Types.BYTE, pitch);
                secondPacket.write(Types.BOOLEAN, onGround);
                secondPacket.scheduleSend(Protocol1_9To1_8.class);
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.MOVE_ENTITY_ROT, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            EntityType type = wrapper.user().getEntityTracker(Protocol1_9To1_8.class).entityType(entityId);
            if (type == EntityTypes1_9.EntityType.BOAT) {
                byte yaw = wrapper.read(Types.BYTE);
                yaw = (byte)(yaw - 64);
                wrapper.write(Types.BYTE, yaw);
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.MOVE_VEHICLE, ClientboundPackets1_8.TELEPORT_ENTITY, (PacketHandler)new PacketHandlers(){

            @Override
            public void register() {
                this.handler(wrapper -> {
                    EntityTracker1_9 tracker = (EntityTracker1_9)wrapper.user().getEntityTracker(Protocol1_9To1_8.class);
                    Integer vehicle = tracker.getVehicle(tracker.clientEntityId());
                    if (vehicle == null) {
                        wrapper.cancel();
                    } else {
                        wrapper.write(Types.VAR_INT, vehicle);
                    }
                });
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.FLOAT, Protocol1_9To1_8.DEGREES_TO_ANGLE);
                this.map(Types.FLOAT, Protocol1_9To1_8.DEGREES_TO_ANGLE);
                this.handler(wrapper -> {
                    if (wrapper.isCancelled()) {
                        return;
                    }
                    PlayerPositionTracker storage = wrapper.user().get(PlayerPositionTracker.class);
                    double x = (double)wrapper.get(Types.INT, 0).intValue() / 32.0;
                    double y = (double)wrapper.get(Types.INT, 1).intValue() / 32.0;
                    double z = (double)wrapper.get(Types.INT, 2).intValue() / 32.0;
                    storage.setPos(x, y, z);
                });
                this.create(Types.BOOLEAN, true);
                this.handler(wrapper -> {
                    if (wrapper.isCancelled()) {
                        return;
                    }
                    int entityId = wrapper.get(Types.VAR_INT, 0);
                    EntityType type = wrapper.user().getEntityTracker(Protocol1_9To1_8.class).entityType(entityId);
                    if (type == EntityTypes1_9.EntityType.BOAT) {
                        byte yaw = wrapper.get(Types.BYTE, 0);
                        yaw = (byte)(yaw - 64);
                        wrapper.set(Types.BYTE, 0, yaw);
                        int y = wrapper.get(Types.INT, 1);
                        wrapper.set(Types.INT, 1, y += 6);
                    }
                });
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.REMOVE_MOB_EFFECT, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            byte effectId = wrapper.passthrough(Types.BYTE);
            if (effectId > 23) {
                wrapper.cancel();
            }
            EntityTracker1_9 tracker = (EntityTracker1_9)wrapper.user().getEntityTracker(Protocol1_9To1_8.class);
            if (effectId == 25 && entityId == tracker.clientEntityId()) {
                wrapper.user().get(LevitationStorage.class).setActive(false);
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.SET_ENTITY_LINK, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.INT);
                this.map(Types.INT);
                this.create(Types.BOOLEAN, true);
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.SET_EQUIPPED_ITEM, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.handler(wrapper -> {
                    int slot = wrapper.read(Types.VAR_INT);
                    if (slot == 1) {
                        wrapper.cancel();
                    } else if (slot > 1) {
                        --slot;
                    }
                    wrapper.write(Types.SHORT, (short)slot);
                });
                this.map(Types.ITEM1_8);
                this.handler(wrapper -> ((Protocol1_9To1_8)EntityPacketRewriter1_9.this.protocol).getItemRewriter().handleItemToClient(wrapper.user(), wrapper.get(Types.ITEM1_8, 0)));
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.SET_PASSENGERS, null, wrapper -> {
            wrapper.cancel();
            EntityTracker1_9 tracker = (EntityTracker1_9)wrapper.user().getEntityTracker(Protocol1_9To1_8.class);
            int vehicle = wrapper.read(Types.VAR_INT);
            IntList oldPassengers = tracker.getPassengers(vehicle);
            IntArrayList passengers = new IntArrayList(wrapper.read(Types.VAR_INT_ARRAY_PRIMITIVE));
            tracker.setPassengers(vehicle, passengers);
            if (!oldPassengers.isEmpty()) {
                for (Integer passenger : oldPassengers) {
                    PacketWrapper detach = PacketWrapper.create(ClientboundPackets1_8.SET_ENTITY_LINK, wrapper.user());
                    detach.write(Types.INT, passenger);
                    detach.write(Types.INT, -1);
                    detach.write(Types.BOOLEAN, false);
                    detach.scheduleSend(Protocol1_9To1_8.class);
                }
            }
            for (int i2 = 0; i2 < passengers.size(); ++i2) {
                int attachedEntityId = passengers.getInt(i2);
                int holdingEntityId = i2 == 0 ? vehicle : passengers.getInt(i2 - 1);
                PacketWrapper attach = PacketWrapper.create(ClientboundPackets1_8.SET_ENTITY_LINK, wrapper.user());
                attach.write(Types.INT, attachedEntityId);
                attach.write(Types.INT, holdingEntityId);
                attach.write(Types.BOOLEAN, false);
                attach.scheduleSend(Protocol1_9To1_8.class);
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.TELEPORT_ENTITY, new PacketHandlers(){

            @Override
            public void register() {
                this.map(Types.VAR_INT);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.DOUBLE, Protocol1_9To1_8.DOUBLE_TO_INT_TIMES_32);
                this.map(Types.BYTE);
                this.map(Types.BYTE);
                this.map(Types.BOOLEAN);
                this.handler(wrapper -> {
                    int entityId = wrapper.get(Types.VAR_INT, 0);
                    EntityTracker1_9 tracker = (EntityTracker1_9)wrapper.user().getEntityTracker(Protocol1_9To1_8.class);
                    if (tracker.entityType(entityId) == EntityTypes1_9.EntityType.BOAT) {
                        byte yaw = wrapper.get(Types.BYTE, 0);
                        yaw = (byte)(yaw - 64);
                        wrapper.set(Types.BYTE, 0, yaw);
                        int y = wrapper.get(Types.INT, 1);
                        wrapper.set(Types.INT, 1, y += 6);
                    }
                    tracker.resetEntityOffset(entityId);
                });
            }
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.UPDATE_ATTRIBUTES, wrapper -> {
            EntityTracker1_9 tracker;
            int entityId = wrapper.passthrough(Types.VAR_INT);
            boolean player = entityId == (tracker = (EntityTracker1_9)wrapper.user().getEntityTracker(Protocol1_9To1_8.class)).clientEntityId();
            int removed = 0;
            int size = wrapper.passthrough(Types.INT);
            for (int i2 = 0; i2 < size; ++i2) {
                String key = wrapper.read(Types.STRING);
                double value = wrapper.read(Types.DOUBLE);
                int modifierSize = wrapper.read(Types.VAR_INT);
                boolean valid = ((Protocol1_9To1_8)this.protocol).getItemRewriter().VALID_ATTRIBUTES.contains(key);
                if (valid) {
                    wrapper.write(Types.STRING, key);
                    wrapper.write(Types.DOUBLE, value);
                    wrapper.write(Types.VAR_INT, modifierSize);
                }
                ArrayList<Pair<Byte, Double>> modifiers = new ArrayList<Pair<Byte, Double>>();
                for (int j = 0; j < modifierSize; ++j) {
                    UUID modifierId = wrapper.read(Types.UUID);
                    double amount = wrapper.read(Types.DOUBLE);
                    byte operation = wrapper.read(Types.BYTE);
                    if (valid) {
                        wrapper.write(Types.UUID, modifierId);
                        wrapper.write(Types.DOUBLE, amount);
                        wrapper.write(Types.BYTE, operation);
                    }
                    modifiers.add(new Pair<Byte, Double>(operation, amount));
                }
                if (valid) continue;
                if (player && key.equals("generic.attackSpeed")) {
                    wrapper.user().get(CooldownStorage.class).setAttackSpeed(value, modifiers);
                }
                ++removed;
            }
            wrapper.set(Types.INT, 0, size - removed);
        });
        ((Protocol1_9To1_8)this.protocol).registerClientbound(ClientboundPackets1_9.UPDATE_MOB_EFFECT, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            byte effectId = wrapper.passthrough(Types.BYTE);
            byte amplifier = wrapper.passthrough(Types.BYTE);
            if (effectId > 23) {
                wrapper.cancel();
            }
            EntityTracker1_9 tracker = (EntityTracker1_9)wrapper.user().getEntityTracker(Protocol1_9To1_8.class);
            if (effectId == 25 && entityId == tracker.clientEntityId()) {
                LevitationStorage levitation = wrapper.user().get(LevitationStorage.class);
                levitation.setActive(true);
                levitation.setAmplifier(amplifier);
            }
        });
    }

    @Override
    protected void registerRewrites() {
        this.mapEntityTypeWithData(EntityTypes1_9.EntityType.SHULKER, EntityTypes1_9.EntityType.MAGMA_CUBE).plainName();
        this.mapEntityTypeWithData(EntityTypes1_9.EntityType.SHULKER_BULLET, EntityTypes1_9.EntityType.WITCH).plainName();
        this.filter().handler(this::handleEntityData);
    }

    private void handleEntityData(EntityDataHandlerEvent event2, EntityData entityData) {
        EntityDataIndex1_9 metaIndex;
        EntityTracker1_9 tracker = (EntityTracker1_9)this.tracker(event2.user());
        if (entityData.id() == EntityDataIndex1_9.ENTITY_STATUS.getIndex()) {
            tracker.getStatus().put(event2.entityId(), ((Byte)entityData.value()).byteValue());
        }
        if ((metaIndex = EntityDataIndex1_8.searchIndex(event2.entityType(), entityData.id())) == null) {
            event2.cancel();
            return;
        }
        if (metaIndex.getOldType() == null || metaIndex.getNewType() == null) {
            if (metaIndex == EntityDataIndex1_9.PLAYER_HAND) {
                byte status = (byte)tracker.getStatus().getOrDefault(event2.entityId(), 0);
                status = ((Byte)entityData.value() & 1) != 0 ? (byte)(status | 0x10) : (byte)(status & 0xFFFFFFEF);
                event2.createExtraData(new EntityData(EntityDataIndex1_9.ENTITY_STATUS.getIndex(), EntityDataTypes1_8.BYTE, status));
            }
            event2.cancel();
            return;
        }
        entityData.setId(metaIndex.getIndex());
        entityData.setDataTypeUnsafe(metaIndex.getOldType());
        Object value = entityData.getValue();
        switch (metaIndex.getNewType()) {
            case BYTE: {
                if (metaIndex.getOldType() == EntityDataTypes1_8.BYTE) {
                    entityData.setValue(value);
                }
                if (metaIndex.getOldType() != EntityDataTypes1_8.INT) break;
                entityData.setValue(((Byte)value).intValue());
                break;
            }
            case OPTIONAL_UUID: {
                if (metaIndex.getOldType() != EntityDataTypes1_8.STRING) {
                    event2.cancel();
                    break;
                }
                UUID owner = (UUID)value;
                entityData.setValue(owner != null ? owner.toString() : "");
                break;
            }
            case OPTIONAL_BLOCK_STATE: {
                event2.cancel();
                event2.createExtraData(new EntityData(metaIndex.getIndex(), EntityDataTypes1_8.SHORT, ((Integer)value).shortValue()));
                break;
            }
            case VAR_INT: {
                if (metaIndex.getOldType() == EntityDataTypes1_8.BYTE) {
                    entityData.setValue(((Integer)value).byteValue());
                }
                if (metaIndex.getOldType() == EntityDataTypes1_8.SHORT) {
                    entityData.setValue(((Integer)value).shortValue());
                }
                if (metaIndex.getOldType() != EntityDataTypes1_8.INT) break;
                entityData.setValue(value);
                break;
            }
            case FLOAT: 
            case STRING: 
            case COMPONENT: {
                entityData.setValue(value);
                break;
            }
            case BOOLEAN: {
                boolean bool = (Boolean)value;
                if (metaIndex == EntityDataIndex1_9.ABSTRACT_AGEABLE_AGE) {
                    entityData.setValue((byte)(bool ? -1 : 0));
                    break;
                }
                entityData.setValue((byte)(bool ? 1 : 0));
                break;
            }
            case ITEM: {
                entityData.setValue(((Protocol1_9To1_8)this.protocol).getItemRewriter().handleItemToClient(event2.user(), (Item)value));
                break;
            }
            case BLOCK_POSITION: {
                BlockPosition position = (BlockPosition)value;
                entityData.setValue(position);
                break;
            }
            case ROTATIONS: {
                EulerAngle angle = (EulerAngle)value;
                entityData.setValue(angle);
                break;
            }
            default: {
                event2.cancel();
            }
        }
    }

    @Override
    public EntityTypes1_9.EntityType typeFromId(int type) {
        return EntityTypes1_9.EntityType.findById(type);
    }

    @Override
    public EntityTypes1_9.EntityType objectTypeFromId(int type, int data) {
        return EntityTypes1_9.ObjectType.getEntityType(type, data);
    }
}

