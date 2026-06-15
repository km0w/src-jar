/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j11.NestHost
 *  xyz.wagyourtail.jvmdg.j11.NestMembers
 */
package com.viaversion.viaversion.api.type.types.misc;

import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.codec.Ops;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.misc.HolderType;
import com.viaversion.viaversion.util.Key;
import io.netty.buffer.ByteBuf;
import xyz.wagyourtail.jvmdg.j11.NestHost;
import xyz.wagyourtail.jvmdg.j11.NestMembers;

@NestMembers(value={OptionalSoundEventType.class})
public final class SoundEventType
extends HolderType<SoundEvent> {
    public SoundEventType() {
        super(MappingData.MappingType.SOUND);
    }

    @Override
    public SoundEvent readDirect(ByteBuf buffer) {
        String identifier = (String)Types.STRING.read(buffer);
        Float fixedRange = (Float)Types.OPTIONAL_FLOAT.read(buffer);
        return new SoundEvent(identifier, fixedRange);
    }

    @Override
    public void writeDirect(ByteBuf buffer, SoundEvent value) {
        Types.STRING.write(buffer, value.identifier());
        Types.OPTIONAL_FLOAT.write(buffer, value.fixedRange());
    }

    @Override
    public void writeDirect(Ops ops, SoundEvent object) {
        ops.writeMap(map2 -> map2.write("sound_id", Types.IDENTIFIER, Key.of(object.identifier())).writeOptional("range", Types.FLOAT, object.fixedRange()));
    }

    @NestHost(value=SoundEventType.class)
    public static final class OptionalSoundEventType
    extends HolderType.OptionalHolderType<SoundEvent> {
        public OptionalSoundEventType() {
            super(Types.SOUND_EVENT);
        }
    }
}

