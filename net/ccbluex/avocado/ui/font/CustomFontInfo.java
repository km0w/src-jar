/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.font;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0017"}, d2={"Lnet/ccbluex/avocado/ui/font/CustomFontInfo;", "", "name", "", "fontFile", "fontSize", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getName", "()Ljava/lang/String;", "getFontFile", "getFontSize", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Avocado"})
public final class CustomFontInfo {
    @NotNull
    private final String name;
    @NotNull
    private final String fontFile;
    private final int fontSize;

    public CustomFontInfo(@NotNull String name, @NotNull String fontFile, int fontSize) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fontFile, "fontFile");
        this.name = name;
        this.fontFile = fontFile;
        this.fontSize = fontSize;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getFontFile() {
        return this.fontFile;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.fontFile;
    }

    public final int component3() {
        return this.fontSize;
    }

    @NotNull
    public final CustomFontInfo copy(@NotNull String name, @NotNull String fontFile, int fontSize) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(fontFile, "fontFile");
        return new CustomFontInfo(name, fontFile, fontSize);
    }

    public static /* synthetic */ CustomFontInfo copy$default(CustomFontInfo customFontInfo, String string, String string2, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = customFontInfo.name;
        }
        if ((n2 & 2) != 0) {
            string2 = customFontInfo.fontFile;
        }
        if ((n2 & 4) != 0) {
            n = customFontInfo.fontSize;
        }
        return customFontInfo.copy(string, string2, n);
    }

    @NotNull
    public String toString() {
        return "CustomFontInfo(name=" + this.name + ", fontFile=" + this.fontFile + ", fontSize=" + this.fontSize + ")";
    }

    public int hashCode() {
        int result2 = this.name.hashCode();
        result2 = result2 * 31 + this.fontFile.hashCode();
        result2 = result2 * 31 + Integer.hashCode(this.fontSize);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomFontInfo)) {
            return false;
        }
        CustomFontInfo customFontInfo = (CustomFontInfo)other;
        if (!Intrinsics.areEqual(this.name, customFontInfo.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.fontFile, customFontInfo.fontFile)) {
            return false;
        }
        return this.fontSize == customFontInfo.fontSize;
    }
}

