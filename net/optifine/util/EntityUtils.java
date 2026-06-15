/*
 * Decompiled with CFR 0.152.
 */
package net.optifine.util;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.src.Config;

public class EntityUtils {
    private static final Map<Class, Integer> mapIdByClass = new HashMap<Class, Integer>();
    private static final Map<String, Integer> mapIdByName = new HashMap<String, Integer>();
    private static final Map<String, Class> mapClassByName = new HashMap<String, Class>();

    public static int getEntityIdByClass(Entity entity) {
        return entity == null ? -1 : EntityUtils.getEntityIdByClass(entity.getClass());
    }

    public static int getEntityIdByClass(Class cls) {
        Integer integer = mapIdByClass.get(cls);
        return integer == null ? -1 : integer;
    }

    public static int getEntityIdByName(String name) {
        Integer integer = mapIdByName.get(name);
        return integer == null ? -1 : integer;
    }

    public static Class getEntityClassByName(String name) {
        Class oclass = mapClassByName.get(name);
        return oclass;
    }

    static {
        for (int i2 = 0; i2 < 1000; ++i2) {
            String s;
            Class<? extends Entity> oclass = EntityList.getClassFromID(i2);
            if (oclass == null || (s = EntityList.getStringFromID(i2)) == null) continue;
            if (mapIdByClass.containsKey(oclass)) {
                Config.warn("Duplicate entity class: " + String.valueOf(oclass) + ", id1: " + String.valueOf(mapIdByClass.get(oclass)) + ", id2: " + i2);
            }
            if (mapIdByName.containsKey(s)) {
                Config.warn("Duplicate entity name: " + s + ", id1: " + String.valueOf(mapIdByName.get(s)) + ", id2: " + i2);
            }
            if (mapClassByName.containsKey(s)) {
                Config.warn("Duplicate entity name: " + s + ", class1: " + String.valueOf(mapClassByName.get(s)) + ", class2: " + String.valueOf(oclass));
            }
            mapIdByClass.put(oclass, i2);
            mapIdByName.put(s, i2);
            mapClassByName.put(s, oclass);
        }
    }
}

