/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import java.util.Arrays;
import java.util.Collection;
import java.util.Locale;
import java.util.TreeSet;
import javax.imageio.ImageIO;
import javax.swing.filechooser.FileNameExtensionFilter;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/utils/io/FileFilters;", "", "<init>", "()V", "JAVASCRIPT", "Ljavax/swing/filechooser/FileNameExtensionFilter;", "TEXT", "IMAGE", "ALL_IMAGES", "SHADER", "ARCHIVE", "FONT", "Avocado"})
@SourceDebugExtension(value={"SMAP\nMiscUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiscUtils.kt\nnet/ccbluex/avocado/utils/io/FileFilters\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,201:1\n11500#2,3:202\n37#3,2:205\n*S KotlinDebug\n*F\n+ 1 MiscUtils.kt\nnet/ccbluex/avocado/utils/io/FileFilters\n*L\n187#1:202,3\n188#1:205,2\n*E\n"})
public final class FileFilters {
    @NotNull
    public static final FileFilters INSTANCE;
    @JvmField
    @NotNull
    public static final FileNameExtensionFilter JAVASCRIPT;
    @JvmField
    @NotNull
    public static final FileNameExtensionFilter TEXT;
    @JvmField
    @NotNull
    public static final FileNameExtensionFilter IMAGE;
    @JvmField
    @NotNull
    public static final FileNameExtensionFilter ALL_IMAGES;
    @JvmField
    @NotNull
    public static final FileNameExtensionFilter SHADER;
    @JvmField
    @NotNull
    public static final FileNameExtensionFilter ARCHIVE;
    @JvmField
    @NotNull
    public static final FileNameExtensionFilter FONT;

    private FileFilters() {
    }

    /*
     * WARNING - void declaration
     */
    static {
        String[] stringArray;
        void $this$mapTo$iv;
        INSTANCE = new FileFilters();
        Object[] objectArray = new String[]{"js"};
        JAVASCRIPT = new FileNameExtensionFilter("JavaScript Files", (String[])objectArray);
        objectArray = new String[]{"txt"};
        TEXT = new FileNameExtensionFilter("Text Files", (String[])objectArray);
        objectArray = new String[]{"png"};
        IMAGE = new FileNameExtensionFilter("Image Files (png)", (String[])objectArray);
        String[] stringArray2 = ImageIO.getReaderFormatNames();
        Intrinsics.checkNotNullExpressionValue(stringArray2, "getReaderFormatNames(...)");
        objectArray = stringArray2;
        Collection destination$iv = SetsKt.sortedSetOf(new String[0]);
        boolean $i$f$mapTo = false;
        for (void item$iv : $this$mapTo$iv) {
            void p0;
            stringArray = (String[])item$iv;
            Collection collection = destination$iv;
            boolean bl = false;
            boolean $i$f$ALL_IMAGES$stub_for_inlining = false;
            String string = p0.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toLowerCase(...)");
            collection.add(string);
        }
        TreeSet it = (TreeSet)destination$iv;
        boolean bl = false;
        Collection $this$toTypedArray$iv = it;
        boolean $i$f$toTypedArray = false;
        Collection thisCollection$iv = $this$toTypedArray$iv;
        stringArray = thisCollection$iv.toArray(new String[0]);
        ALL_IMAGES = new FileNameExtensionFilter("Image Files (" + CollectionsKt.joinToString$default(it, null, null, null, 0, null, null, 63, null), Arrays.copyOf(stringArray, stringArray.length));
        objectArray = new String[]{"frag", "glsl", "shader"};
        SHADER = new FileNameExtensionFilter("Shader Files (frag, glsl, shader)", (String[])objectArray);
        objectArray = new String[]{"zip"};
        ARCHIVE = new FileNameExtensionFilter("Archive Files (zip)", (String[])objectArray);
        objectArray = new String[]{"ttf", "otf"};
        FONT = new FileNameExtensionFilter("Font Files (ttf, otf)", (String[])objectArray);
    }
}

