/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft.item.data;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.minecraft.item.data.EnumTypes;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import xyz.wagyourtail.jvmdg.j11.NestMembers;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="type", type=int.class), @RecordComponents.Value(name="duration", type=int.class)})
@NestMembers(value={1.class})
public final class SwingAnimation
extends J_L_Record {
    private final int type;
    private final int duration;
    private static final int DEFAULT_TYPE = EnumTypes.SWING_ANIMATION.idFromName("whack");
    public static final Type<SwingAnimation> TYPE = new Type<SwingAnimation>(SwingAnimation.class){

        @Override
        public SwingAnimation read(ByteBuf buffer) {
            int type = Types.VAR_INT.readPrimitive(buffer);
            int duration = Types.VAR_INT.readPrimitive(buffer);
            return new SwingAnimation(type, duration);
        }

        @Override
        public void write(ByteBuf buffer, SwingAnimation value) {
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$get$type());
            Types.VAR_INT.writePrimitive(buffer, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$get$duration());
        }

        @Override
        public void write(Ops ops, SwingAnimation value) {
            ops.writeMap(map2 -> map2.writeOptional("type", EnumTypes.SWING_ANIMATION, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$get$type(), DEFAULT_TYPE).writeOptional("duration", Types.INT, value.jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$get$duration(), 6));
        }
    };

    public SwingAnimation(int type, int duration) {
        this.type = type;
        this.duration = duration;
    }

    @Override
    public final String toString() {
        return SwingAnimation.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return SwingAnimation.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return SwingAnimation.jvmdowngrader$equals$equals(this, o);
    }

    public int type() {
        return this.type;
    }

    public int duration() {
        return this.duration;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(SwingAnimation swingAnimation) {
        SwingAnimation swingAnimation2 = swingAnimation;
        return "SwingAnimation[" + "type=" + swingAnimation.type + ", " + "duration=" + swingAnimation.duration + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(SwingAnimation swingAnimation) {
        Object[] objectArray = new Object[]{swingAnimation.type, swingAnimation.duration};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(SwingAnimation swingAnimation, Object object) {
        if (swingAnimation == object) {
            return true;
        }
        if (object != null && object instanceof SwingAnimation) {
            SwingAnimation swingAnimation2 = (SwingAnimation)object;
            if (swingAnimation.type == swingAnimation2.type && swingAnimation.duration == swingAnimation2.duration) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$get$duration() {
        return this.duration;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$set$duration(int n) {
        this.duration = n;
    }

    public static /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$set$DEFAULT_TYPE(int n) {
        DEFAULT_TYPE = n;
    }

    public /* synthetic */ int jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$get$type() {
        return this.type;
    }

    public /* synthetic */ void jvmdowngrader$nest$com_viaversion_viaversion_api_minecraft_item_data_SwingAnimation$set$type(int n) {
        this.type = n;
    }
}

