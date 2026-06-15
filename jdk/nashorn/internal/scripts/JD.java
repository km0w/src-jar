/*
 * Decompiled with CFR 0.152.
 */
package jdk.nashorn.internal.scripts;

import jdk.nashorn.internal.runtime.PropertyMap;
import jdk.nashorn.internal.runtime.ScriptObject;

public class JD
extends ScriptObject {
    private static final PropertyMap map$ = PropertyMap.newMap(JD.class);

    public static PropertyMap getInitialMap() {
        return map$;
    }

    public JD(PropertyMap map2) {
        super(map2);
    }

    public JD(ScriptObject proto) {
        super(proto, JD.getInitialMap());
    }

    public JD(PropertyMap map2, long[] primitiveSpill, Object[] objectSpill) {
        super(map2, primitiveSpill, objectSpill);
    }

    public static ScriptObject allocate(PropertyMap map2) {
        return new JD(map2);
    }
}

