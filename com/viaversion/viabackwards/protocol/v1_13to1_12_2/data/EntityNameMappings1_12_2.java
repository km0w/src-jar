/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.version.Ref
 *  xyz.wagyourtail.jvmdg.version.Stub
 */
package com.viaversion.viabackwards.protocol.v1_13to1_12_2.data;

import com.viaversion.viaversion.util.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.version.Ref;
import xyz.wagyourtail.jvmdg.version.Stub;

public class EntityNameMappings1_12_2 {
    private static final Map<String, String> ENTITY_NAMES = new HashMap<String, String>();

    private static void reg(String past, String future) {
        ENTITY_NAMES.put(Key.namespaced(future), Key.namespaced(past));
    }

    public static String rewrite(String entName) {
        String entityName = ENTITY_NAMES.get(Key.namespaced(entName));
        return EntityNameMappings1_12_2.jvmdg$inlined$requireNonNullElse(entityName, entName);
    }

    static {
        EntityNameMappings1_12_2.reg("commandblock_minecart", "command_block_minecart");
        EntityNameMappings1_12_2.reg("ender_crystal", "end_crystal");
        EntityNameMappings1_12_2.reg("evocation_fangs", "evoker_fangs");
        EntityNameMappings1_12_2.reg("evocation_illager", "evoker");
        EntityNameMappings1_12_2.reg("eye_of_ender_signal", "eye_of_ender");
        EntityNameMappings1_12_2.reg("fireworks_rocket", "firework_rocket");
        EntityNameMappings1_12_2.reg("illusion_illager", "illusioner");
        EntityNameMappings1_12_2.reg("snowman", "snow_golem");
        EntityNameMappings1_12_2.reg("villager_golem", "iron_golem");
        EntityNameMappings1_12_2.reg("vindication_illager", "vindicator");
        EntityNameMappings1_12_2.reg("xp_bottle", "experience_bottle");
        EntityNameMappings1_12_2.reg("xp_orb", "experience_orb");
    }

    @Stub(ref=@Ref(value="Ljava/util/Objects;"))
    private static /* synthetic */ <T> T jvmdg$inlined$requireNonNullElse(T obj, T defaultObj) {
        return obj != null ? obj : Objects.requireNonNull(defaultObj, "defaultObj");
    }
}

