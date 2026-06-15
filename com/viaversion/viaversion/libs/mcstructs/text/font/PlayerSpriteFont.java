/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.mcstructs.text.font;

import com.viaversion.viaversion.libs.mcstructs.converter.SerializedData;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import com.viaversion.viaversion.libs.mcstructs.text.font.FontDescription;
import lombok.Generated;

public class PlayerSpriteFont
implements FontDescription {
    private SerializedData<?> profile;
    private boolean hat;

    public String toString() {
        return ToString.of(this).add("profile", this.profile).add("hat", this.hat).toString();
    }

    @Generated
    public SerializedData<?> getProfile() {
        return this.profile;
    }

    @Generated
    public boolean isHat() {
        return this.hat;
    }

    @Generated
    public void setProfile(SerializedData<?> profile) {
        this.profile = profile;
    }

    @Generated
    public void setHat(boolean hat) {
        this.hat = hat;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PlayerSpriteFont)) {
            return false;
        }
        PlayerSpriteFont other = (PlayerSpriteFont)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isHat() != other.isHat()) {
            return false;
        }
        SerializedData<?> this$profile = this.getProfile();
        SerializedData<?> other$profile = other.getProfile();
        return !(this$profile == null ? other$profile != null : !((Object)this$profile).equals(other$profile));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof PlayerSpriteFont;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result2 = 1;
        result2 = result2 * 59 + (this.isHat() ? 79 : 97);
        SerializedData<?> $profile = this.getProfile();
        result2 = result2 * 59 + ($profile == null ? 43 : ((Object)$profile).hashCode());
        return result2;
    }

    @Generated
    public PlayerSpriteFont() {
    }

    @Generated
    public PlayerSpriteFont(SerializedData<?> profile, boolean hat) {
        this.profile = profile;
        this.hat = hat;
    }
}

