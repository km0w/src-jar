/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.protocols.v1_21_9to1_21_11;

import ViaVersion.xyz.wagyourtail.jvmdg.j9.stub.java_base.J_U_List;
import ViaVersion.xyz.wagyourtail.jvmdg.j9.stub.java_base.J_U_Set;
import com.viaversion.nbt.tag.ByteTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.FloatTag;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.minecraft.data.version.StructuredDataKeys1_21_11;
import com.viaversion.viaversion.api.minecraft.data.version.StructuredDataKeys1_21_5;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_11;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_11;
import com.viaversion.viaversion.api.minecraft.entitydata.types.EntityDataTypes1_21_9;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.api.type.types.version.VersionedTypes;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.data.item.ItemHasherBase;
import com.viaversion.viaversion.protocols.v1_21_5to1_21_6.packet.ServerboundPackets1_21_6;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundConfigurationPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ClientboundPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ServerboundConfigurationPackets1_21_9;
import com.viaversion.viaversion.protocols.v1_21_7to1_21_9.packet.ServerboundPacket1_21_9;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.data.MappingData1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.packet.ClientboundPacket1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.packet.ClientboundPackets1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.rewriter.BlockItemPacketRewriter1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.rewriter.ComponentRewriter1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.rewriter.EntityPacketRewriter1_21_11;
import com.viaversion.viaversion.protocols.v1_21_9to1_21_11.storage.GameTimeStorage;
import com.viaversion.viaversion.rewriter.AttributeRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.rewriter.RegistryDataRewriter;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.text.NBTComponentRewriter;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.ProtocolUtil;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import org.checkerframework.checker.nullness.qual.Nullable;

public final class Protocol1_21_9To1_21_11
extends AbstractProtocol<ClientboundPacket1_21_9, ClientboundPacket1_21_11, ServerboundPacket1_21_9, ServerboundPacket1_21_9> {
    public static final MappingData1_21_11 MAPPINGS = new MappingData1_21_11();
    private static final Set<String> REMOVE_SKY_COLOR_FROM_BIOMES = J_U_Set.of("warped_forest", "basalt_deltas", "nether_wastes", "soul_sand_valley", "crimson_forest");
    private final EntityPacketRewriter1_21_11 entityRewriter = new EntityPacketRewriter1_21_11(this);
    private final BlockItemPacketRewriter1_21_11 itemRewriter = new BlockItemPacketRewriter1_21_11(this);
    private final ParticleRewriter<ClientboundPacket1_21_9> particleRewriter = new ParticleRewriter<ClientboundPacket1_21_9>(this);
    private final TagRewriter<ClientboundPacket1_21_9> tagRewriter = new TagRewriter<ClientboundPacket1_21_9>(this);
    private final NBTComponentRewriter<ClientboundPacket1_21_9> componentRewriter = new ComponentRewriter1_21_11(this);
    private final RegistryDataRewriter registryDataRewriter = new RegistryDataRewriter(this);

    public Protocol1_21_9To1_21_11() {
        super(ClientboundPacket1_21_9.class, ClientboundPacket1_21_11.class, ServerboundPacket1_21_9.class, ServerboundPacket1_21_9.class);
    }

    @Override
    protected void registerPackets() {
        super.registerPackets();
        this.registerFinishConfiguration(ClientboundConfigurationPackets1_21_9.FINISH_CONFIGURATION, wrapper -> {
            PacketWrapper zombieNautilusVariantsPacket = wrapper.create(ClientboundConfigurationPackets1_21_9.REGISTRY_DATA);
            zombieNautilusVariantsPacket.write(Types.STRING, "zombie_nautilus_variant");
            CompoundTag temperateZombieNautilus = new CompoundTag();
            temperateZombieNautilus.putString("asset_id", "entity/zombie_nautilus/temperate");
            temperateZombieNautilus.put("spawn_conditions", new ListTag<CompoundTag>(CompoundTag.class));
            zombieNautilusVariantsPacket.write(Types.REGISTRY_ENTRY_ARRAY, new RegistryEntry[]{new RegistryEntry("minecraft:pale", temperateZombieNautilus)});
            zombieNautilusVariantsPacket.send(Protocol1_21_9To1_21_11.class);
            PacketWrapper timelinePacket = wrapper.create(ClientboundConfigurationPackets1_21_9.REGISTRY_DATA);
            timelinePacket.write(Types.STRING, "timeline");
            RegistryEntry[] timelineEntries = new RegistryEntry[MAPPINGS.timelineRegistry().size()];
            int index = 0;
            for (Map.Entry<String, Tag> entry : MAPPINGS.timelineRegistry().entrySet()) {
                timelineEntries[index++] = new RegistryEntry(entry.getKey(), entry.getValue());
            }
            timelinePacket.write(Types.REGISTRY_ENTRY_ARRAY, timelineEntries);
            timelinePacket.send(Protocol1_21_9To1_21_11.class);
        });
        this.registryDataRewriter.addHandler("dimension_type", (key, tag) -> {
            ByteTag trueTag = new ByteTag(1);
            CompoundTag attributes = new CompoundTag();
            tag.put("attributes", attributes);
            if (Key.equals(key, "the_nether")) {
                tag.put("timelines", new ListTag<StringTag>(J_U_List.of(new StringTag("villager_schedule"))));
                tag.putString("skybox", "none");
                tag.putString("cardinal_light", "nether");
                attributes.putString("visual/sky_light_color", "#7a7aff");
                attributes.putFloat("visual/fog_start_distance", 10.0f);
                attributes.putFloat("visual/fog_end_distance", 96.0f);
                attributes.putFloat("gameplay/sky_light_level", 4.0f);
            } else if (Key.equals(key, "the_end")) {
                tag.put("timelines", new ListTag<StringTag>(J_U_List.of(new StringTag("villager_schedule"))));
                tag.putString("skybox", "end");
                attributes.putString("visual/fog_color", "#181318");
                attributes.putString("visual/sky_color", "#000000");
                attributes.putString("visual/sky_light_color", "#e580ff");
                this.addAmbientCaveSound(attributes);
                CompoundTag backgroundMusic = new CompoundTag();
                backgroundMusic.put("default", this.backgroundMusicEntry("music.game", false, 12000));
                backgroundMusic.put("creative", this.backgroundMusicEntry("music.creative", false, 12000));
                attributes.put("audio/background_music", backgroundMusic);
            } else {
                ListTag<StringTag> timelines = new ListTag<StringTag>(J_U_List.of(new StringTag("day"), new StringTag("moon"), new StringTag("early_game")));
                tag.put("timelines", timelines);
                attributes.putString("visual/fog_color", "#c0d8ff");
                attributes.putString("visual/sky_color", "#78a7ff");
                this.addAmbientCaveSound(attributes);
                CompoundTag backgroundMusic = new CompoundTag();
                backgroundMusic.put("default", this.backgroundMusicEntry("music.end", true, 6000));
                attributes.put("audio/background_music", backgroundMusic);
            }
            Tag fixedTime = tag.remove("fixed_time");
            if (fixedTime != null) {
                tag.putBoolean("has_fixed_time", true);
            }
            if (!tag.getBoolean("natural")) {
                attributes.putFloat("visual/sky_light_factor", 0.0f);
            }
            if (tag.getBoolean("ultrawarm")) {
                CompoundTag defaultDripstoneParticle = new CompoundTag();
                defaultDripstoneParticle.putString("type", "dripping_dripstone_lava");
                attributes.put("visual/default_dripstone_particle", defaultDripstoneParticle);
            }
            this.moveAttribute((CompoundTag)tag, attributes, "cloud_height", "visual/cloud_height", cloudHeight -> {
                if (cloudHeight instanceof NumberTag) {
                    NumberTag numberTag = (NumberTag)cloudHeight;
                    attributes.putString("visual/cloud_color", "#ccffffff");
                    return new FloatTag(numberTag.asFloat());
                }
                return null;
            }, null);
            this.moveAttribute((CompoundTag)tag, attributes, "has_raids", "gameplay/can_start_raid", Function.identity(), trueTag);
            this.moveAttribute((CompoundTag)tag, attributes, "piglin_safe", "gameplay/piglins_zombify", attributeTag -> ((NumberTag)attributeTag).asBoolean() ? ByteTag.ZERO : trueTag, ByteTag.ZERO);
            this.moveAttribute((CompoundTag)tag, attributes, "respawn_anchor_works", "gameplay/respawn_anchor_works", Function.identity(), trueTag);
            this.moveAttribute((CompoundTag)tag, attributes, "ultrawarm", "gameplay/fast_lava", Function.identity(), ByteTag.ZERO);
            this.moveAttribute((CompoundTag)tag, attributes, "ultrawarm", "gameplay/water_evaporates", Function.identity(), ByteTag.ZERO);
        });
        this.registryDataRewriter.addHandler("worldgen/biome", (key, tag) -> {
            CompoundTag particleTag;
            Tag loopSound;
            Tag additionsSound;
            CompoundTag data;
            ListTag<CompoundTag> musicTag;
            CompoundTag effects = tag.getCompoundTag("effects");
            CompoundTag attributes = new CompoundTag();
            tag.put("attributes", attributes);
            if (!REMOVE_SKY_COLOR_FROM_BIOMES.contains(Key.stripMinecraftNamespace(key))) {
                this.moveAttribute(effects, attributes, "sky_color", "visual/sky_color", Function.identity(), new IntTag(0));
            }
            if (!Key.equals(key, "the_end")) {
                this.moveAttribute(effects, attributes, "water_fog_color", "visual/water_fog_color", Function.identity(), new IntTag(-16448205));
                this.moveAttribute(effects, attributes, "fog_color", "visual/fog_color", Function.identity(), new IntTag(0));
            }
            if ((musicTag = effects.getListTag("music", CompoundTag.class)) != null && !musicTag.isEmpty() && (data = musicTag.get(0).getCompoundTag("data")) != null) {
                CompoundTag defaultMusic = new CompoundTag();
                Tag maxDelay = data.get("max_delay");
                Tag minDelay = data.get("min_delay");
                Tag sound = data.get("sound");
                if (maxDelay != null) {
                    defaultMusic.put("max_delay", maxDelay);
                }
                if (minDelay != null) {
                    defaultMusic.put("min_delay", minDelay);
                }
                if (sound != null) {
                    defaultMusic.put("sound", sound);
                }
                CompoundTag backgroundMusic = new CompoundTag();
                backgroundMusic.put("default", defaultMusic);
                attributes.put("audio/background_music", backgroundMusic);
            }
            CompoundTag ambientSounds = new CompoundTag();
            Tag moodSound = effects.get("mood_sound");
            if (moodSound != null) {
                ambientSounds.put("mood", moodSound);
            }
            if ((additionsSound = effects.get("additions_sound")) != null) {
                ambientSounds.put("additions", additionsSound);
            }
            if ((loopSound = effects.get("ambient_sound")) != null) {
                ambientSounds.put("loop", loopSound);
            }
            if (!ambientSounds.isEmpty()) {
                attributes.put("audio/ambient_sounds", ambientSounds);
            }
            if ((particleTag = effects.getCompoundTag("particle")) != null) {
                CompoundTag entry = new CompoundTag();
                entry.put("probability", particleTag.get("probability"));
                entry.put("particle", particleTag.get("options"));
                ListTag<CompoundTag> ambientParticles = new ListTag<CompoundTag>(CompoundTag.class);
                ambientParticles.add(entry);
                attributes.put("visual/ambient_particles", ambientParticles);
            }
        });
        this.registerClientbound(ClientboundConfigurationPackets1_21_9.REGISTRY_DATA, this.registryDataRewriter::handle);
        this.tagRewriter.registerGeneric(ClientboundPackets1_21_9.UPDATE_TAGS);
        this.tagRewriter.registerGeneric(ClientboundConfigurationPackets1_21_9.UPDATE_TAGS);
        this.componentRewriter.registerOpenScreen1_14(ClientboundPackets1_21_9.OPEN_SCREEN);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_9.SET_ACTION_BAR_TEXT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_9.SET_TITLE_TEXT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_9.SET_SUBTITLE_TEXT);
        this.componentRewriter.registerBossEvent(ClientboundPackets1_21_9.BOSS_EVENT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_9.DISCONNECT);
        this.componentRewriter.registerComponentPacket(ClientboundConfigurationPackets1_21_9.DISCONNECT);
        this.componentRewriter.registerTabList(ClientboundPackets1_21_9.TAB_LIST);
        this.componentRewriter.registerPlayerCombatKill1_20(ClientboundPackets1_21_9.PLAYER_COMBAT_KILL);
        this.componentRewriter.registerPlayerInfoUpdate1_21_4(ClientboundPackets1_21_9.PLAYER_INFO_UPDATE);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_21_9.SYSTEM_CHAT);
        this.componentRewriter.registerDisguisedChat(ClientboundPackets1_21_9.DISGUISED_CHAT);
        this.componentRewriter.registerPlayerChat1_21_5(ClientboundPackets1_21_9.PLAYER_CHAT);
        this.componentRewriter.registerSetObjective(ClientboundPackets1_21_9.SET_OBJECTIVE);
        this.componentRewriter.registerSetScore1_20_3(ClientboundPackets1_21_9.SET_SCORE);
        this.componentRewriter.registerPing();
        this.particleRewriter.registerLevelParticles1_21_4(ClientboundPackets1_21_9.LEVEL_PARTICLES);
        this.particleRewriter.registerExplode1_21_9(ClientboundPackets1_21_9.EXPLODE);
        SoundRewriter<ClientboundPacket1_21_9> soundRewriter = new SoundRewriter<ClientboundPacket1_21_9>(this);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_21_9.SOUND);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_21_9.SOUND_ENTITY);
        new StatisticsRewriter<ClientboundPacket1_21_9>(this).register(ClientboundPackets1_21_9.AWARD_STATS);
        new AttributeRewriter<ClientboundPacket1_21_9>(this).register1_21(ClientboundPackets1_21_9.UPDATE_ATTRIBUTES);
    }

    private void addAmbientCaveSound(CompoundTag attributes) {
        CompoundTag ambientSounds = new CompoundTag();
        CompoundTag moodSound = new CompoundTag();
        moodSound.putInt("tick_delay", 6000);
        moodSound.putFloat("offset", 2.0f);
        moodSound.putString("sound", "ambient.cave");
        moodSound.putInt("block_search_extent", 8);
        ambientSounds.put("mood", moodSound);
        attributes.put("audio/ambient_sounds", ambientSounds);
    }

    private CompoundTag backgroundMusicEntry(String soundKey, boolean replaceCurrentMusic, int minDelay) {
        CompoundTag sound = new CompoundTag();
        if (replaceCurrentMusic) {
            sound.putBoolean("replace_current_music", true);
        }
        sound.putInt("max_delay", 24000);
        sound.putString("sound", soundKey);
        sound.putInt("min_delay", minDelay);
        return sound;
    }

    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_21_11.initialize(this);
        ((Types1_20_5)this.mappedTypes()).particle.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("block_marker", ParticleType.Readers.BLOCK).reader("dust_pillar", ParticleType.Readers.BLOCK).reader("falling_dust", ParticleType.Readers.BLOCK).reader("block_crumble", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST1_21_2).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION1_21_2).reader("vibration", ParticleType.Readers.VIBRATION1_20_3).reader("sculk_charge", ParticleType.Readers.SCULK_CHARGE).reader("shriek", ParticleType.Readers.SHRIEK).reader("entity_effect", ParticleType.Readers.COLOR).reader("tinted_leaves", ParticleType.Readers.COLOR).reader("trail", ParticleType.Readers.TRAIL1_21_4).reader("dragon_breath", ParticleType.Readers.POWER).reader("effect", ParticleType.Readers.SPELL).reader("instant_effect", ParticleType.Readers.SPELL).reader("flash", ParticleType.Readers.COLOR).reader("item", ParticleType.Readers.item(this.itemRewriter.mappedItemType()));
        ((Types1_20_5)this.mappedTypes()).structuredData.filler(this).add(StructuredDataKey.CUSTOM_DATA, StructuredDataKey.MAX_STACK_SIZE, StructuredDataKey.MAX_DAMAGE, StructuredDataKey.UNBREAKABLE1_21_5, StructuredDataKey.RARITY, StructuredDataKey.TOOLTIP_DISPLAY, StructuredDataKey.DAMAGE_RESISTANT, StructuredDataKey.CUSTOM_NAME, StructuredDataKey.LORE, StructuredDataKey.ENCHANTMENTS1_21_5, StructuredDataKey.CUSTOM_MODEL_DATA1_21_4, StructuredDataKey.BLOCKS_ATTACKS, StructuredDataKey.PROVIDES_BANNER_PATTERNS, StructuredDataKey.REPAIR_COST, StructuredDataKey.CREATIVE_SLOT_LOCK, StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE, StructuredDataKey.INTANGIBLE_PROJECTILE, StructuredDataKey.STORED_ENCHANTMENTS1_21_5, StructuredDataKey.DYED_COLOR1_21_5, StructuredDataKey.MAP_COLOR, StructuredDataKey.MAP_ID, StructuredDataKey.MAP_DECORATIONS, StructuredDataKey.MAP_POST_PROCESSING, StructuredDataKey.POTION_CONTENTS1_21_2, StructuredDataKey.SUSPICIOUS_STEW_EFFECTS, StructuredDataKey.WRITABLE_BOOK_CONTENT, StructuredDataKey.WRITTEN_BOOK_CONTENT, StructuredDataKey.TRIM1_21_5, StructuredDataKey.DEBUG_STICK_STATE, StructuredDataKey.ENTITY_DATA1_21_9, StructuredDataKey.BUCKET_ENTITY_DATA, StructuredDataKey.BLOCK_ENTITY_DATA1_21_9, StructuredDataKey.INSTRUMENT1_21_5, StructuredDataKey.RECIPES, StructuredDataKey.LODESTONE_TRACKER, StructuredDataKey.FIREWORK_EXPLOSION, StructuredDataKey.FIREWORKS, StructuredDataKey.PROFILE1_21_9, StructuredDataKey.NOTE_BLOCK_SOUND, StructuredDataKey.BANNER_PATTERNS, StructuredDataKey.BASE_COLOR, StructuredDataKey.POT_DECORATIONS, StructuredDataKey.BLOCK_STATE, StructuredDataKey.BEES1_21_9, StructuredDataKey.LOCK1_21_2, StructuredDataKey.CONTAINER_LOOT, StructuredDataKey.TOOL1_21_5, StructuredDataKey.ITEM_NAME, StructuredDataKey.OMINOUS_BOTTLE_AMPLIFIER, StructuredDataKey.FOOD1_21_2, StructuredDataKey.JUKEBOX_PLAYABLE1_21_5, StructuredDataKey.ATTRIBUTE_MODIFIERS1_21_6, StructuredDataKey.REPAIRABLE, StructuredDataKey.ENCHANTABLE, StructuredDataKey.CONSUMABLE1_21_2, StructuredDataKey.ATTACK_RANGE, StructuredDataKey.USE_COOLDOWN, StructuredDataKey.DAMAGE, StructuredDataKey.EQUIPPABLE1_21_6, StructuredDataKey.ITEM_MODEL, StructuredDataKey.GLIDER, StructuredDataKey.TOOLTIP_STYLE, StructuredDataKey.DEATH_PROTECTION, StructuredDataKey.WEAPON, StructuredDataKey.POTION_DURATION_SCALE, StructuredDataKey.VILLAGER_VARIANT, StructuredDataKey.WOLF_VARIANT, StructuredDataKey.WOLF_COLLAR, StructuredDataKey.FOX_VARIANT, StructuredDataKey.SALMON_SIZE, StructuredDataKey.PARROT_VARIANT, StructuredDataKey.TROPICAL_FISH_PATTERN, StructuredDataKey.TROPICAL_FISH_BASE_COLOR, StructuredDataKey.TROPICAL_FISH_PATTERN_COLOR, StructuredDataKey.MOOSHROOM_VARIANT, StructuredDataKey.RABBIT_VARIANT, StructuredDataKey.PIG_VARIANT, StructuredDataKey.FROG_VARIANT, StructuredDataKey.HORSE_VARIANT, StructuredDataKey.PAINTING_VARIANT, StructuredDataKey.LLAMA_VARIANT, StructuredDataKey.AXOLOTL_VARIANT, StructuredDataKey.CAT_VARIANT, StructuredDataKey.CAT_COLLAR, StructuredDataKey.SHEEP_COLOR, StructuredDataKey.SHULKER_COLOR, StructuredDataKey.PROVIDES_TRIM_MATERIAL, StructuredDataKey.BREAK_SOUND, StructuredDataKey.COW_VARIANT, StructuredDataKey.CHICKEN_VARIANT, StructuredDataKey.WOLF_SOUND_VARIANT, StructuredDataKey.USE_EFFECTS, StructuredDataKey.MINIMUM_ATTACK_CHARGE, StructuredDataKey.DAMAGE_TYPE, StructuredDataKey.PIERCING_WEAPON, StructuredDataKey.KINETIC_WEAPON, StructuredDataKey.SWING_ANIMATION, StructuredDataKey.ZOMBIE_NAUTILUS_VARIANT);
        super.onMappingDataLoaded();
    }

    private void moveAttribute(CompoundTag baseTag, CompoundTag attributes, String key, String mappedKey, Function<Tag, Tag> tagMapper, @Nullable Tag defaultTag) {
        Tag attributeTag = baseTag.get(key);
        if (attributeTag != null) {
            attributes.put(mappedKey, tagMapper.apply(attributeTag));
        } else if (defaultTag != null) {
            attributes.put(mappedKey, defaultTag);
        }
    }

    @Override
    public void init(UserConnection connection) {
        this.addEntityTracker(connection, new EntityTrackerBase(connection, EntityTypes1_21_11.PLAYER));
        this.addItemHasher(connection, new ItemHasherBase(this, connection));
        connection.put(new GameTimeStorage());
    }

    @Override
    public MappingData getMappingData() {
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
    public ParticleRewriter<ClientboundPacket1_21_9> getParticleRewriter() {
        return this.particleRewriter;
    }

    @Override
    public TagRewriter<ClientboundPacket1_21_9> getTagRewriter() {
        return this.tagRewriter;
    }

    @Override
    public NBTComponentRewriter<ClientboundPacket1_21_9> getComponentRewriter() {
        return this.componentRewriter;
    }

    @Override
    public Types1_20_5<StructuredDataKeys1_21_5, EntityDataTypes1_21_9> types() {
        return VersionedTypes.V1_21_9;
    }

    @Override
    public Types1_20_5<StructuredDataKeys1_21_11, EntityDataTypes1_21_11> mappedTypes() {
        return VersionedTypes.V1_21_11;
    }

    @Override
    protected PacketTypesProvider<ClientboundPacket1_21_9, ClientboundPacket1_21_11, ServerboundPacket1_21_9, ServerboundPacket1_21_9> createPacketTypesProvider() {
        return new SimplePacketTypesProvider<ClientboundPacket1_21_9, ClientboundPacket1_21_11, ServerboundPacket1_21_9, ServerboundPacket1_21_9>(ProtocolUtil.packetTypeMap(this.unmappedClientboundPacketType, ClientboundPackets1_21_9.class, ClientboundConfigurationPackets1_21_9.class), ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, ClientboundPackets1_21_11.class, ClientboundConfigurationPackets1_21_9.class), ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, ServerboundPackets1_21_6.class, ServerboundConfigurationPackets1_21_9.class), ProtocolUtil.packetTypeMap(this.unmappedServerboundPacketType, ServerboundPackets1_21_6.class, ServerboundConfigurationPackets1_21_9.class));
    }
}

