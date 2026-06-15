/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/features/module/Category;", "", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "COMBAT", "PLAYER", "MOVEMENT", "RENDER", "WORLD", "MISC", "EXPLOIT", "FUN", "iconResourceLocation", "Lnet/minecraft/util/ResourceLocation;", "getIconResourceLocation", "()Lnet/minecraft/util/ResourceLocation;", "Avocado"})
public final class Category
extends Enum<Category> {
    @NotNull
    private final String displayName;
    @NotNull
    private final ResourceLocation iconResourceLocation;
    public static final /* enum */ Category COMBAT = new Category("Combat");
    public static final /* enum */ Category PLAYER = new Category("Player");
    public static final /* enum */ Category MOVEMENT = new Category("Movement");
    public static final /* enum */ Category RENDER = new Category("Render");
    public static final /* enum */ Category WORLD = new Category("World");
    public static final /* enum */ Category MISC = new Category("Misc");
    public static final /* enum */ Category EXPLOIT = new Category("Exploit");
    public static final /* enum */ Category FUN = new Category("Fun");
    private static final /* synthetic */ Category[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private Category(String displayName) {
        this.displayName = displayName;
        String string = "Avocado".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
        String string2 = this.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
        this.iconResourceLocation = new ResourceLocation(string + "/tabgui/" + string2 + ".png");
    }

    @NotNull
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    public final ResourceLocation getIconResourceLocation() {
        return this.iconResourceLocation;
    }

    public static Category[] values() {
        return (Category[])$VALUES.clone();
    }

    public static Category valueOf(String value) {
        return Enum.valueOf(Category.class, value);
    }

    @NotNull
    public static EnumEntries<Category> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = categoryArray = new Category[]{Category.COMBAT, Category.PLAYER, Category.MOVEMENT, Category.RENDER, Category.WORLD, Category.MISC, Category.EXPLOIT, Category.FUN};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

