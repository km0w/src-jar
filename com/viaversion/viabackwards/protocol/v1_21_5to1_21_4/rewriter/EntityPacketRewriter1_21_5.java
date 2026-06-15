/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viabackwards.protocol.v1_21_5to1_21_4.rewriter;

import com.viaversion.viabackwards.api.rewriters.EntityRewriter;
import com.viaversion.viabackwards.protocol.v1_21_5to1_21_4.Protocol1_21_5To1_21_4;
import com.viaversion.viabackwards.protocol.v1_21_5to1_21_4.storage.HorseDataStorage;
import com.viaversion.viaversion.api.data.entity.TrackedEntity;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_5;
import com.viaversion.viaversion.api.minecraft.entitydata.EntityData;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_2;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_5;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.api.type.types.version.VersionedTypes;
import com.viaversion.viaversion.protocols.v1_21_4to1_21_5.packet.ClientboundPacket1_21_5;
import com.viaversion.viaversion.protocols.v1_21_4to1_21_5.packet.ClientboundPackets1_21_5;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import java.util.UUID;

public final class EntityPacketRewriter1_21_5
extends EntityRewriter<ClientboundPacket1_21_5, Protocol1_21_5To1_21_4> {
    public EntityPacketRewriter1_21_5(Protocol1_21_5To1_21_4 protocol) {
        super(protocol, ((EntityDataTypes1_21_2)((Types1_20_5)protocol.mappedTypes()).entityDataTypes()).optionalComponentType, ((EntityDataTypes1_21_2)((Types1_20_5)protocol.mappedTypes()).entityDataTypes()).booleanType);
    }

    @Override
    public void registerPackets() {
        this.registerSetEntityData(ClientboundPackets1_21_5.SET_ENTITY_DATA);
        this.registerRemoveEntities(ClientboundPackets1_21_5.REMOVE_ENTITIES);
        ((Protocol1_21_5To1_21_4)this.protocol).appendClientbound(ClientboundPackets1_21_5.ADD_ENTITY, wrapper -> {
            int entityId = wrapper.passthrough(Types.VAR_INT);
            UUID uuid = wrapper.read(Types.UUID);
            int entityType = wrapper.read(Types.VAR_INT);
            if (entityType != EntityTypes1_21_5.EXPERIENCE_ORB.getId()) {
                wrapper.write(Types.UUID, uuid);
                wrapper.write(Types.VAR_INT, entityType);
                wrapper.passthrough(Types.DOUBLE);
                wrapper.passthrough(Types.DOUBLE);
                wrapper.passthrough(Types.DOUBLE);
                wrapper.passthrough(Types.BYTE);
                wrapper.passthrough(Types.BYTE);
                wrapper.passthrough(Types.BYTE);
                wrapper.passthrough(Types.VAR_INT);
                this.getSpawnTrackerWithDataHandler1_19(EntityTypes1_21_5.FALLING_BLOCK).handle(wrapper);
                return;
            }
            this.tracker(wrapper.user()).addEntity(entityId, EntityTypes1_21_5.EXPERIENCE_ORB);
            wrapper.setPacketType(ClientboundPackets1_21_2.ADD_EXPERIENCE_ORB);
            wrapper.passthrough(Types.DOUBLE);
            wrapper.passthrough(Types.DOUBLE);
            wrapper.passthrough(Types.DOUBLE);
            wrapper.read(Types.BYTE);
            wrapper.read(Types.BYTE);
            wrapper.read(Types.BYTE);
            int data = wrapper.read(Types.VAR_INT);
            wrapper.write(Types.SHORT, (short)data);
            short velocityX = wrapper.read(Types.SHORT);
            short velocityY = wrapper.read(Types.SHORT);
            short velocityZ = wrapper.read(Types.SHORT);
            if (velocityX != 0 || velocityY != 0 || velocityZ != 0) {
                PacketWrapper motionPacket = wrapper.create(ClientboundPackets1_21_2.SET_ENTITY_MOTION);
                motionPacket.write(Types.VAR_INT, entityId);
                motionPacket.write(Types.SHORT, velocityX);
                motionPacket.write(Types.SHORT, velocityY);
                motionPacket.write(Types.SHORT, velocityZ);
                wrapper.send(Protocol1_21_5To1_21_4.class);
                motionPacket.send(Protocol1_21_5To1_21_4.class);
                wrapper.cancel();
            }
        });
        ((Protocol1_21_5To1_21_4)this.protocol).registerClientbound(ClientboundPackets1_21_5.LOGIN, wrapper -> {
            int entityId = wrapper.passthrough(Types.INT);
            wrapper.passthrough(Types.BOOLEAN);
            wrapper.passthrough(Types.STRING_ARRAY);
            wrapper.passthrough(Types.VAR_INT);
            wrapper.passthrough(Types.VAR_INT);
            wrapper.passthrough(Types.VAR_INT);
            wrapper.passthrough(Types.BOOLEAN);
            wrapper.passthrough(Types.BOOLEAN);
            wrapper.passthrough(Types.BOOLEAN);
            int dimensionId = wrapper.passthrough(Types.VAR_INT);
            String world = wrapper.passthrough(Types.STRING);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId, world);
            this.trackPlayer(wrapper.user(), entityId);
        });
        ((Protocol1_21_5To1_21_4)this.protocol).registerClientbound(ClientboundPackets1_21_5.RESPAWN, wrapper -> {
            int dimensionId = wrapper.passthrough(Types.VAR_INT);
            String world = wrapper.passthrough(Types.STRING);
            this.trackWorldDataByKey1_20_5(wrapper.user(), dimensionId, world);
        });
        ((Protocol1_21_5To1_21_4)this.protocol).registerClientbound(ClientboundPackets1_21_5.SET_PLAYER_TEAM, wrapper -> {
            wrapper.passthrough(Types.STRING);
            byte action = wrapper.passthrough(Types.BYTE);
            if (action == 0 || action == 2) {
                ((Protocol1_21_5To1_21_4)this.protocol).getComponentRewriter().passthroughAndProcess(wrapper);
                wrapper.passthrough(Types.BYTE);
                int nametagVisibility = wrapper.read(Types.VAR_INT);
                int collisionRule = wrapper.read(Types.VAR_INT);
                wrapper.write(Types.STRING, this.visibility(nametagVisibility));
                wrapper.write(Types.STRING, this.collision(collisionRule));
                wrapper.passthrough(Types.VAR_INT);
                ((Protocol1_21_5To1_21_4)this.protocol).getComponentRewriter().passthroughAndProcess(wrapper);
                ((Protocol1_21_5To1_21_4)this.protocol).getComponentRewriter().passthroughAndProcess(wrapper);
            }
        });
    }

    private String visibility(int id) {
        String string;
        switch (id) {
            case 0: {
                string = "always";
                break;
            }
            case 1: {
                string = "never";
                break;
            }
            case 2: {
                string = "hideForOtherTeams";
                break;
            }
            case 3: {
                string = "hideForOwnTeam";
                break;
            }
            default: {
                string = "always";
            }
        }
        return string;
    }

    private String collision(int id) {
        String string;
        switch (id) {
            case 0: {
                string = "always";
                break;
            }
            case 1: {
                string = "never";
                break;
            }
            case 2: {
                string = "pushOtherTeams";
                break;
            }
            case 3: {
                string = "pushOwnTeam";
                break;
            }
            default: {
                string = "always";
            }
        }
        return string;
    }

    @Override
    protected void registerRewrites() {
        EntityDataTypes1_21_5 entityDataTypes = (EntityDataTypes1_21_5)VersionedTypes.V1_21_5.entityDataTypes;
        EntityDataTypes1_21_2 mappedEntityDataTypes = (EntityDataTypes1_21_2)VersionedTypes.V1_21_4.entityDataTypes;
        this.filter().handler((event2, data) -> {
            int id = data.dataType().typeId();
            if (id == entityDataTypes.wolfVariantType.typeId()) {
                int type = (Integer)data.value();
                Holder<int> variant = Holder.of(type);
                data.setTypeAndValue(mappedEntityDataTypes.wolfVariantType, variant);
                return;
            }
            if (id == entityDataTypes.frogVariantType.typeId()) {
                int n;
                int value = (Integer)data.value();
                String variantKey = ((Protocol1_21_5To1_21_4)this.protocol).getRegistryDataRewriter().getMappings("frog_variant").idToKey(value);
                if (variantKey == null) {
                    n = 0;
                } else {
                    switch (variantKey) {
                        case "cold": {
                            n = 2;
                            break;
                        }
                        case "temperate": {
                            n = 0;
                            break;
                        }
                        case "warm": {
                            n = 1;
                            break;
                        }
                        default: {
                            n = 0;
                        }
                    }
                }
                int newValue = n;
                data.setTypeAndValue(mappedEntityDataTypes.frogVariantType, newValue);
                return;
            }
            if (id == entityDataTypes.catVariantType.typeId()) {
                int n;
                int value = (Integer)data.value();
                String variantKey = ((Protocol1_21_5To1_21_4)this.protocol).getRegistryDataRewriter().getMappings("cat_variant").idToKey(value);
                if (variantKey == null) {
                    n = 1;
                } else {
                    switch (variantKey) {
                        case "all_black": {
                            n = 10;
                            break;
                        }
                        case "black": {
                            n = 1;
                            break;
                        }
                        case "british_shorthair": {
                            n = 4;
                            break;
                        }
                        case "calico": {
                            n = 5;
                            break;
                        }
                        case "jellie": {
                            n = 9;
                            break;
                        }
                        case "persian": {
                            n = 6;
                            break;
                        }
                        case "ragdoll": {
                            n = 7;
                            break;
                        }
                        case "red": {
                            n = 2;
                            break;
                        }
                        case "siamese": {
                            n = 3;
                            break;
                        }
                        case "tabby": {
                            n = 0;
                            break;
                        }
                        case "white": {
                            n = 8;
                            break;
                        }
                        default: {
                            n = 1;
                        }
                    }
                }
                int newValue = n;
                data.setTypeAndValue(mappedEntityDataTypes.catVariantType, newValue);
                return;
            }
            int mappedId = id;
            if (id == entityDataTypes.cowVariantType.typeId() || id == entityDataTypes.pigVariantType.typeId() || id == entityDataTypes.chickenVariantType.typeId() || id == entityDataTypes.wolfSoundVariantType.typeId()) {
                event2.cancel();
                return;
            }
            if (id > entityDataTypes.chickenVariantType.typeId()) {
                mappedId -= 4;
            } else if (id > entityDataTypes.pigVariantType.typeId()) {
                mappedId -= 3;
            } else if (id > entityDataTypes.wolfSoundVariantType.typeId()) {
                mappedId -= 2;
            } else if (id > entityDataTypes.cowVariantType.typeId()) {
                --mappedId;
            }
            data.setDataType(mappedEntityDataTypes.byId(mappedId));
        });
        this.registerEntityDataTypeHandler1_20_3(mappedEntityDataTypes.itemType, mappedEntityDataTypes.blockStateType, mappedEntityDataTypes.optionalBlockStateType, mappedEntityDataTypes.particleType, mappedEntityDataTypes.particlesType, mappedEntityDataTypes.componentType, mappedEntityDataTypes.optionalComponentType);
        this.filter().type(EntityTypes1_21_5.ABSTRACT_MINECART).addIndex(13);
        this.filter().type(EntityTypes1_21_5.ABSTRACT_MINECART).index(11).handler((event2, data) -> {
            int state = (Integer)data.getValue();
            if (state == 0) {
                event2.cancel();
                return;
            }
            int mappedBlockState = ((Protocol1_21_5To1_21_4)this.protocol).getMappingData().getNewBlockStateId(state);
            data.setTypeAndValue(entityDataTypes.varIntType, mappedBlockState);
            event2.createExtraData(new EntityData(13, mappedEntityDataTypes.booleanType, true));
        });
        this.filter().type(EntityTypes1_21_5.MOOSHROOM).index(17).handler((event2, data) -> {
            int typeId = (Integer)data.value();
            String typeName = typeId == 0 ? "red" : "brown";
            data.setTypeAndValue(entityDataTypes.stringType, typeName);
        });
        this.filter().type(EntityTypes1_21_5.ABSTRACT_HORSE).index(17).handler((event2, data) -> {
            HorseDataStorage horseDataStorage;
            TrackedEntity entity = event2.trackedEntity();
            byte horseData = (Byte)data.value();
            boolean saddled = false;
            if (entity.hasData() && (horseDataStorage = entity.data().get(HorseDataStorage.class)) != null && horseDataStorage.saddled()) {
                saddled = true;
                data.setValue((byte)(horseData | 4));
            }
            entity.data().put(new HorseDataStorage(horseData, saddled));
        });
        this.filter().type(EntityTypes1_21_5.CHICKEN).cancel(17);
        this.filter().type(EntityTypes1_21_5.COW).cancel(17);
        this.filter().type(EntityTypes1_21_5.PIG).cancel(19);
        this.filter().type(EntityTypes1_21_5.WOLF).cancel(23);
        this.filter().type(EntityTypes1_21_5.EXPERIENCE_ORB).cancel(8);
        this.filter().type(EntityTypes1_21_5.DOLPHIN).addIndex(17);
        this.filter().type(EntityTypes1_21_5.TURTLE).addIndex(17);
        this.filter().type(EntityTypes1_21_5.PIG).addIndex(17);
        this.filter().type(EntityTypes1_21_5.STRIDER).addIndex(19);
    }

    @Override
    public void onMappingDataLoaded() {
        this.mapTypes();
    }

    @Override
    public EntityType typeFromId(int type) {
        return EntityTypes1_21_5.getTypeFromId(type);
    }
}

