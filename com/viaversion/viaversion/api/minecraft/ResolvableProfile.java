/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.checkerframework.checker.nullness.qual.Nullable
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.minecraft;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.minecraft.GameProfile;
import java.util.Arrays;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.Nullable;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="profile", type=GameProfile.class), @RecordComponents.Value(name="bodyTexture", type=String.class), @RecordComponents.Value(name="capeTexture", type=String.class), @RecordComponents.Value(name="elytraTexture", type=String.class), @RecordComponents.Value(name="modelType", type=Integer.class)})
public final class ResolvableProfile
extends J_L_Record {
    private final GameProfile profile;
    private final @Nullable String bodyTexture;
    private final @Nullable String capeTexture;
    private final @Nullable String elytraTexture;
    private final @Nullable Integer modelType;

    public ResolvableProfile(GameProfile profile) {
        this(profile, null, null, null, null);
    }

    public ResolvableProfile(GameProfile profile, @Nullable String bodyTexture, @Nullable String capeTexture, @Nullable String elytraTexture, @Nullable Integer modelType) {
        this.profile = profile;
        this.bodyTexture = bodyTexture;
        this.capeTexture = capeTexture;
        this.elytraTexture = elytraTexture;
        this.modelType = modelType;
    }

    @Override
    public final String toString() {
        return ResolvableProfile.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return ResolvableProfile.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return ResolvableProfile.jvmdowngrader$equals$equals(this, o);
    }

    public GameProfile profile() {
        return this.profile;
    }

    public @Nullable String bodyTexture() {
        return this.bodyTexture;
    }

    public @Nullable String capeTexture() {
        return this.capeTexture;
    }

    public @Nullable String elytraTexture() {
        return this.elytraTexture;
    }

    public @Nullable Integer modelType() {
        return this.modelType;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(ResolvableProfile resolvableProfile) {
        ResolvableProfile resolvableProfile2 = resolvableProfile;
        return "ResolvableProfile[" + "profile=" + resolvableProfile.profile + ", " + "bodyTexture=" + resolvableProfile.bodyTexture + ", " + "capeTexture=" + resolvableProfile.capeTexture + ", " + "elytraTexture=" + resolvableProfile.elytraTexture + ", " + "modelType=" + resolvableProfile.modelType + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(ResolvableProfile resolvableProfile) {
        Object[] objectArray = new Object[]{resolvableProfile.profile, resolvableProfile.bodyTexture, resolvableProfile.capeTexture, resolvableProfile.elytraTexture, resolvableProfile.modelType};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(ResolvableProfile resolvableProfile, Object object) {
        if (resolvableProfile == object) {
            return true;
        }
        if (object != null && object instanceof ResolvableProfile) {
            ResolvableProfile resolvableProfile2 = (ResolvableProfile)object;
            if (Objects.equals(resolvableProfile.profile, resolvableProfile2.profile) && Objects.equals(resolvableProfile.bodyTexture, resolvableProfile2.bodyTexture) && Objects.equals(resolvableProfile.capeTexture, resolvableProfile2.capeTexture) && Objects.equals(resolvableProfile.elytraTexture, resolvableProfile2.elytraTexture) && Objects.equals(resolvableProfile.modelType, resolvableProfile2.modelType)) {
                return true;
            }
        }
        return false;
    }
}

