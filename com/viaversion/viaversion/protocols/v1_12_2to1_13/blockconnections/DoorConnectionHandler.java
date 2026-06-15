/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.BlockFace;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.ConnectionData;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.blockconnections.ConnectionHandler;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@NestMembers(value={DoorData.class})
public class DoorConnectionHandler
implements ConnectionHandler {
    private static final Int2ObjectMap<DoorData> DOOR_DATA_MAP = new Int2ObjectOpenHashMap<DoorData>();
    private static final Int2IntMap CONNECTED_STATES = new Int2IntOpenHashMap();

    static ConnectionData.ConnectorInitAction init() {
        List<String> baseDoors = Arrays.asList("minecraft:oak_door", "minecraft:birch_door", "minecraft:jungle_door", "minecraft:dark_oak_door", "minecraft:acacia_door", "minecraft:spruce_door", "minecraft:iron_door");
        DoorConnectionHandler connectionHandler = new DoorConnectionHandler();
        return blockData -> {
            int type = baseDoors.indexOf(blockData.getMinecraftKey());
            if (type == -1) {
                return;
            }
            int id = blockData.getSavedBlockStateId();
            DoorData doorData = new DoorData(blockData.getValue("half").equals("lower"), blockData.getValue("hinge").equals("right"), blockData.getValue("powered").equals("true"), blockData.getValue("open").equals("true"), BlockFace.valueOf(blockData.getValue("facing").toUpperCase(Locale.ROOT)), type);
            DOOR_DATA_MAP.put(id, doorData);
            CONNECTED_STATES.put(DoorConnectionHandler.getStates(doorData), id);
            ConnectionData.connectionHandlerMap.put(id, (ConnectionHandler)connectionHandler);
        };
    }

    private static short getStates(DoorData doorData) {
        short s = 0;
        if (doorData.lower()) {
            s = (short)(s | 1);
        }
        if (doorData.open()) {
            s = (short)(s | 2);
        }
        if (doorData.powered()) {
            s = (short)(s | 4);
        }
        if (doorData.rightHinge()) {
            s = (short)(s | 8);
        }
        s = (short)(s | doorData.facing().ordinal() << 4);
        s = (short)(s | (doorData.type() & 7) << 6);
        return s;
    }

    @Override
    public int connect(UserConnection user, BlockPosition position, int blockState) {
        DoorData doorData = (DoorData)DOOR_DATA_MAP.get(blockState);
        if (doorData == null) {
            return blockState;
        }
        int s = 0;
        s = (short)(s | (doorData.type() & 7) << 6);
        if (doorData.lower()) {
            DoorData upperHalf = (DoorData)DOOR_DATA_MAP.get(this.getBlockData(user, position.getRelative(BlockFace.TOP)));
            if (upperHalf == null) {
                return blockState;
            }
            s = (short)(s | 1);
            if (doorData.open()) {
                s = (short)(s | 2);
            }
            if (upperHalf.powered()) {
                s = (short)(s | 4);
            }
            if (upperHalf.rightHinge()) {
                s = (short)(s | 8);
            }
            s = (short)(s | doorData.facing().ordinal() << 4);
        } else {
            DoorData lowerHalf = (DoorData)DOOR_DATA_MAP.get(this.getBlockData(user, position.getRelative(BlockFace.BOTTOM)));
            if (lowerHalf == null) {
                return blockState;
            }
            if (lowerHalf.open()) {
                s = (short)(s | 2);
            }
            if (doorData.powered()) {
                s = (short)(s | 4);
            }
            if (doorData.rightHinge()) {
                s = (short)(s | 8);
            }
            s = (short)(s | lowerHalf.facing().ordinal() << 4);
        }
        return CONNECTED_STATES.getOrDefault(s, blockState);
    }

    @RecordComponents(value={@RecordComponents.Value(name="lower", type=boolean.class), @RecordComponents.Value(name="rightHinge", type=boolean.class), @RecordComponents.Value(name="powered", type=boolean.class), @RecordComponents.Value(name="open", type=boolean.class), @RecordComponents.Value(name="facing", type=BlockFace.class), @RecordComponents.Value(name="type", type=int.class)})
    @NestHost(value=DoorConnectionHandler.class)
    private static final class DoorData
    extends J_L_Record {
        private final boolean lower;
        private final boolean rightHinge;
        private final boolean powered;
        private final boolean open;
        private final BlockFace facing;
        private final int type;

        DoorData(boolean lower, boolean rightHinge, boolean powered, boolean open, BlockFace facing, int type) {
            this.lower = lower;
            this.rightHinge = rightHinge;
            this.powered = powered;
            this.open = open;
            this.facing = facing;
            this.type = type;
        }

        @Override
        public final String toString() {
            return DoorData.jvmdowngrader$toString$toString(this);
        }

        @Override
        public final int hashCode() {
            return DoorData.jvmdowngrader$hashCode$hashCode(this);
        }

        @Override
        public final boolean equals(Object o) {
            return DoorData.jvmdowngrader$equals$equals(this, o);
        }

        public boolean lower() {
            return this.lower;
        }

        public boolean rightHinge() {
            return this.rightHinge;
        }

        public boolean powered() {
            return this.powered;
        }

        public boolean open() {
            return this.open;
        }

        public BlockFace facing() {
            return this.facing;
        }

        public int type() {
            return this.type;
        }

        private static /* synthetic */ String jvmdowngrader$toString$toString(DoorData doorData) {
            DoorData doorData2 = doorData;
            return "DoorConnectionHandler$DoorData[" + "lower=" + doorData.lower + ", " + "rightHinge=" + doorData.rightHinge + ", " + "powered=" + doorData.powered + ", " + "open=" + doorData.open + ", " + "facing=" + (Object)((Object)doorData.facing) + ", " + "type=" + doorData.type + "]";
        }

        private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(DoorData doorData) {
            Object[] objectArray = new Object[]{doorData.lower, doorData.rightHinge, doorData.powered, doorData.open, doorData.facing, doorData.type};
            return Arrays.hashCode(objectArray);
        }

        private static /* synthetic */ boolean jvmdowngrader$equals$equals(DoorData doorData, Object object) {
            if (doorData == object) {
                return true;
            }
            if (object != null && object instanceof DoorData) {
                DoorData doorData2 = (DoorData)object;
                if (doorData.lower == doorData2.lower && doorData.rightHinge == doorData2.rightHinge && doorData.powered == doorData2.powered && doorData.open == doorData2.open && Objects.equals((Object)doorData.facing, (Object)doorData2.facing) && doorData.type == doorData2.type) {
                    return true;
                }
            }
            return false;
        }
    }
}

