/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.augustus.values;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AbstractAugustusValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusUtilsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B;\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J8\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0005H\u0016JH\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J@\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0017H\u0016J \u0010!\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0017H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006#"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AugustusGroupValueComponent;", "Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AbstractAugustusValueComponent;", "Lnet/ccbluex/avocado/config/Value;", "value", "marginLeft", "", "children", "", "groupName", "", "<init>", "(Lnet/ccbluex/avocado/config/Value;FLjava/util/List;Ljava/lang/String;)V", "isOpen", "", "()Z", "setOpen", "(Z)V", "drawValueName", "", "x", "y", "drawValue", "mouseX", "", "mouseY", "x2", "y2", "mouseClickMove", "clickedMouseButton", "timeSinceLastClick", "", "mouseClicked", "mouseButton", "mouseReleased", "state", "Avocado"})
@SourceDebugExtension(value={"SMAP\nAugustusGroupValueComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AugustusGroupValueComponent.kt\nnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AugustusGroupValueComponent\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,85:1\n774#2:86\n865#2,2:87\n774#2:89\n865#2,2:90\n774#2:92\n865#2,2:93\n1863#2,2:95\n*S KotlinDebug\n*F\n+ 1 AugustusGroupValueComponent.kt\nnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AugustusGroupValueComponent\n*L\n28#1:86\n28#1:87,2\n46#1:89\n46#1:90,2\n71#1:92\n71#1:93,2\n82#1:95,2\n*E\n"})
public final class AugustusGroupValueComponent
extends AbstractAugustusValueComponent<Value<?>> {
    private float marginLeft;
    @NotNull
    private final List<AbstractAugustusValueComponent<?>> children;
    @NotNull
    private final String groupName;
    private boolean isOpen;

    public AugustusGroupValueComponent(@NotNull Value<?> value, float marginLeft, @NotNull List<? extends AbstractAugustusValueComponent<?>> children2, @NotNull String groupName) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(children2, "children");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        super(value);
        this.marginLeft = marginLeft;
        this.children = children2;
        this.groupName = groupName;
    }

    public /* synthetic */ AugustusGroupValueComponent(Value value, float f, List list, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            f = 8.0f;
        }
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            string = value.getName();
        }
        this(value, f, list, string);
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    public final void setOpen(boolean bl) {
        this.isOpen = bl;
    }

    @Override
    public void drawValueName(float x, float y) {
        String arrow = this.isOpen ? "\u25bc" : "\u25b6";
        this.getFont().drawString(arrow + " " + this.groupName, x, y, new Color(200, 200, 200).getRGB());
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public float drawValue(int mouseX, int mouseY, float x, float y, float x2, float y2) {
        float valueY = (float)this.getFont().getFontHeight() + 5.0f;
        if (this.isOpen) {
            void $this$filterTo$iv$iv;
            Iterable $this$filter$iv = this.children;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                AbstractAugustusValueComponent it = (AbstractAugustusValueComponent)element$iv$iv;
                boolean bl = false;
                if (!((Value)it.getValue()).shouldRender()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List filtered = (List)destination$iv$iv;
            for (AbstractAugustusValueComponent component : filtered) {
                component.drawValueName(x + this.marginLeft, y + valueY);
                valueY += component.drawValue(mouseX, mouseY, x + this.marginLeft, y + valueY, x2, y2 - (float)6);
            }
        }
        return valueY;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public float mouseClickMove(int mouseX, int mouseY, float x, float y, float x2, float y2, int clickedMouseButton, long timeSinceLastClick) {
        float valueY = (float)this.getFont().getFontHeight() + 5.0f;
        if (this.isOpen) {
            void $this$filterTo$iv$iv;
            Iterable $this$filter$iv = this.children;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                AbstractAugustusValueComponent it = (AbstractAugustusValueComponent)element$iv$iv;
                boolean bl = false;
                if (!((Value)it.getValue()).shouldRender()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List filtered = (List)destination$iv$iv;
            for (AbstractAugustusValueComponent component : filtered) {
                float inc = component.mouseClickMove(mouseX, mouseY, x + this.marginLeft, y + valueY, x2, y2, clickedMouseButton, timeSinceLastClick);
                if (inc == 0.0f) {
                    return 0.0f;
                }
                valueY += inc;
            }
        }
        return valueY;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public float mouseClicked(int mouseX, int mouseY, float x, float y, float x2, float y2, int mouseButton) {
        String arrow = this.isOpen ? "\u25bc" : "\u25b6";
        int labelWidth = this.getFont().getStringWidth(arrow + " " + this.groupName);
        if (AugustusUtilsKt.isHover(mouseX, mouseY, x, y, x + (float)labelWidth, y + (float)this.getFont().getFontHeight()) && mouseButton == 0) {
            this.isOpen = !this.isOpen;
            return 0.0f;
        }
        float valueY = (float)this.getFont().getFontHeight() + 5.0f;
        if (this.isOpen) {
            void $this$filterTo$iv$iv;
            Iterable $this$filter$iv = this.children;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                AbstractAugustusValueComponent it = (AbstractAugustusValueComponent)element$iv$iv;
                boolean bl = false;
                if (!((Value)it.getValue()).shouldRender()) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            List filtered = (List)destination$iv$iv;
            for (AbstractAugustusValueComponent component : filtered) {
                float inc = component.mouseClicked(mouseX, mouseY, x + this.marginLeft, y + valueY, x2, y2, mouseButton);
                if (inc == 0.0f) {
                    return 0.0f;
                }
                valueY += inc;
            }
        }
        return valueY;
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int state) {
        Iterable $this$forEach$iv = this.children;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            AbstractAugustusValueComponent it = (AbstractAugustusValueComponent)element$iv;
            boolean bl = false;
            it.mouseReleased(mouseX, mouseY, state);
        }
    }
}

