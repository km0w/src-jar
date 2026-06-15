/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viabackwards.protocol.v1_19to1_18_2.storage;

import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import java.util.UUID;

public final class StoredPainting
implements StorableObject {
    private final int entityId;
    private final UUID uuid;
    private final BlockPosition position;
    private final byte direction;
    private int type;

    public StoredPainting(int entityId, UUID uuid, BlockPosition position, byte direction) {
        this.entityId = entityId;
        this.uuid = uuid;
        this.position = position;
        this.direction = direction;
    }

    public StoredPainting(int entityId, UUID uuid, BlockPosition position, int direction) {
        this(entityId, uuid, position, StoredPainting.to2dDirection(direction));
    }

    private static byte to2dDirection(int direction) {
        byte by;
        switch (direction) {
            case 0: 
            case 1: {
                by = -1;
                break;
            }
            case 2: {
                by = 2;
                break;
            }
            case 3: {
                by = 0;
                break;
            }
            case 4: {
                by = 1;
                break;
            }
            case 5: {
                by = 3;
                break;
            }
            default: {
                throw new IllegalArgumentException(StoredPainting.jvmdowngrader$concat$to2dDirection$1(direction));
            }
        }
        return by;
    }

    public int entityId() {
        return this.entityId;
    }

    public UUID uuid() {
        return this.uuid;
    }

    public BlockPosition position() {
        return this.position;
    }

    public byte direction() {
        return this.direction;
    }

    public int type() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    private static /* synthetic */ String jvmdowngrader$concat$to2dDirection$1(int n) {
        return "Invalid direction: " + n;
    }
}

