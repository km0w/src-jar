/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.data;

import com.viaversion.viaversion.api.data.BiMappings;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.data.Mappings;
import com.viaversion.viaversion.api.data.ParticleMappings;
import com.viaversion.viaversion.api.minecraft.RegistryKey;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.minecraft.TagData;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;
import com.viaversion.viaversion.util.Key;
import java.util.List;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={1.class, MappingType.class})
public interface MappingData {
    public void load();

    public int getNewBlockStateId(int var1);

    public int getNewBlockId(int var1);

    public int getOldBlockId(int var1);

    public int getNewItemId(int var1);

    public int getOldItemId(int var1);

    public int getNewParticleId(int var1);

    public int getNewAttributeId(int var1);

    public int getNewSoundId(int var1);

    public int getOldSoundId(int var1);

    public @Nullable List<TagData> getTags(RegistryType var1);

    public @Nullable BiMappings getItemMappings();

    public @Nullable FullMappings getFullItemMappings();

    public @Nullable ParticleMappings getParticleMappings();

    public @Nullable Mappings getBlockMappings();

    public @Nullable FullMappings getFullBlockMappings();

    public @Nullable Mappings getBlockStateMappings();

    public @Nullable Mappings getSoundMappings();

    public @Nullable FullMappings getFullSoundMappings();

    public @Nullable Mappings getStatisticsMappings();

    public @Nullable Mappings getMenuMappings();

    public @Nullable Mappings getEnchantmentMappings();

    public @Nullable Mappings getPaintingMappings();

    public @Nullable FullMappings getBlockEntityMappings();

    public @Nullable FullMappings getAttributeMappings();

    public @Nullable FullMappings getEntityMappings();

    public @Nullable FullMappings getArgumentTypeMappings();

    public @Nullable FullMappings getRecipeSerializerMappings();

    public @Nullable FullMappings getDataComponentSerializerMappings();

    default public @Nullable FullMappings getFullMappings(MappingType mappingType) {
        FullMappings fullMappings;
        switch (mappingType) {
            default: {
                throw new IncompatibleClassChangeError();
            }
            case ITEM: {
                fullMappings = this.getFullItemMappings();
                break;
            }
            case BLOCK: {
                fullMappings = this.getFullBlockMappings();
                break;
            }
            case SOUND: {
                fullMappings = this.getFullSoundMappings();
                break;
            }
            case ENTITY_TYPE: {
                fullMappings = this.getEntityMappings();
            }
        }
        return fullMappings;
    }

    public @Nullable IntSet changedBlocks();

    @NestHost(value=MappingData.class)
    public static enum MappingType implements RegistryKey
    {
        ITEM,
        BLOCK,
        SOUND,
        ENTITY_TYPE;


        @Override
        public Key key() {
            return Key.of(this.name().toLowerCase(Locale.ROOT));
        }
    }
}

