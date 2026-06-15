/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.params.provider;

import org.apiguardian.api.API;

@API(status=API.Status.INTERNAL, since="5.7")
public final class NullEnum
extends Enum<NullEnum> {
    private static final /* synthetic */ NullEnum[] $VALUES;

    public static NullEnum[] values() {
        return (NullEnum[])$VALUES.clone();
    }

    public static NullEnum valueOf(String name) {
        return Enum.valueOf(NullEnum.class, name);
    }

    private static /* synthetic */ NullEnum[] $values() {
        return new NullEnum[0];
    }

    static {
        $VALUES = NullEnum.$values();
    }
}

