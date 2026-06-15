/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.version.Ref
 *  xyz.wagyourtail.jvmdg.version.Stub
 */
package ViaVersion.xyz.wagyourtail.jvmdg.j9.stub.java_base;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import xyz.wagyourtail.jvmdg.version.Ref;
import xyz.wagyourtail.jvmdg.version.Stub;

public class J_U_Set {
    @Stub(ref=@Ref(value="Ljava/util/Set;"))
    public static <E> Set<E> of() {
        return Collections.emptySet();
    }

    @Stub(ref=@Ref(value="Ljava/util/Set;"))
    public static <E> Set<E> of(E e1) {
        return Collections.singleton(e1);
    }

    @Stub(ref=@Ref(value="Ljava/util/Set;"))
    public static <E> Set<E> of(E e1, E e2, E e3, E e4, E e5) {
        return Collections.unmodifiableSet(new HashSet<Object>(Arrays.asList(e1, e2, e3, e4, e5)));
    }

    @Stub(ref=@Ref(value="Ljava/util/Set;"))
    public static <E> Set<E> of(E e1, E e2, E e3, E e4, E e5, E e6) {
        return Collections.unmodifiableSet(new HashSet<Object>(Arrays.asList(e1, e2, e3, e4, e5, e6)));
    }

    @SafeVarargs
    @Stub(ref=@Ref(value="Ljava/util/Set;"))
    public static <E> Set<E> of(E ... elements) {
        if (elements.length == 0) {
            return J_U_Set.of();
        }
        return Collections.unmodifiableSet(new HashSet<E>(Arrays.asList(elements)));
    }
}

