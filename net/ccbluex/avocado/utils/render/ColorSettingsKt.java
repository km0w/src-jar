/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.utils.render.ColorSettingsFloat;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005\u00a8\u0006\u0006"}, d2={"toColorArray", "", "", "Lnet/ccbluex/avocado/utils/render/ColorSettingsFloat;", "max", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nColorSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1557#2:92\n1628#2,3:93\n*S KotlinDebug\n*F\n+ 1 ColorSettings.kt\nnet/ccbluex/avocado/utils/render/ColorSettingsKt\n*L\n82#1:92\n82#1:93,3\n*E\n"})
public final class ColorSettingsKt {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final List<float[]> toColorArray(@NotNull List<ColorSettingsFloat> $this$toColorArray, int max) {
        void $this$mapTo$iv$iv;
        Intrinsics.checkNotNullParameter($this$toColorArray, "<this>");
        Iterable $this$map$iv = RangesKt.until(0, max);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        boolean $i$f$mapTo = false;
        Iterator iterator2 = $this$mapTo$iv$iv.iterator();
        while (iterator2.hasNext()) {
            void it;
            int item$iv$iv;
            int n = item$iv$iv = ((IntIterator)iterator2).nextInt();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Color colors = $this$toColorArray.get((int)it).getColor();
            float[] fArray = new float[]{(float)colors.getRed() / 255.0f, (float)colors.getGreen() / 255.0f, (float)colors.getBlue() / 255.0f, 1.0f};
            collection.add(fArray);
        }
        return (List)destination$iv$iv;
    }
}

