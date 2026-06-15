/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.version.Ref
 *  xyz.wagyourtail.jvmdg.version.Stub
 */
package ViaVersion.xyz.wagyourtail.jvmdg.j9.stub.java_base;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import xyz.wagyourtail.jvmdg.version.Ref;
import xyz.wagyourtail.jvmdg.version.Stub;

public class J_U_Map {
    @Stub(ref=@Ref(value="Ljava/util/Map;"))
    public static <K, V> Map<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        HashMap<K, V> map2 = new HashMap<K, V>(J_U_Map.toExpectedSize(5));
        map2.put(k1, v1);
        map2.put(k2, v2);
        map2.put(k3, v3);
        map2.put(k4, v4);
        map2.put(k5, v5);
        return Collections.unmodifiableMap(map2);
    }

    private static int toExpectedSize(int elementCount) {
        assert (elementCount >= 0);
        return (int)((float)elementCount / 0.75f) + 1;
    }
}

