/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.font;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/ui/font/FontInfo;", "", "name", "", "size", "", "isCustom", "", "<init>", "(Ljava/lang/String;IZ)V", "getName", "()Ljava/lang/String;", "getSize", "()I", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "Avocado"})
public final class FontInfo {
    @NotNull
    private final String name;
    private final int size;
    private final boolean isCustom;

    public FontInfo(@NotNull String name, int size, boolean isCustom) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.size = size;
        this.isCustom = isCustom;
    }

    public /* synthetic */ FontInfo(String string, int n, boolean bl, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            n = -1;
        }
        if ((n2 & 4) != 0) {
            bl = false;
        }
        this(string, n, bl);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getSize() {
        return this.size;
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final int component2() {
        return this.size;
    }

    public final boolean component3() {
        return this.isCustom;
    }

    @NotNull
    public final FontInfo copy(@NotNull String name, int size, boolean isCustom) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new FontInfo(name, size, isCustom);
    }

    public static /* synthetic */ FontInfo copy$default(FontInfo fontInfo, String string, int n, boolean bl, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = fontInfo.name;
        }
        if ((n2 & 2) != 0) {
            n = fontInfo.size;
        }
        if ((n2 & 4) != 0) {
            bl = fontInfo.isCustom;
        }
        return fontInfo.copy(string, n, bl);
    }

    @NotNull
    public String toString() {
        return "FontInfo(name=" + this.name + ", size=" + this.size + ", isCustom=" + this.isCustom + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.size);
        result2 = result2 * 31 + Boolean.hashCode(this.isCustom);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FontInfo)) {
            return false;
        }
        FontInfo fontInfo = (FontInfo)other;
        if (!Intrinsics.areEqual(this.name, fontInfo.name)) {
            return false;
        }
        if (this.size != fontInfo.size) {
            return false;
        }
        return this.isCustom == fontInfo.isCustom;
    }
}

