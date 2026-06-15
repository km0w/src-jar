/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.protocols.v1_21_7to1_21_9.rewriter;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.minecraft.GlobalBlockPosition;
import com.viaversion.viaversion.api.minecraft.Vector3d;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_9;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_5;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_9;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ClientboundConfigurationPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ClientboundPacket1_21_6;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ClientboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.Protocol1_21_7To1_21_9;
import com.viaversion.viaversion.rewriter.EntityRewriter;
import com.viaversion.viaversion.rewriter.entitydata.EntityDataHandler;
import com.viaversion.viaversion.util.Key;

public final class EntityPacketRewriter1_21_9
extends EntityRewriter<ClientboundPacket1_21_6, Protocol1_21_7To1_21_9> {
    public EntityPacketRewriter1_21_9(Protocol1_21_7To1_21_9 protocol) {
        super(protocol);
    }

    @Override
    public void registerPackets() {
        this.registerSetEntityData(ClientboundPackets1_21_6.SET_ENTITY_DATA);
        this.registerRemoveEntities(ClientboundPackets1_21_6.REMOVE_ENTITIES);
        this.registerPlayerAbilities(ClientboundPackets1_21_6.PLAYER_ABILITIES);
        this.registerGameEvent(ClientboundPackets1_21_6.GAME_EVENT);
        this.registerLogin1_20_5(ClientboundPackets1_21_6.LOGIN);
        this.registerRespawn1_20_5(ClientboundPackets1_21_6.RESPAWN);
        ((Protocol1_21_7To1_21_9)this.protocol).registerClientbound(ClientboundPackets1_21_6.ADD_ENTITY, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            wrapper.passthrough(Types.UUID);
            int entityTypeId = wrapper.passthrough(Types.VAR_INT);
            wrapper.passthrough(Types.DOUBLE);
            wrapper.passthrough(Types.DOUBLE);
            wrapper.passthrough(Types.DOUBLE);
            wrapper.write(Types.MOVEMENT_VECTOR, Vector3d.ZERO);
            wrapper.passthrough(Types.BYTE);
            wrapper.passthrough(Types.BYTE);
            wrapper.passthrough(Types.BYTE);
            int data = wrapper.passthrough(Types.VAR_INT);
            EntityType entityType = this.trackAndRewrite(wrapper, entityTypeId, entityId);
            if (((Protocol1_21_7To1_21_9)this.protocol).getMappingData() != null && entityType == EntityTypes1_21_9.FALLING_BLOCK) {
                int mappedBlockStateId = ((Protocol1_21_7To1_21_9)this.protocol).getMappingData().getNewBlockStateId(data);
                wrapper.set(Types.VAR_INT, 2, mappedBlockStateId);
            }
            wrapper.set(Types.MOVEMENT_VECTOR, 0, this.readRelativeMovement(wrapper));
        });
        ((Protocol1_21_7To1_21_9)this.protocol).registerClientbound(ClientboundPackets1_21_6.SET_ENTITY_MOTION, wrapper -> {
            wrapper.passthrough(Types.VAR_INT);
            wrapper.write(Types.MOVEMENT_VECTOR, this.readRelativeMovement(wrapper));
        });
        ((Protocol1_21_7To1_21_9)this.protocol).registerClientbound(ClientboundPackets1_21_6.PLAYER_ROTATION, wrapper -> {
            wrapper.passthrough(Types.FLOAT);
            wrapper.write(Types.BOOLEAN, false);
            wrapper.passthrough(Types.FLOAT);
            wrapper.write(Types.BOOLEAN, false);
        });
        ((Protocol1_21_7To1_21_9)this.protocol).registerClientbound(ClientboundPackets1_21_6.SET_DEFAULT_SPAWN_POSITION, wrapper -> {
            BlockPosition pos = wrapper.read(Types.BLOCK_POSITION1_14);
            String dimension = this.tracker(wrapper.user()).currentWorld();
            wrapper.write(Types.GLOBAL_POSITION, new GlobalBlockPosition(dimension, pos.x(), pos.y(), pos.z()));
            wrapper.passthrough(Types.FLOAT);
            wrapper.write(Types.FLOAT, Float.valueOf(0.0f));
        });
        ((Protocol1_21_7To1_21_9)this.protocol).getRegistryDataRewriter().addHandler("dimension_type", (key, dimension) -> {
            if (Key.equals(key, "minecraft:the_end")) {
                dimension.putFloat("ambient_light", 0.25f);
            }
        });
        ((Protocol1_21_7To1_21_9)this.protocol).registerClientbound(ClientboundConfigurationPackets1_21_6.REGISTRY_DATA, ((Protocol1_21_7To1_21_9)this.protocol).getRegistryDataRewriter()::handle);
    }

    private Vector3d readRelativeMovement(PacketWrapper wrapper) {
        double movementX = (double)wrapper.read(Types.SHORT).shortValue() / 8000.0;
        double movementY = (double)wrapper.read(Types.SHORT).shortValue() / 8000.0;
        double movementZ = (double)wrapper.read(Types.SHORT).shortValue() / 8000.0;
        return new Vector3d(movementX, movementY, movementZ);
    }

    @Override
    protected void registerRewrites() {
        EntityDataTypes1_21_5 unmappedEntityDataTypes = (EntityDataTypes1_21_5)((Types1_20_5)((Protocol1_21_7To1_21_9)this.protocol).types()).entityDataTypes();
        EntityDataTypes1_21_9 entityDataTypes = (EntityDataTypes1_21_9)((Types1_20_5)((Protocol1_21_7To1_21_9)this.protocol).mappedTypes()).entityDataTypes();
        this.filter().handler((event2, data) -> {
            int id = data.dataType().typeId();
            if (id == unmappedEntityDataTypes.compoundTagType.typeId()) {
                if (event2.entityType() == null) {
                    event2.cancel();
                }
                return;
            }
            if (id > unmappedEntityDataTypes.compoundTagType.typeId()) {
                --id;
            }
            if (id > entityDataTypes.armadilloState.typeId()) {
                id += 2;
            }
            data.setDataType(entityDataTypes.byId(id));
        });
        this.registerEntityDataTypeHandler(entityDataTypes.itemType, entityDataTypes.blockStateType, entityDataTypes.optionalBlockStateType, entityDataTypes.particleType, entityDataTypes.particlesType, entityDataTypes.componentType, entityDataTypes.optionalComponentType);
        EntityDataHandler shoulderDataHandler = (event2, data) -> {
            CompoundTag value = (CompoundTag)data.value();
            if (value == null) {
                data.setTypeAndValue(((EntityDataTypes1_21_9)((Types1_20_5)((Protocol1_21_7To1_21_9)this.protocol).mappedTypes()).entityDataTypes).optionalVarIntType, null);
                return;
            }
            int variant = value.getInt("Variant", -1);
            if (variant != -1) {
                data.setTypeAndValue(((EntityDataTypes1_21_9)((Types1_20_5)((Protocol1_21_7To1_21_9)this.protocol).mappedTypes()).entityDataTypes).optionalVarIntType, variant);
            } else {
                data.setTypeAndValue(((EntityDataTypes1_21_9)((Types1_20_5)((Protocol1_21_7To1_21_9)this.protocol).mappedTypes()).entityDataTypes).optionalVarIntType, null);
            }
        };
        this.filter().type(EntityTypes1_21_9.PLAYER).index(19).handler(shoulderDataHandler);
        this.filter().type(EntityTypes1_21_9.PLAYER).index(20).handler(shoulderDataHandler);
        this.filter().type(EntityTypes1_21_9.PLAYER).handler((event2, data) -> {
            if (event2.index() == 17) {
                event2.setIndex(16);
            } else if (event2.index() == 18) {
                event2.setIndex(15);
            } else if (event2.index() == 15 || event2.index() == 16) {
                event2.setIndex(event2.index() + 2);
            }
        });
    }

    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }

    @Override
    public EntityType typeFromId(int type) {
        return EntityTypes1_21_9.getTypeFromId(type);
    }
}

