/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viabackwards.protocol.v1_21_11to1_21_9;

import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viabackwards.api.BackwardsProtocol;
import com.viaversion.viabackwards.api.data.BackwardsMappingData;
import com.viaversion.viabackwards.api.rewriters.BackwardsRegistryRewriter;
import com.viaversion.viabackwards.api.rewriters.SoundRewriter;
import com.viaversion.viabackwards.api.rewriters.text.NBTComponentRewriter;
import com.viaversion.viabackwards.protocol.v1_21_11to1_21_9.rewriter.BlockItemPacketRewriter1_21_11;
import com.viaversion.viabackwards.protocol.v1_21_11to1_21_9.rewriter.ComponentRewriter1_21_11;
import com.viaversion.viabackwards.protocol.v1_21_11to1_21_9.rewriter.EntityPacketRewriter1_21_11;
import com.viaversion.viabackwards.protocol.v1_21_11to1_21_9.storage.GameTimeStorage;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_11;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.api.type.types.version.VersionedTypes;
import com.viaversion.viaversion.api.type.types.version.VersionedTypesHolder;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.data.item.ItemHasherBase;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ServerboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundConfigurationPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ServerboundConfigurationPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ServerboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.Protocol1_21_9To1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.packet.ClientboundPacket1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.packet.ClientboundPackets1_21_11;
import com.viaversion.viaversion.rewriter.AttributeRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.rewriter.RegistryDataRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.ProtocolUtil;
import com.viaversion.viaversion.util.TagUtil;
import java.util.function.Function;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={1.class})
public final class Protocol1_21_11To1_21_9
extends BackwardsProtocol<ClientboundPacket1_21_11, ClientboundPacket1_21_9, ServerboundPacket1_21_9, ServerboundPacket1_21_9> {
    public static final BackwardsMappingData MAPPINGS = new BackwardsMappingData("1.21.11", "1.21.9", Protocol1_21_9To1_21_11.class);
    private static final int END_FOG_COLOR = 0xA080A0;
    private static final int OVERWORLD_FOG_COLOR = -4138753;
    private final EntityPacketRewriter1_21_11 entityRewriter = new EntityPacketRewriter1_21_11(this);
    private final BlockItemPacketRewriter1_21_11 itemRewriter = new BlockItemPacketRewriter1_21_11(this);
    private final ParticleRewriter<ClientboundPacket1_21_11> particleRewriter = new ParticleRewriter<ClientboundPacket1_21_11>(this);
    private final NBTComponentRewriter<ClientboundPacket1_21_11> translatableRewriter = new ComponentRewriter1_21_11(this);
    private final TagRewriter<ClientboundPacket1_21_11> tagRewriter = new TagRewriter<ClientboundPacket1_21_11>(this);
    private final RegistryDataRewriter registryDataRewriter = new BackwardsRegistryRewriter(this){

        @Override
        protected void updateType(CompoundTag tag, String key, FullMappings mappings) {
            Tag tag2;
            super.updateType(tag, key, mappings);
            if (key.equals("sound") && (tag2 = tag.get(key)) instanceof ListTag) {
                ListTag listTag = (ListTag)tag2;
                Object first2 = listTag.isEmpty() ? new StringTag(mappings.mappedIdentifier(0)) : listTag.get(0);
                tag.put(key, (Tag)first2);
            }
        }
    };

    public Protocol1_21_11To1_21_9() {
        super(ClientboundPacket1_21_11.class, ClientboundPacket1_21_9.class, ServerboundPacket1_21_9.class, ServerboundPacket1_21_9.class);
    }

    private void moveAttribute(CompoundTag baseTag, @Nullable CompoundTag attributes, String key, String mappedKey, Function<Tag, Tag> tagMapper, @Nullable Tag defaultTag) {
        Tag attributeTag;
        if (attributes != null && (attributeTag = TagUtil.getNamespacedTag(attributes, key)) != null) {
            baseTag.put(mappedKey, tagMapper.apply(attributeTag));
        } else if (defaultTag != null) {
            baseTag.put(mappedKey, defaultTag);
        }
    }

    private int floatsToARGB(float r, float g, float b2) {
        return 0xFF000000 | (int)(r * 255.0f) << 16 | (int)(g * 255.0f) << 8 | (int)(b2 * 255.0f);
    }

    @Override
    protected void registerPackets() {
        super.registerPackets();
        this.registryDataRewriter.addHandler("dimension_type", (key, tag) -> {
            if (Key.equals(key, "the_nether")) {
                tag.putString("effects", "minecraft:the_nether");
                tag.putBoolean("natural", false);
            } else if (Key.equals(key, "the_end")) {
                tag.putString("effects", "minecraft:the_end");
                tag.putBoolean("natural", false);
            } else {
                tag.putString("effects", "minecraft:overworld");
                tag.putBoolean("natural", true);
            }
            ByteTag trueTag = new ByteTag(1);
            CompoundTag attributes = tag.getCompoundTag("attributes");
            this.moveAttribute((CompoundTag)tag, attributes, "visual/cloud_height", "cloud_height", Function.identity(), null);
            this.moveAttribute((CompoundTag)tag, attributes, "gameplay/can_start_raid", "has_raids", Function.identity(), trueTag);
            this.moveAttribute((CompoundTag)tag, attributes, "gameplay/piglins_zombify", "piglin_safe", attributeTag -> ((NumberTag)attributeTag).asBoolean() ? ByteTag.ZERO : trueTag, ByteTag.ZERO);
            this.moveAttribute((CompoundTag)tag, attributes, "gameplay/respawn_anchor_works", "respawn_anchor_works", Function.identity(), trueTag);
            this.moveAttribute((CompoundTag)tag, attributes, "gameplay/bed_rule", "bed_works", attributeTag -> {
                CompoundTag bedRule = (CompoundTag)attributeTag;
                return bedRule.getBoolean("can_sleep") || bedRule.getBoolean("can_set_spawn") ? trueTag : ByteTag.ZERO;
            }, trueTag);
            this.moveAttribute((CompoundTag)tag, attributes, "gameplay/fast_lava", "ultrawarm", Function.identity(), ByteTag.ZERO);
        });
        this.registryDataRewriter.addHandler("worldgen/biome", (key, tag) -> {
            ListTag<CompoundTag> ambientParticles;
            CompoundTag ambientSounds;
            CompoundTag def;
            CompoundTag effects = tag.getCompoundTag("effects");
            this.moveAttribute(effects, effects, "water_color", "water_color", this::mapColor, new IntTag(4159204));
            this.moveAttribute(effects, effects, "foliage_color", "foliage_color", this::mapColor, null);
            this.moveAttribute(effects, effects, "dry_foliage_color", "dry_foliage_color", this::mapColor, null);
            this.moveAttribute(effects, effects, "grass_color", "grass_color", this::mapColor, null);
            CompoundTag attributes = (CompoundTag)tag.removeUnchecked("attributes");
            this.moveAttribute(effects, attributes, "visual/sky_color", "sky_color", this::mapColor, new IntTag(0));
            this.moveAttribute(effects, attributes, "visual/water_fog_color", "water_fog_color", this::mapColor, new IntTag(-16448205));
            this.moveAttribute(effects, attributes, "visual/fog_color", "fog_color", this::mapColor, new IntTag(Key.equals(key, "the_end") ? 0xA080A0 : -4138753));
            if (attributes == null) {
                return;
            }
            CompoundTag backgroundMusic = TagUtil.getNamespacedCompoundTag(attributes, "audio/background_music");
            if (backgroundMusic != null && (def = backgroundMusic.getCompoundTag("default")) != null) {
                CompoundTag data = new CompoundTag();
                Tag maxDelay = def.get("max_delay");
                Tag minDelay = def.get("min_delay");
                Tag sound = def.get("sound");
                if (maxDelay != null) {
                    data.put("max_delay", maxDelay);
                }
                if (minDelay != null) {
                    data.put("min_delay", minDelay);
                }
                if (sound != null) {
                    data.put("sound", sound);
                }
                if (!data.contains("replace_current_music")) {
                    data.putBoolean("replace_current_music", false);
                }
                CompoundTag entry = new CompoundTag();
                entry.put("data", data);
                entry.putInt("weight", 1);
                ListTag<CompoundTag> musicList = new ListTag<CompoundTag>(CompoundTag.class);
                musicList.add(entry);
                effects.put("music", musicList);
            }
            if ((ambientSounds = TagUtil.getNamespacedCompoundTag(attributes, "audio/ambient_sounds")) != null) {
                Tag additions;
                Tag mood;
                Tag loop = ambientSounds.get("loop");
                if (loop != null) {
                    effects.put("ambient_sound", loop);
                }
                if ((mood = ambientSounds.get("mood")) != null) {
                    effects.put("mood_sound", mood);
                }
                if ((additions = ambientSounds.get("additions")) != null) {
                    effects.put("additions_sound", additions);
                }
            }
            if ((ambientParticles = TagUtil.getNamespacedCompoundTagList(attributes, "visual/ambient_particles")) != null && !ambientParticles.isEmpty()) {
                CompoundTag first2 = ambientParticles.get(0);
                Tag probability = first2.get("probability");
                CompoundTag particle = first2.getCompoundTag("particle");
                CompoundTag options = new CompoundTag();
                options.put("probability", probability);
                options.put("options", particle);
                effects.put("particle", options);
            }
        });
        this.registryDataRewriter.addHandler("enchantment", (key, tag) -> {
            CompoundTag effects = tag.getCompoundTag("effects");
            if (effects != null) {
                TagUtil.removeNamespaced(effects, "post_piercing_attack");
            }
        });
        this.registryDataRewriter.remove("zombie_nautilus_variant");
        this.registryDataRewriter.remove("timeline");
        this.registerClientbound(ClientboundConfigurationPackets1_21_9.REGISTRY_DATA, this.registryDataRewriter::handle);
        this.tagRewriter.removeTags("timeline");
        this.tagRewriter.registerGeneric(ClientboundPackets1_21_11.UPDATE_TAGS);
        this.tagRewriter.registerGeneric(ClientboundConfigurationPackets1_21_9.UPDATE_TAGS);
        SoundRewriter<ClientboundPacket1_21_11> soundRewriter = new SoundRewriter<ClientboundPacket1_21_11>(this);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_21_11.SOUND);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_21_11.SOUND_ENTITY);
        soundRewriter.registerStopSound(ClientboundPackets1_21_11.STOP_SOUND);
        new StatisticsRewriter<ClientboundPacket1_21_11>(this).register(ClientboundPackets1_21_11.AWARD_STATS);
        new AttributeRewriter<ClientboundPacket1_21_11>(this).register1_21(ClientboundPackets1_21_11.UPDATE_ATTRIBUTES);
        this.translatableRewriter.registerOpenScreen1_14(ClientboundPackets1_21_11.OPEN_SCREEN);
        this.translatableRewriter.registerComponentPacket(ClientboundPackets1_21_11.SET_ACTION_BAR_TEXT);
        this.translatableRewriter.registerComponentPacket(ClientboundPackets1_21_11.SET_TITLE_TEXT);
        this.translatableRewriter.registerComponentPacket(ClientboundPackets1_21_11.SET_SUBTITLE_TEXT);
        this.translatableRewriter.registerBossEvent(ClientboundPackets1_21_11.BOSS_EVENT);
        this.translatableRewriter.registerComponentPacket(ClientboundPackets1_21_11.DISCONNECT);
        this.translatableRewriter.registerComponentPacket(ClientboundConfigurationPackets1_21_9.DISCONNECT);
        this.translatableRewriter.registerTabList(ClientboundPackets1_21_11.TAB_LIST);
        this.translatableRewriter.registerPlayerCombatKill1_20(ClientboundPackets1_21_11.PLAYER_COMBAT_KILL);
        this.translatableRewriter.registerPlayerInfoUpdate1_21_4(ClientboundPackets1_21_11.PLAYER_INFO_UPDATE);
        this.translatableRewriter.registerComponentPacket(ClientboundPackets1_21_11.SYSTEM_CHAT);
        this.translatableRewriter.registerDisguisedChat(ClientboundPackets1_21_11.DISGUISED_CHAT);
        this.translatableRewriter.registerPlayerChat1_21_5(ClientboundPackets1_21_11.PLAYER_CHAT);
        this.translatableRewriter.registerSetObjective(ClientboundPackets1_21_11.SET_OBJECTIVE);
        this.translatableRewriter.registerSetScore1_20_3(ClientboundPackets1_21_11.SET_SCORE);
        this.translatableRewriter.registerPing();
        this.particleRewriter.registerLevelParticles1_21_4(ClientboundPackets1_21_11.LEVEL_PARTICLES);
        this.particleRewriter.registerExplode1_21_9(ClientboundPackets1_21_11.EXPLODE);
    }

    @Override
    public void init(UserConnection connection) {
        this.addEntityTracker(connection, new EntityTrackerBase(connection, EntityTypes1_21_11.PLAYER));
        this.addItemHasher(connection, new ItemHasherBase(this, connection));
        connection.put(new GameTimeStorage());
    }

    @Override
    public BackwardsMappingData getMappingData() {
        return MAPPINGS;
    }

    public EntityPacketRewriter1_21_11 getEntityRewriter() {
        return this.entityRewriter;
    }

    public BlockItemPacketRewriter1_21_11 getItemRewriter() {
        return this.itemRewriter;
    }

    @Override
    public RegistryDataRewriter getRegistryDataRewriter() {
        return this.registryDataRewriter;
    }

    @Override
    public ParticleRewriter<ClientboundPacket1_21_11> getParticleRewriter() {
        return this.particleRewriter;
    }

    @Override
    public NBTComponentRewriter<ClientboundPacket1_21_11> getComponentRewriter() {
        return this.translatableRewriter;
    }

    @Override
    public TagRewriter<ClientboundPacket1_21_11> getTagRewriter() {
        return this.tagRewriter;
    }

    @Override
    public VersionedTypesHolder types() {
        return VersionedTypes.V1_21_11;
    }

    @Override
    public VersionedTypesHolder mappedTypes() {
        return VersionedTypes.V1_21_9;
    }

    @Override
    protected PacketTypesProvider<ClientboundPacket1_21_11, ClientboundPacket1_21_9, ServerboundPacket1_21_9, ServerboundPacket1_21_9> createPacketTypesProvider() {
        return new SimplePacketTypesProvider<ClientboundPacket1_21_11, ClientboundPacket1_21_9, ServerboundPacket1_21_9, ServerboundPacket1_21_9>(ProtocolUtil.packetTypeMap(this.unmappedClientboundPacketType, ClientboundPackets1_21_11.class, ClientboundConfigurationPackets1_21_9.class), ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, ClientboundPackets1_21_9.class, ClientboundConfigurationPackets1_21_9.class), ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, ServerboundPackets1_21_6.class, ServerboundConfigurationPackets1_21_9.class), ProtocolUtil.packetTypeMap(this.unmappedServerboundPacketType, ServerboundPackets1_21_6.class, ServerboundConfigurationPackets1_21_9.class));
    }

    private Tag mapColor(Tag attributeTag) {
        if (attributeTag instanceof ListTag) {
            ListTag listTag = (ListTag)attributeTag;
            NumberTag r = (NumberTag)listTag.get(0);
            NumberTag g = (NumberTag)listTag.get(1);
            NumberTag b2 = (NumberTag)listTag.get(2);
            return new IntTag(this.floatsToARGB(r.asFloat(), g.asFloat(), b2.asFloat()));
        }
        if (attributeTag instanceof StringTag) {
            StringTag stringTag = (StringTag)attributeTag;
            return new IntTag(Integer.parseInt(stringTag.getValue().substring(1), 16));
        }
        return attributeTag;
    }
}

