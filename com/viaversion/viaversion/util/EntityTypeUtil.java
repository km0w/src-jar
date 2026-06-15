/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.util;

import com.google.common.base.Preconditions;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.ArrayList;
import java.util.Comparator;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={EntityIdSetter.class})
public final class EntityTypeUtil {
    private static final EntityType[] EMPTY_ARRAY = new EntityType[0];

    public static EntityType[] toOrderedArray(EntityType[] values2) {
        ArrayList<EntityType> types = new ArrayList<EntityType>();
        for (EntityType type : values2) {
            if (type.getId() == -1) continue;
            types.add(type);
        }
        types.sort(Comparator.comparingInt(EntityType::getId));
        return types.toArray(EMPTY_ARRAY);
    }

    public static <T extends EntityType> void initialize(T[] values2, EntityType[] typesToFill, Protocol<?, ?, ?, ?> protocol, EntityIdSetter<T> idSetter) {
        FullMappings mappings = protocol.getMappingData().getEntityMappings();
        for (T type : values2) {
            if (type.isAbstractType()) continue;
            int id = mappings.mappedId(type.identifier());
            Preconditions.checkArgument(id != -1, "Entity type %s has no id", type.identifier());
            idSetter.setId(type, id);
            typesToFill[id] = type;
        }
        if (typesToFill.length != mappings.mappedSize()) {
            throw new IllegalArgumentException(EntityTypeUtil.jvmdowngrader$concat$initialize$1(typesToFill.length, mappings.size()));
        }
    }

    public static EntityType[] createSizedArray(EntityType[] values2) {
        int count2 = 0;
        for (EntityType type : values2) {
            if (type.isAbstractType()) continue;
            ++count2;
        }
        return new EntityType[count2];
    }

    public static EntityType getTypeFromId(EntityType[] values2, int typeId, EntityType fallback) {
        EntityType type;
        if (typeId < 0 || typeId >= values2.length || (type = values2[typeId]) == null) {
            Via.getPlatform().getLogger().severe(EntityTypeUtil.jvmdowngrader$concat$getTypeFromId$1(fallback.getClass().getSimpleName(), typeId));
            return fallback;
        }
        return type;
    }

    private static /* synthetic */ String jvmdowngrader$concat$initialize$1(int n, int n2) {
        return "typesToFill length doesn't match the amount of entity types: " + n + " != " + n2;
    }

    private static /* synthetic */ String jvmdowngrader$concat$getTypeFromId$1(String string, int n) {
        return "Could not find " + string + " type id " + n;
    }

    @FunctionalInterface
    @NestHost(value=EntityTypeUtil.class)
    public static interface EntityIdSetter<T extends EntityType> {
        public void setId(T var1, int var2);
    }
}

