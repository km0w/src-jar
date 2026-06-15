/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viabackwards.api.rewriters.EntityRewriter;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.Protocol1_21_9To1_21_7;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.storage.MannequinData;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.storage.PlayerRotationStorage;
import com.viaversion.viabackwards.protocol.v1_21_9to1_21_7.tracker.EntityTracker1_21_9;
import com.viaversion.viabackwards.utils.VelocityUtil;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.entity.TrackedEntity;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.minecraft.GameProfile;
import com.viaversion.viaversion.api.minecraft.GlobalBlockPosition;
import com.viaversion.viaversion.api.minecraft.ResolvableProfile;
import com.viaversion.viaversion.api.minecraft.Vector3d;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_6;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_9;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_5;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_9;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.api.type.types.version.VersionedTypes;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ClientboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ServerboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.BundleStateTracker;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandler;
import com.viaversion.viaversion.util.Copyable;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class EntityPacketRewriter1_21_9
extends EntityRewriter<ClientboundPacket1_21_9, Protocol1_21_9To1_21_7> {
    public EntityPacketRewriter1_21_9(Protocol1_21_9To1_21_7 protocol) {
        super(protocol, ((EntityDataTypes1_21_9)VersionedTypes.V1_21_9.entityDataTypes).optionalComponentType, ((EntityDataTypes1_21_9)VersionedTypes.V1_21_9.entityDataTypes).booleanType);
    }

    @Override
    public void registerPackets() {
        this.registerSetEntityData(ClientboundPackets1_21_9.SET_ENTITY_DATA);
        this.registerRemoveEntities(ClientboundPackets1_21_9.REMOVE_ENTITIES);
        this.registerPlayerAbilities(ClientboundPackets1_21_9.PLAYER_ABILITIES);
        this.registerGameEvent(ClientboundPackets1_21_9.GAME_EVENT);
        this.registerLogin1_20_5(ClientboundPackets1_21_9.LOGIN);
        this.registerRespawn1_20_5(ClientboundPackets1_21_9.RESPAWN);
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.ADD_ENTITY, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            UUID uuid = wrapper.passthrough(Types.UUID);
            int entityTypeId = wrapper.passthrough(Types.VAR_INT);
            double x = wrapper.passthrough(Types.DOUBLE);
            double y = wrapper.passthrough(Types.DOUBLE);
            double z = wrapper.passthrough(Types.DOUBLE);
            Vector3d movement = wrapper.read(Types.MOVEMENT_VECTOR);
            byte pitch = wrapper.passthrough(Types.BYTE);
            byte yaw = wrapper.passthrough(Types.BYTE);
            byte headYaw = wrapper.passthrough(Types.BYTE);
            int data = wrapper.passthrough(Types.VAR_INT);
            EntityType entityType = this.trackAndRewrite(wrapper, entityTypeId, entityId);
            if (((Protocol1_21_9To1_21_7)this.protocol).getMappingData() != null && entityType == EntityTypes1_21_9.FALLING_BLOCK) {
                int mappedBlockStateId = ((Protocol1_21_9To1_21_7)this.protocol).getMappingData().getNewBlockStateId(data);
                wrapper.set(Types.VAR_INT, 2, mappedBlockStateId);
            }
            this.writeMovementShorts(wrapper, movement);
            if (EntityTypes1_21_9.getTypeFromId(entityTypeId) == EntityTypes1_21_9.MANNEQUIN) {
                String name = this.randomHackyEmptyName();
                MannequinData mannequinData = new MannequinData(uuid, name);
                TrackedEntity trackedEntity = this.tracker(wrapper.user()).entity(entityId);
                trackedEntity.data().put(mannequinData);
                this.sendInitialPlayerInfoUpdate(wrapper.user(), mannequinData, new GameProfile.Property[0]);
                mannequinData.setPosition(x, y, z);
                mannequinData.setRotation(yaw, pitch);
                mannequinData.setHeadYaw(headYaw);
            }
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.TELEPORT_ENTITY, this::trackMannequinTeleport);
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.ENTITY_POSITION_SYNC, this::trackMannequinTeleport);
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.MOVE_ENTITY_POS, wrapper -> this.storeMovementMannequinData(wrapper, true, false));
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.MOVE_ENTITY_POS_ROT, wrapper -> this.storeMovementMannequinData(wrapper, true, true));
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.MOVE_ENTITY_ROT, wrapper -> this.storeMovementMannequinData(wrapper, false, true));
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.ROTATE_HEAD, wrapper -> {
            MannequinData data;
            int vehicleId = wrapper.passthrough(Types.VAR_INT);
            byte headRotation = wrapper.passthrough(Types.BYTE);
            EntityTracker1_21_9 tracker = (EntityTracker1_21_9)this.tracker(wrapper.user());
            TrackedEntity trackedEntity = tracker.entity(vehicleId);
            if (trackedEntity != null && trackedEntity.hasData() && (data = trackedEntity.data().get(MannequinData.class)) != null) {
                data.setHeadYaw(headRotation);
            }
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.SET_PASSENGERS, wrapper -> {
            MannequinData data;
            int vehicleId = wrapper.passthrough(Types.VAR_INT);
            int[] passengerIds = wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE);
            EntityTracker1_21_9 tracker = (EntityTracker1_21_9)this.tracker(wrapper.user());
            TrackedEntity trackedEntity = tracker.entity(vehicleId);
            if (trackedEntity != null && trackedEntity.hasData() && (data = trackedEntity.data().get(MannequinData.class)) != null) {
                data.setPassengers(passengerIds);
            }
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.SET_EQUIPMENT, wrapper -> {
            byte slot;
            int entityId = wrapper.passthrough(Types.VAR_INT);
            TrackedEntity trackedEntity = this.tracker(wrapper.user()).entity(entityId);
            MannequinData mannequinData = trackedEntity != null && trackedEntity.hasData() ? trackedEntity.data().get(MannequinData.class) : null;
            do {
                slot = wrapper.passthrough(Types.BYTE);
                Item item = ((Protocol1_21_9To1_21_7)this.protocol).getItemRewriter().handleItemToClient(wrapper.user(), wrapper.read(((Protocol1_21_9To1_21_7)this.protocol).getItemRewriter().itemType()));
                wrapper.write(((Protocol1_21_9To1_21_7)this.protocol).getItemRewriter().mappedItemType(), item);
                if (mannequinData == null) continue;
                mannequinData.setEquipment((byte)(slot & 0x7F), item);
            } while (slot < 0);
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.SET_ENTITY_MOTION, wrapper -> {
            wrapper.passthrough(Types.VAR_INT);
            this.writeMovementShorts(wrapper, wrapper.read(Types.MOVEMENT_VECTOR));
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.PLAYER_ROTATION, wrapper -> {
            PlayerRotationStorage storage = wrapper.user().get(PlayerRotationStorage.class);
            float yRot = wrapper.read(Types.FLOAT).floatValue();
            if (wrapper.read(Types.BOOLEAN).booleanValue()) {
                yRot = storage.yaw() + yRot;
            }
            float xRot = wrapper.read(Types.FLOAT).floatValue();
            if (wrapper.read(Types.BOOLEAN).booleanValue()) {
                xRot = storage.pitch() + xRot;
            }
            wrapper.write(Types.FLOAT, Float.valueOf(yRot));
            wrapper.write(Types.FLOAT, Float.valueOf(xRot));
            storage.setRotation(yRot, xRot);
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerClientbound(ClientboundPackets1_21_9.SET_DEFAULT_SPAWN_POSITION, wrapper -> {
            GlobalBlockPosition pos = wrapper.read(Types.GLOBAL_POSITION);
            wrapper.write(Types.BLOCK_POSITION1_14, new BlockPosition(pos.x(), pos.y(), pos.z()));
            wrapper.passthrough(Types.FLOAT);
            wrapper.read(Types.FLOAT);
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerServerbound(ServerboundPackets1_21_6.MOVE_PLAYER_POS_ROT, wrapper -> {
            wrapper.passthrough(Types.DOUBLE);
            wrapper.passthrough(Types.DOUBLE);
            wrapper.passthrough(Types.DOUBLE);
            this.storePlayerRotation(wrapper);
        });
        ((Protocol1_21_9To1_21_7)this.protocol).registerServerbound(ServerboundPackets1_21_6.MOVE_PLAYER_ROT, this::storePlayerRotation);
    }

    private void trackMannequinTeleport(PacketWrapper wrapper) {
        int entityId = wrapper.passthrough(Types.VAR_INT);
        EntityTracker1_21_9 tracker = (EntityTracker1_21_9)this.tracker(wrapper.user());
        TrackedEntity trackedEntity = tracker.entity(entityId);
        if (trackedEntity == null || !trackedEntity.hasData()) {
            return;
        }
        MannequinData mannequinData = trackedEntity.data().get(MannequinData.class);
        if (mannequinData == null) {
            return;
        }
        double x = wrapper.passthrough(Types.DOUBLE);
        double y = wrapper.passthrough(Types.DOUBLE);
        double z = wrapper.passthrough(Types.DOUBLE);
        wrapper.passthrough(Types.DOUBLE);
        wrapper.passthrough(Types.DOUBLE);
        wrapper.passthrough(Types.DOUBLE);
        byte yaw = (byte)Math.floor(wrapper.passthrough(Types.FLOAT).floatValue() * 256.0f / 360.0f);
        byte pitch = (byte)Math.floor(wrapper.passthrough(Types.FLOAT).floatValue() * 256.0f / 360.0f);
        mannequinData.setPosition(x, y, z);
        mannequinData.setRotation(yaw, pitch);
    }

    private void storeMovementMannequinData(PacketWrapper wrapper, boolean position, boolean rotation) {
        int entityId = wrapper.passthrough(Types.VAR_INT);
        TrackedEntity trackedEntity = this.tracker(wrapper.user()).entity(entityId);
        if (trackedEntity == null || !trackedEntity.hasData()) {
            return;
        }
        MannequinData mannequinData = trackedEntity.data().get(MannequinData.class);
        if (mannequinData == null) {
            return;
        }
        if (position) {
            double deltaX = (double)wrapper.passthrough(Types.SHORT).shortValue() / 4096.0;
            double deltaY = (double)wrapper.passthrough(Types.SHORT).shortValue() / 4096.0;
            double deltaZ = (double)wrapper.passthrough(Types.SHORT).shortValue() / 4096.0;
            mannequinData.setPosition(mannequinData.x() + deltaX, mannequinData.y() + deltaY, mannequinData.z() + deltaZ);
        }
        if (rotation) {
            byte yaw = wrapper.passthrough(Types.BYTE);
            byte pitch = wrapper.passthrough(Types.BYTE);
            mannequinData.setRotation(yaw, pitch);
        }
    }

    private void sendInitialPlayerInfoUpdate(UserConnection connection, MannequinData mannequinData, GameProfile.Property[] properties) {
        PacketWrapper playerInfo = PacketWrapper.create(ClientboundPackets1_21_6.PLAYER_INFO_UPDATE, connection);
        BitSet actions = new BitSet(8);
        for (int i2 = 0; i2 < 8; ++i2) {
            actions.set(i2);
        }
        playerInfo.write(Types.PROFILE_ACTIONS_ENUM1_21_4, actions);
        playerInfo.write(Types.VAR_INT, 1);
        playerInfo.write(Types.UUID, mannequinData.uuid());
        playerInfo.write(Types.STRING, mannequinData.name());
        playerInfo.write(Types.PROFILE_PROPERTY_ARRAY, properties);
        playerInfo.write(Types.BOOLEAN, false);
        playerInfo.write(Types.VAR_INT, 0);
        playerInfo.write(Types.BOOLEAN, false);
        playerInfo.write(Types.VAR_INT, 0);
        playerInfo.write(Types.TRUSTED_OPTIONAL_TAG, null);
        playerInfo.write(Types.VAR_INT, 1000);
        playerInfo.write(Types.BOOLEAN, true);
        playerInfo.send(Protocol1_21_9To1_21_7.class);
        this.sendPlayerTeamDisplayName(connection, mannequinData, mannequinData.displayName());
    }

    private void sendPlayerInfoDisplayNameUpdate(UserConnection connection, MannequinData mannequinData, @Nullable Tag displayName) {
        PacketWrapper playerInfo = PacketWrapper.create(ClientboundPackets1_21_6.PLAYER_INFO_UPDATE, connection);
        BitSet actions = new BitSet(8);
        actions.set(5);
        playerInfo.write(Types.PROFILE_ACTIONS_ENUM1_21_4, actions);
        playerInfo.write(Types.VAR_INT, 1);
        playerInfo.write(Types.UUID, mannequinData.uuid());
        playerInfo.write(Types.TRUSTED_OPTIONAL_TAG, displayName);
        playerInfo.send(Protocol1_21_9To1_21_7.class);
        this.sendPlayerTeamDisplayName(connection, mannequinData, displayName);
    }

    private void sendPlayerTeamDisplayName(UserConnection connection, MannequinData mannequinData, Tag displayName) {
        Tag nonNullDisplayName = displayName != null ? displayName : new StringTag("Mannequin");
        PacketWrapper addTeam = PacketWrapper.create(ClientboundPackets1_21_6.SET_PLAYER_TEAM, connection);
        addTeam.write(Types.STRING, mannequinData.name());
        addTeam.write(Types.BYTE, mannequinData.hasTeam() ? (byte)2 : 0);
        addTeam.write(Types.TRUSTED_TAG, nonNullDisplayName);
        addTeam.write(Types.BYTE, (byte)0);
        addTeam.write(Types.VAR_INT, 0);
        addTeam.write(Types.VAR_INT, 0);
        addTeam.write(Types.VAR_INT, 15);
        addTeam.write(Types.TRUSTED_TAG, nonNullDisplayName);
        addTeam.write(Types.TRUSTED_TAG, new StringTag(""));
        if (!mannequinData.hasTeam()) {
            addTeam.write(Types.STRING_ARRAY, new String[]{mannequinData.name()});
            mannequinData.setHasTeam(true);
        }
        addTeam.send(Protocol1_21_9To1_21_7.class);
    }

    private String randomHackyEmptyName() {
        StringBuilder builder = new StringBuilder();
        for (int i2 = 0; i2 < 8; ++i2) {
            int random = ThreadLocalRandom.current().nextInt("0123456789AaBbCcDdEeFfKkLlMmNnOoRrXx".length());
            builder.append('\u00a7').append("0123456789AaBbCcDdEeFfKkLlMmNnOoRrXx".charAt(random));
        }
        return builder.toString();
    }

    private void writeMovementShorts(PacketWrapper wrapper, Vector3d movement) {
        wrapper.write(Types.SHORT, VelocityUtil.toLegacyVelocity(movement.x()));
        wrapper.write(Types.SHORT, VelocityUtil.toLegacyVelocity(movement.y()));
        wrapper.write(Types.SHORT, VelocityUtil.toLegacyVelocity(movement.z()));
    }

    private void storePlayerRotation(PacketWrapper wrapper) {
        float yaw = wrapper.passthrough(Types.FLOAT).floatValue();
        float pitch = wrapper.passthrough(Types.FLOAT).floatValue();
        wrapper.user().get(PlayerRotationStorage.class).setRotation(yaw, pitch);
    }

    @Override
    protected void registerRewrites() {
        EntityDataTypes1_21_5 entityDataTypes = (EntityDataTypes1_21_5)((Types1_20_5)((Protocol1_21_9To1_21_7)this.protocol).mappedTypes()).entityDataTypes();
        this.filter().handler((event2, data) -> {
            int id = data.dataType().typeId();
            if (id == ((EntityDataTypes1_21_9)VersionedTypes.V1_21_9.entityDataTypes).copperGolemState.typeId() || id == ((EntityDataTypes1_21_9)VersionedTypes.V1_21_9.entityDataTypes).weatheringCopperState.typeId()) {
                event2.cancel();
                return;
            }
            if (id == ((EntityDataTypes1_21_9)VersionedTypes.V1_21_9.entityDataTypes).mannequinProfileType.typeId()) {
                if (event2.entityType() == null) {
                    event2.cancel();
                }
                return;
            }
            if (id > ((EntityDataTypes1_21_9)VersionedTypes.V1_21_9.entityDataTypes).armadilloState.typeId()) {
                id -= 2;
            }
            if (id >= entityDataTypes.compoundTagType.typeId()) {
                ++id;
            }
            data.setDataType(entityDataTypes.byId(id));
        });
        this.registerEntityDataTypeHandler1_20_3(entityDataTypes.itemType, entityDataTypes.blockStateType, entityDataTypes.optionalBlockStateType, entityDataTypes.particleType, entityDataTypes.particlesType, entityDataTypes.componentType, entityDataTypes.optionalComponentType);
        EntityDataHandler shoulderDataHandler = (event2, data) -> {
            CompoundTag entityTag = new CompoundTag();
            Integer value = (Integer)data.value();
            if (value != null) {
                entityTag.putInt("id", EntityTypes1_21_6.PARROT.getId());
                entityTag.putInt("Variant", value);
            }
            data.setTypeAndValue(((EntityDataTypes1_21_5)((Types1_20_5)((Protocol1_21_9To1_21_7)this.protocol).mappedTypes()).entityDataTypes).compoundTagType, entityTag);
        };
        this.filter().type(EntityTypes1_21_9.PLAYER).index(19).handler(shoulderDataHandler);
        this.filter().type(EntityTypes1_21_9.PLAYER).index(20).handler(shoulderDataHandler);
        this.filter().type(EntityTypes1_21_9.PLAYER).handler((event2, data) -> {
            if (event2.index() == 15) {
                event2.setIndex(18);
            } else if (event2.index() == 16) {
                event2.setIndex(17);
            } else if (event2.index() == 17 || event2.index() == 18) {
                event2.setIndex(event2.index() - 2);
            }
        });
        this.filter().type(EntityTypes1_21_9.MANNEQUIN).handler((event2, data) -> {
            if (event2.index() == 2) {
                Tag displayName = (Tag)data.value();
                MannequinData mannequinData = event2.trackedEntity().data().get(MannequinData.class);
                mannequinData.setDisplayName(displayName);
                this.sendPlayerInfoDisplayNameUpdate(event2.user(), mannequinData, displayName);
            } else if (event2.index() == 17) {
                boolean isBundling = event2.user().get(BundleStateTracker.class).isBundling();
                if (!isBundling) {
                    PacketWrapper bundleStart = PacketWrapper.create(ClientboundPackets1_21_6.BUNDLE_DELIMITER, event2.user());
                    bundleStart.send(Protocol1_21_9To1_21_7.class);
                }
                ResolvableProfile profile = (ResolvableProfile)data.value();
                MannequinData mannequinData = event2.trackedEntity().data().get(MannequinData.class);
                UUID uuid = mannequinData.uuid();
                PacketWrapper removeEntityPacket = PacketWrapper.create(ClientboundPackets1_21_6.REMOVE_ENTITIES, event2.user());
                removeEntityPacket.write(Types.VAR_INT_ARRAY_PRIMITIVE, new int[]{event2.entityId()});
                removeEntityPacket.send(Protocol1_21_9To1_21_7.class);
                PacketWrapper playerInfoRemove = PacketWrapper.create(ClientboundPackets1_21_6.PLAYER_INFO_REMOVE, event2.user());
                playerInfoRemove.write(Types.UUID_ARRAY, new UUID[]{uuid});
                playerInfoRemove.send(Protocol1_21_9To1_21_7.class);
                this.sendInitialPlayerInfoUpdate(event2.user(), mannequinData, profile.profile().properties());
                PacketWrapper spawnEntityPacket = PacketWrapper.create(ClientboundPackets1_21_6.ADD_ENTITY, event2.user());
                spawnEntityPacket.write(Types.VAR_INT, event2.entityId());
                spawnEntityPacket.write(Types.UUID, mannequinData.uuid());
                spawnEntityPacket.write(Types.VAR_INT, EntityTypes1_21_6.PLAYER.getId());
                spawnEntityPacket.write(Types.DOUBLE, mannequinData.x());
                spawnEntityPacket.write(Types.DOUBLE, mannequinData.y());
                spawnEntityPacket.write(Types.DOUBLE, mannequinData.z());
                spawnEntityPacket.write(Types.BYTE, mannequinData.pitch());
                spawnEntityPacket.write(Types.BYTE, mannequinData.yaw());
                spawnEntityPacket.write(Types.BYTE, mannequinData.headYaw());
                spawnEntityPacket.write(Types.VAR_INT, 0);
                spawnEntityPacket.write(Types.SHORT, (short)0);
                spawnEntityPacket.write(Types.SHORT, (short)0);
                spawnEntityPacket.write(Types.SHORT, (short)0);
                spawnEntityPacket.send(Protocol1_21_9To1_21_7.class);
                PacketWrapper setEntityDataPacket = PacketWrapper.create(ClientboundPackets1_21_6.SET_ENTITY_DATA, event2.user());
                setEntityDataPacket.write(Types.VAR_INT, event2.entityId());
                setEntityDataPacket.write(VersionedTypes.V1_21_6.entityDataList, mannequinData.entityData());
                setEntityDataPacket.send(Protocol1_21_9To1_21_7.class);
                if (mannequinData.passengers() != null) {
                    PacketWrapper setPassengersPacket = PacketWrapper.create(ClientboundPackets1_21_6.SET_PASSENGERS, event2.user());
                    setPassengersPacket.write(Types.VAR_INT, event2.entityId());
                    setPassengersPacket.write(Types.VAR_INT_ARRAY_PRIMITIVE, mannequinData.passengers());
                    setPassengersPacket.send(Protocol1_21_9To1_21_7.class);
                }
                if (!mannequinData.itemMap().isEmpty()) {
                    PacketWrapper equipment = PacketWrapper.create(ClientboundPackets1_21_6.SET_EQUIPMENT, event2.user());
                    equipment.write(Types.VAR_INT, event2.entityId());
                    int i2 = 0;
                    for (Map.Entry<Byte, Item> itemEntry : mannequinData.itemMap().entrySet()) {
                        boolean more = i2 < mannequinData.itemMap().size() - 1;
                        equipment.write(Types.BYTE, more ? (byte)(itemEntry.getKey() | 0xFFFFFF80) : itemEntry.getKey());
                        equipment.write(((Protocol1_21_9To1_21_7)this.protocol).getItemRewriter().mappedItemType(), itemEntry.getValue());
                        ++i2;
                    }
                    equipment.send(Protocol1_21_9To1_21_7.class);
                }
                PacketWrapper setHeadRotation = PacketWrapper.create(ClientboundPackets1_21_6.ROTATE_HEAD, event2.user());
                setHeadRotation.write(Types.VAR_INT, event2.entityId());
                setHeadRotation.write(Types.BYTE, mannequinData.headYaw());
                setHeadRotation.send(Protocol1_21_9To1_21_7.class);
                if (!isBundling) {
                    PacketWrapper bundleStart = PacketWrapper.create(ClientboundPackets1_21_6.BUNDLE_DELIMITER, event2.user());
                    bundleStart.send(Protocol1_21_9To1_21_7.class);
                }
                event2.cancel();
            } else if (event2.index() == 15) {
                event2.setIndex(18);
            } else if (event2.index() == 16) {
                event2.setIndex(17);
            } else if (event2.index() == 18) {
                event2.cancel();
            } else if (event2.index() == 19) {
                event2.cancel();
            }
        });
    }

    @Override
    public void handleEntityData(int entityId, List<EntityData> dataList, UserConnection connection) {
        super.handleEntityData(entityId, dataList, connection);
        EntityTracker1_21_9 tracker = (EntityTracker1_21_9)this.tracker(connection);
        EntityType entityType = tracker.entityType(entityId);
        if (entityType == null || !entityType.isOrHasParent(EntityTypes1_21_9.MANNEQUIN)) {
            return;
        }
        MannequinData mannequinData = tracker.entity(entityId).data().get(MannequinData.class);
        if (mannequinData == null) {
            return;
        }
        List<EntityData> entityData = mannequinData.entityData();
        entityData.removeIf(first2 -> dataList.stream().anyMatch(second2 -> first2.id() == second2.id()));
        for (EntityData data : dataList) {
            Object value = data.value();
            entityData.add(new EntityData(data.id(), data.dataType(), Copyable.copy(value)));
        }
    }

    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
        this.mapEntityTypeWithData(EntityTypes1_21_9.COPPER_GOLEM, EntityTypes1_21_9.FROG).tagName();
        this.mapEntityTypeWithData(EntityTypes1_21_9.MANNEQUIN, EntityTypes1_21_9.PLAYER);
    }

    @Override
    public EntityType typeFromId(int type) {
        return EntityTypes1_21_9.getTypeFromId(type);
    }
}

