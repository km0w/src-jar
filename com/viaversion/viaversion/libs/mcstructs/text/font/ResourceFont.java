/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.mcstructs.text.font;

import com.viaversion.viaversion.libs.mcstructs.core.Identifier;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import com.viaversion.viaversion.libs.mcstructs.text.font.FontDescription;
import lombok.Generated;

public class ResourceFont
implements FontDescription {
    public Identifier id;

    public String toString() {
        return ToString.of(this).add("id", this.id).toString();
    }

    @Generated
    public Identifier getId() {
        return this.id;
    }

    @Generated
    public void setId(Identifier id) {
        this.id = id;
    }

    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ResourceFont)) {
            return false;
        }
        ResourceFont other = (ResourceFont)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Identifier this$id = this.getId();
        Identifier other$id = other.getId();
        return !(this$id == null ? other$id != null : !((Object)this$id).equals(other$id));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof ResourceFont;
    }

    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result2 = 1;
        Identifier $id = this.getId();
        result2 = result2 * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        return result2;
    }

    @Generated
    public ResourceFont() {
    }

    @Generated
    public ResourceFont(Identifier id) {
        this.id = id;
    }
}

