/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 */
package com.viaversion.viaversion.rewriter;

import ViaVersion.xyz.wagyourtail.jvmdg.j9.stub.java_base.J_U_List;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.data.entity.DimensionData;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.data.entity.DimensionDataImpl;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.util.KeyMappings;
import com.viaversion.viaversion.util.TagUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.checkerframework.checker.nullness.qual.Nullable;

public class RegistryDataRewriter
implements com.viaversion.viaversion.api.rewriter.RegistryDataRewriter {
    private final Map<String, BiConsumer<String, CompoundTag>> registryEntryHandlers = new Object2ObjectArrayMap<String, BiConsumer<String, CompoundTag>>();
    private final Map<String, Consumer<CompoundTag>> enchantmentEffectHandlers = new Object2ObjectArrayMap<String, Consumer<CompoundTag>>();
    private final Map<String, List<RegistryEntry>> toAdd = new Object2ObjectArrayMap<String, List<RegistryEntry>>();
    private final Set<String> toRemove = new HashSet<String>();
    protected final Map<String, KeyMappings> registryKeyMappings = new HashMap<String, KeyMappings>();
    protected final Protocol<?, ?, ?, ?> protocol;

    public RegistryDataRewriter(Protocol<?, ?, ?, ?> protocol) {
        this.protocol = protocol;
    }

    public void handle(PacketWrapper wrapper) {
        String registryKey = Key.stripMinecraftNamespace(wrapper.passthrough(Types.STRING));
        RegistryEntry[] entries2 = wrapper.read(Types.REGISTRY_ENTRY_ARRAY);
        entries2 = this.handle(wrapper.user(), registryKey, entries2);
        wrapper.write(Types.REGISTRY_ENTRY_ARRAY, entries2);
        if (this.toRemove.contains(registryKey)) {
            wrapper.cancel();
        }
    }

    public RegistryEntry[] handle(UserConnection connection, String key, RegistryEntry[] entries2) {
        List<RegistryEntry> toAdd;
        key = Key.stripMinecraftNamespace(key);
        String[] keys2 = new String[entries2.length];
        for (int i2 = 0; i2 < entries2.length; ++i2) {
            keys2[i2] = Key.stripMinecraftNamespace(entries2[i2].key());
        }
        this.registryKeyMappings.put(key, new KeyMappings(keys2));
        switch (key) {
            case "enchantment": {
                this.updateEnchantments(connection, entries2);
                break;
            }
            case "trim_material": {
                this.updateTrimMaterials(entries2);
                break;
            }
            case "jukebox_song": {
                this.updateJukeboxSongs(entries2);
                break;
            }
            case "worldgen/biome": {
                this.updateBiomes(entries2);
            }
        }
        BiConsumer<String, CompoundTag> registryEntryHandler = this.registryEntryHandlers.get(key);
        if (registryEntryHandler != null) {
            for (RegistryEntry entry : entries2) {
                if (entry.tag() == null) continue;
                CompoundTag tag = (CompoundTag)entry.tag();
                registryEntryHandler.accept(entry.key(), tag);
            }
        }
        if ((toAdd = this.toAdd.get(key)) != null) {
            HashSet<String> existingKeys = new HashSet<String>();
            RegistryEntry[] updatedEntries = new RegistryEntry[entries2.length + toAdd.size()];
            int index = 0;
            for (RegistryEntry entry : entries2) {
                updatedEntries[index++] = entry;
                existingKeys.add(Key.stripMinecraftNamespace(entry.key()));
            }
            for (RegistryEntry entry : toAdd) {
                if (existingKeys.contains(Key.stripMinecraftNamespace(entry.key()))) continue;
                updatedEntries[index++] = entry.copy();
            }
            entries2 = index < updatedEntries.length ? Arrays.copyOf(updatedEntries, index) : updatedEntries;
        }
        this.trackDimensionAndBiomes(connection, key, entries2);
        return entries2;
    }

    public void addEntries(String registryKey, RegistryEntry ... entries2) {
        this.toAdd.computeIfAbsent(Key.stripMinecraftNamespace(registryKey), $ -> new ArrayList()).addAll(J_U_List.of(entries2));
    }

    public void remove(String registryKey) {
        this.toRemove.add(Key.stripMinecraftNamespace(registryKey));
    }

    public void addHandler(String registryKey, BiConsumer<String, CompoundTag> handler2) {
        this.registryEntryHandlers.put(Key.stripMinecraftNamespace(registryKey), handler2);
    }

    public void addEnchantmentEffectRewriter(String key, Consumer<CompoundTag> rewriter) {
        this.enchantmentEffectHandlers.put(Key.stripMinecraftNamespace(key), rewriter);
    }

    public void trackDimensionAndBiomes(UserConnection connection, String registryKey, RegistryEntry[] entries2) {
        if (registryKey.equals("worldgen/biome")) {
            this.protocol.getEntityRewriter().tracker(connection).setBiomesSent(entries2.length);
        } else if (registryKey.equals("dimension_type")) {
            HashMap<String, DimensionData> dimensionDataMap = new HashMap<String, DimensionData>(entries2.length);
            for (int i2 = 0; i2 < entries2.length; ++i2) {
                RegistryEntry entry = entries2[i2];
                String key = Key.stripMinecraftNamespace(entry.key());
                DimensionData dimensionData = entry.tag() != null ? new DimensionDataImpl(i2, (CompoundTag)entry.tag()) : DimensionDataImpl.withDefaultsFor(key, i2);
                dimensionDataMap.put(key, dimensionData);
            }
            this.protocol.getEntityRewriter().tracker(connection).setDimensions(dimensionDataMap);
        }
    }

    public void updateEnchantments(UserConnection connection, RegistryEntry[] entries2) {
        ArrayList<String> identifiers = new ArrayList<String>(entries2.length);
        for (RegistryEntry entry : entries2) {
            CompoundTag effects;
            identifiers.add(entry.key());
            if (entry.tag() == null) continue;
            CompoundTag tag = (CompoundTag)entry.tag();
            if (this.protocol.getMappingData().getFullItemMappings() != null) {
                this.updateItemList(tag.getListTag("supported_items", StringTag.class));
                this.updateItemList(tag.getListTag("primary_items", StringTag.class));
            }
            if ((effects = tag.getCompoundTag("effects")) == null) continue;
            for (Map.Entry<String, Tag> effectEntry : effects.entrySet()) {
                ListTag listTag;
                Object object = effectEntry.getValue();
                if (object instanceof CompoundTag) {
                    CompoundTag compoundTag = (CompoundTag)object;
                    this.updateNestedEffect(compoundTag);
                    continue;
                }
                object = effectEntry.getValue();
                if (!(object instanceof ListTag) || (listTag = (ListTag)object).getElementType() != CompoundTag.class) continue;
                for (Tag effectTag : listTag) {
                    this.updateNestedEffect((CompoundTag)effectTag);
                }
            }
            MappingData mappingData = this.protocol.getMappingData();
            if (mappingData == null || mappingData.getAttributeMappings() == null) continue;
            this.updateAttributesFields(effects);
        }
    }

    public void updateTrimMaterials(RegistryEntry[] entries2) {
        if (this.protocol.getMappingData().getFullItemMappings() == null) {
            return;
        }
        for (RegistryEntry entry : entries2) {
            if (entry.tag() == null) continue;
            StringTag ingredientTag = ((CompoundTag)entry.tag()).getStringTag("ingredient");
            if (ingredientTag == null) {
                return;
            }
            this.updateItem(ingredientTag);
        }
    }

    public void updateJukeboxSongs(RegistryEntry[] entries2) {
    }

    public void updateBiomes(RegistryEntry[] entries2) {
        for (RegistryEntry entry : entries2) {
            CompoundTag particle;
            CompoundTag effects;
            if (entry.tag() == null || (effects = ((CompoundTag)entry.tag()).getCompoundTag("effects")) == null || (particle = effects.getCompoundTag("particle")) == null) continue;
            this.handleParticleData(particle.getCompoundTag("options"));
        }
    }

    private void updateNestedEffect(CompoundTag effectsTag) {
        ListTag<CompoundTag> terms;
        CompoundTag requirements;
        CompoundTag effect = effectsTag.getCompoundTag("effect");
        if (effect != null) {
            this.runEffectRewriters(effect);
            ListTag<CompoundTag> innerEffects = effect.getListTag("effects", CompoundTag.class);
            if (innerEffects != null) {
                for (CompoundTag innerEffect : innerEffects) {
                    this.runEffectRewriters(innerEffect);
                }
            }
        }
        if ((requirements = effectsTag.getCompoundTag("requirements")) != null && (terms = requirements.getListTag("terms", CompoundTag.class)) != null) {
            for (CompoundTag term : terms) {
                this.updateEnchantmentTerm(term);
            }
        }
    }

    private void updateEnchantmentTerm(CompoundTag term) {
        if (Key.equals(term.getString("condition"), "entity_properties")) {
            CompoundTag predicate = term.getCompoundTag("predicate");
            if (predicate != null) {
                this.updateType(predicate, "type", this.protocol.getMappingData().getEntityMappings());
            }
        } else if (Key.equals(term.getString("condition"), "block_state_property")) {
            this.updateType(term, "block", this.protocol.getMappingData().getFullBlockMappings());
        }
    }

    private void updateAttributesFields(CompoundTag effects) {
        ListTag<CompoundTag> attributesList = TagUtil.getNamespacedCompoundTagList(effects, "attributes");
        if (attributesList == null) {
            return;
        }
        for (CompoundTag attributeData : attributesList) {
            this.updateType(attributeData, "attribute", this.protocol.getMappingData().getAttributeMappings());
        }
    }

    protected void handleParticleData(CompoundTag particleData) {
        this.updateType(particleData, "type", this.protocol.getMappingData().getParticleMappings());
    }

    private void runEffectRewriters(CompoundTag effectTag) {
        CompoundTag particleData;
        String effect = effectTag.getString("type");
        if (effect == null) {
            return;
        }
        if ((effect = Key.stripMinecraftNamespace(effect)).equals("attribute")) {
            this.updateType(effectTag, "attribute", this.protocol.getMappingData().getAttributeMappings());
        } else if (effect.equals("spawn_particles") && (particleData = effectTag.getCompoundTag("particle")) != null) {
            this.handleParticleData(particleData);
        }
        Consumer<CompoundTag> rewriter = this.enchantmentEffectHandlers.get(effect);
        if (rewriter != null) {
            rewriter.accept(effectTag);
        } else if (effect.equals("play_sound")) {
            this.updateType(effectTag, "sound", this.protocol.getMappingData().getFullSoundMappings());
        }
    }

    protected void updateType(CompoundTag tag, String key, FullMappings mappings) {
        ListTag listTag;
        Tag typeTag = tag.get(key);
        if (typeTag == null || mappings == null) {
            return;
        }
        if (typeTag instanceof StringTag) {
            StringTag stringTag = (StringTag)typeTag;
            this.setMappedOrDummyId(mappings, stringTag);
        } else if (typeTag instanceof ListTag && (listTag = (ListTag)typeTag).getElementType() == StringTag.class) {
            ListTag typesTag = listTag;
            for (StringTag entry : typesTag) {
                this.setMappedOrDummyId(mappings, entry);
            }
        }
    }

    private void setMappedOrDummyId(FullMappings mappings, StringTag tag) {
        String mappedType = mappings.mappedIdentifier(tag.getValue());
        if (mappedType == null) {
            mappedType = mappings.mappedIdentifier(0);
        }
        tag.setValue(mappedType);
    }

    private void updateItemList(ListTag<StringTag> listTag) {
        if (listTag == null) {
            return;
        }
        for (StringTag tag : listTag) {
            this.updateItem(tag);
        }
    }

    private void updateItem(StringTag tag) {
        String mapped = this.protocol.getMappingData().getFullItemMappings().mappedIdentifier(tag.getValue());
        if (mapped != null) {
            tag.setValue(mapped);
        }
    }

    @Override
    public @Nullable KeyMappings getMappings(String registryKey) {
        return this.registryKeyMappings.get(Key.stripMinecraftNamespace(registryKey));
    }

    public Map<String, KeyMappings> registryKeyMappings() {
        return this.registryKeyMappings;
    }
}

