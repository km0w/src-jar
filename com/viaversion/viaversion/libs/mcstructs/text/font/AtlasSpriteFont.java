/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.mcstructs.text.font;

import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import com.viaversion.viaversion.libs.mcstructs.text.font.FontDescription;
import lombok.Generated;

public class AtlasSpriteFont
implements FontDescription {
    private Identifier atlasId;
    private Identifier spriteId;

    public String toString() {
        return ToString.of(this).add("atlasId", this.atlasId).add("spriteId", this.spriteId).toString();
    }

    @Generated
    public Identifier getAtlasId() {
        return this.atlasId;
    }

    @Generated
    public Identifier getSpriteId() {
        return this.spriteId;
    }

    @Generated
    public void setAtlasId(Identifier atlasId) {
        this.atlasId = atlasId;
    }

    @Generated
    public void setSpriteId(Identifier spriteId) {
        this.spriteId = spriteId;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AtlasSpriteFont)) {
            return false;
        }
        AtlasSpriteFont other = (AtlasSpriteFont)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Identifier this$atlasId = this.getAtlasId();
        Identifier other$atlasId = other.getAtlasId();
        if (this$atlasId == null ? other$atlasId != null : !((Object)this$atlasId).equals(other$atlasId)) {
            return false;
        }
        Identifier this$spriteId = this.getSpriteId();
        Identifier other$spriteId = other.getSpriteId();
        return !(this$spriteId == null ? other$spriteId != null : !((Object)this$spriteId).equals(other$spriteId));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof AtlasSpriteFont;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result2 = 1;
        Identifier $atlasId = this.getAtlasId();
        result2 = result2 * 59 + ($atlasId == null ? 43 : ((Object)$atlasId).hashCode());
        Identifier $spriteId = this.getSpriteId();
        result2 = result2 * 59 + ($spriteId == null ? 43 : ((Object)$spriteId).hashCode());
        return result2;
    }

    @Generated
    public AtlasSpriteFont() {
    }

    @Generated
    public AtlasSpriteFont(Identifier atlasId, Identifier spriteId) {
        this.atlasId = atlasId;
        this.spriteId = spriteId;
    }
}

