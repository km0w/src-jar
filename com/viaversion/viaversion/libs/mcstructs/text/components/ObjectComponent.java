/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.mcstructs.text.components;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.libs.mcstructs.converter.SerializedData;
import com.viaversion.viaversion.libs.mcstructs.converter.impl.v1_21_5.NbtConverter_v1_21_5;
import com.viaversion.viaversion.libs.mcstructs.converter.model.Result;
import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import com.viaversion.viaversion.libs.mcstructs.text.TextComponent;
import com.viaversion.viaversion.libs.mcstructs.text.font.AtlasSpriteFont;
import com.viaversion.viaversion.libs.mcstructs.text.font.FontDescription;
import com.viaversion.viaversion.libs.mcstructs.text.font.PlayerSpriteFont;
import lombok.Generated;

public class ObjectComponent
extends TextComponent {
    private ObjectInfo objectInfo;

    @Override
    public String asSingleString() {
        return this.objectInfo.getDescription();
    }

    @Override
    public TextComponent copy() {
        return new ObjectComponent(this.objectInfo);
    }

    @Override
    public String toString() {
        return ToString.of(this).put("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).put("style", this.getStyle(), style -> !style.isEmpty()).put("objectInfo", this.objectInfo).toString();
    }

    @Generated
    public ObjectInfo getObjectInfo() {
        return this.objectInfo;
    }

    @Generated
    public void setObjectInfo(ObjectInfo objectInfo) {
        this.objectInfo = objectInfo;
    }

    @Generated
    public ObjectComponent(ObjectInfo objectInfo) {
        this.objectInfo = objectInfo;
    }

    @Override
    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ObjectComponent)) {
            return false;
        }
        ObjectComponent other = (ObjectComponent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        ObjectInfo this$objectInfo = this.getObjectInfo();
        ObjectInfo other$objectInfo = other.getObjectInfo();
        return !(this$objectInfo == null ? other$objectInfo != null : !this$objectInfo.equals(other$objectInfo));
    }

    @Override
    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ObjectComponent;
    }

    @Override
    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result2 = super.hashCode();
        ObjectInfo $objectInfo = this.getObjectInfo();
        result2 = result2 * 59 + ($objectInfo == null ? 43 : $objectInfo.hashCode());
        return result2;
    }

    public static class PlayerSprite
    implements ObjectInfo {
        private SerializedData<?> profile;
        private boolean hat;

        @Override
        public FontDescription getUpdatedFont() {
            return new PlayerSpriteFont(this.profile, this.hat);
        }

        @Override
        public String getDescription() {
            String profileName = this.profile.convert(NbtConverter_v1_21_5.INSTANCE).map(tag -> (CompoundTag)tag).mapResult(compound -> {
                String name = compound.getString("name", null);
                return name == null ? Result.error("No name in profile") : Result.success(name);
            }).orElse(null);
            if (profileName == null) {
                return "[unknown player head]";
            }
            return "[" + profileName + " head]";
        }

        @Override
        public String toString() {
            return ToString.of(this).put("profile", this.profile).put("hat", this.hat).toString();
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
        public PlayerSprite(SerializedData<?> profile, boolean hat) {
            this.profile = profile;
            this.hat = hat;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof PlayerSprite)) {
                return false;
            }
            PlayerSprite other = (PlayerSprite)o;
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
            return other instanceof PlayerSprite;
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
    }

    public static class AtlasSprite
    implements ObjectInfo {
        public static final Identifier DEFAULT_ATLAS = Identifier.defaultNamespace("blocks");
        private Identifier atlas;
        private Identifier sprite;

        public AtlasSprite(Identifier sprite) {
            this.atlas = DEFAULT_ATLAS;
            this.sprite = sprite;
        }

        @Override
        public FontDescription getUpdatedFont() {
            return new AtlasSpriteFont(this.atlas, this.sprite);
        }

        @Override
        public String getDescription() {
            String shortSprite = Identifier.stripDefaultNamespace(this.sprite);
            if (this.atlas.equals(DEFAULT_ATLAS)) {
                return "[" + shortSprite + "]";
            }
            String shortAtlas = Identifier.stripDefaultNamespace(this.atlas);
            return "[" + shortAtlas + "@" + shortSprite + "]";
        }

        @Override
        public String toString() {
            return ToString.of(this).put("atlas", this.atlas).put("sprite", this.sprite).toString();
        }

        @Generated
        public Identifier getAtlas() {
            return this.atlas;
        }

        @Generated
        public Identifier getSprite() {
            return this.sprite;
        }

        @Generated
        public void setAtlas(Identifier atlas) {
            this.atlas = atlas;
        }

        @Generated
        public void setSprite(Identifier sprite) {
            this.sprite = sprite;
        }

        @Generated
        public AtlasSprite(Identifier atlas, Identifier sprite) {
            this.atlas = atlas;
            this.sprite = sprite;
        }

        @Generated
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof AtlasSprite)) {
                return false;
            }
            AtlasSprite other = (AtlasSprite)o;
            if (!other.canEqual(this)) {
                return false;
            }
            Identifier this$atlas = this.getAtlas();
            Identifier other$atlas = other.getAtlas();
            if (this$atlas == null ? other$atlas != null : !((Object)this$atlas).equals(other$atlas)) {
                return false;
            }
            Identifier this$sprite = this.getSprite();
            Identifier other$sprite = other.getSprite();
            return !(this$sprite == null ? other$sprite != null : !((Object)this$sprite).equals(other$sprite));
        }

        @Generated
        protected boolean canEqual(Object other) {
            return other instanceof AtlasSprite;
        }

        @Generated
        public int hashCode() {
            int PRIME = 59;
            int result2 = 1;
            Identifier $atlas = this.getAtlas();
            result2 = result2 * 59 + ($atlas == null ? 43 : ((Object)$atlas).hashCode());
            Identifier $sprite = this.getSprite();
            result2 = result2 * 59 + ($sprite == null ? 43 : ((Object)$sprite).hashCode());
            return result2;
        }
    }

    public static interface ObjectInfo {
        public FontDescription getUpdatedFont();

        public String getDescription();

        public String toString();
    }
}

