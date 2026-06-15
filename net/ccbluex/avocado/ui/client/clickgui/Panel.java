/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.module.modules.render.ClickGUI;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.clickgui.elements.Element;
import net.ccbluex.avocado.ui.client.clickgui.elements.ModuleElement;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u0005J\u0010\u0010)\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u0005J'\u00107\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010;J\u001e\u0010<\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005J\u001e\u0010=\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u0005J\u001e\u0010?\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\u0005J\u000e\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0005J\b\u0010D\u001a\u00020BH\u0002J\u0006\u0010E\u001a\u00020FJ\u0016\u0010G\u001a\u00020\n2\u0006\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0005J\b\u0010H\u001a\u00020\u0005H\u0016J\u0013\u0010I\u001a\u00020\n2\b\u0010J\u001a\u0004\u0018\u00010KH\u0096\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015R\u001a\u0010#\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u000e\u0010&\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010*\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001b\"\u0004\b,\u0010\u001dR\u0011\u0010-\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b.\u0010\u001bR\u001a\u0010/\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001b\"\u0004\b0\u0010\u001dR$\u00101\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u0010\u0015R\u000e\u00104\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u00105\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005@BX\u0082\u000e\u00a2\u0006\b\n\u0000\"\u0004\b6\u0010\u0015\u00a8\u0006L"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/Panel;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "name", "", "x", "", "y", "width", "height", "open", "", "elements", "", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/Element;", "<init>", "(Ljava/lang/String;IIIIZLjava/util/List;)V", "getName", "()Ljava/lang/String;", "getX", "()I", "setX", "(I)V", "getY", "setY", "getWidth", "getHeight", "getOpen", "()Z", "setOpen", "(Z)V", "getElements", "()Ljava/util/List;", "x2", "getX2", "setX2", "y2", "getY2", "setY2", "updatePos", "parseX", "value", "parseY", "drag", "getDrag", "setDrag", "scrollbar", "getScrollbar", "isVisible", "setVisible", "fade", "getFade", "setFade", "elementsHeight", "scroll", "setScroll", "drawScreenAndClick", "mouseX", "mouseY", "mouseButton", "(IILjava/lang/Integer;)Z", "mouseClicked", "mouseReleased", "button", "handleScroll", "wheel", "updateFade", "", "delta", "updateElementsHeight", "getVisibleRange", "Lkotlin/ranges/IntRange;", "isHovered", "hashCode", "equals", "other", "", "Avocado"})
@SourceDebugExtension(value={"SMAP\nPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Panel.kt\nnet/ccbluex/avocado/ui/client/clickgui/Panel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n808#2,11:211\n1872#2,3:223\n1755#2,3:226\n1755#2,3:229\n1#3:222\n*S KotlinDebug\n*F\n+ 1 Panel.kt\nnet/ccbluex/avocado/ui/client/clickgui/Panel\n*L\n42#1:211,11\n113#1:223,3\n153#1:226,3\n169#1:229,3\n*E\n"})
public final class Panel
implements MinecraftInstance {
    @NotNull
    private final String name;
    private int x;
    private int y;
    private final int width;
    private final int height;
    private boolean open;
    @NotNull
    private final List<Element> elements;
    private int x2;
    private int y2;
    private boolean updatePos;
    private boolean drag;
    private boolean isVisible;
    private int fade;
    private int elementsHeight;
    private int scroll;

    public Panel(@NotNull String name, int x, int y, int width, int height, boolean open, @NotNull List<? extends Element> elements) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.name = name;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.open = open;
        this.elements = elements;
        this.isVisible = true;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getX() {
        return this.x;
    }

    public final void setX(int n) {
        this.x = n;
    }

    public final int getY() {
        return this.y;
    }

    public final void setY(int n) {
        this.y = n;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getOpen() {
        return this.open;
    }

    public final void setOpen(boolean bl) {
        this.open = bl;
    }

    @NotNull
    public final List<Element> getElements() {
        return this.elements;
    }

    public final int getX2() {
        return this.x2;
    }

    public final void setX2(int n) {
        this.x2 = n;
    }

    public final int getY2() {
        return this.y2;
    }

    public final void setY2(int n) {
        this.y2 = n;
    }

    /*
     * WARNING - void declaration
     */
    public final int parseX(int value) {
        int n;
        if (!ClickGUI.INSTANCE.getPanelsForcedInBoundaries()) {
            return value;
        }
        if (this.open) {
            Object object;
            void $this$filterIsInstanceTo$iv$iv;
            Iterable $this$filterIsInstance$iv = this.elements;
            boolean $i$f$filterIsInstance = false;
            Object object2 = $this$filterIsInstance$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterIsInstanceTo = false;
            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                if (!(element$iv$iv instanceof ModuleElement)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            Iterator iterator2 = ((Iterable)((List)destination$iv$iv)).iterator();
            if (!iterator2.hasNext()) {
                object = null;
            } else {
                ModuleElement it = (ModuleElement)iterator2.next();
                boolean bl = false;
                object2 = it.getShowSettings() ? it.getSettingsWidth() : 0;
                while (iterator2.hasNext()) {
                    ModuleElement it2 = (ModuleElement)iterator2.next();
                    $i$a$-maxOfOrNull-Panel$parseX$settingsWidth$1 = false;
                    Comparable comparable = Integer.valueOf(it2.getShowSettings() ? it2.getSettingsWidth() : 0);
                    if (object2.compareTo(comparable) >= 0) continue;
                    object2 = comparable;
                }
                object = object2;
            }
            Integer n2 = (Integer)object;
            n = n2 != null ? n2 : 0;
        } else {
            n = 0;
        }
        int settingsWidth = n;
        return ClickGui.INSTANCE.clamp(value, 0, MathKt.roundToInt((float)new ScaledResolution(this.getMc()).getScaledWidth() / ClickGUI.INSTANCE.getScale() - (float)this.width - (float)settingsWidth));
    }

    public static /* synthetic */ int parseX$default(Panel panel, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = panel.x;
        }
        return panel.parseX(n);
    }

    public final int parseY(int value) {
        if (!ClickGUI.INSTANCE.getPanelsForcedInBoundaries()) {
            return value;
        }
        int yPos = this.height + 4;
        int panelHeight = this.height + this.fade;
        if (this.open) {
            for (Element element : this.elements) {
                int relativeSettingsHeight;
                if (!element.isVisible()) continue;
                if (element instanceof ModuleElement && ((ModuleElement)element).getShowSettings() && ((ModuleElement)element).getSettingsHeight() != 0 && (relativeSettingsHeight = yPos + ((ModuleElement)element).getSettingsHeight()) > panelHeight) {
                    panelHeight = relativeSettingsHeight;
                }
                yPos += element.getHeight() + 1;
            }
        }
        return ClickGui.INSTANCE.clamp(value, 0, MathKt.roundToInt((float)new ScaledResolution(this.getMc()).getScaledHeight() / ClickGUI.INSTANCE.getScale() - (float)panelHeight));
    }

    public static /* synthetic */ int parseY$default(Panel panel, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = panel.y;
        }
        return panel.parseY(n);
    }

    public final boolean getDrag() {
        return this.drag;
    }

    public final void setDrag(boolean bl) {
        this.drag = bl;
    }

    public final boolean getScrollbar() {
        return this.elements.size() > ClickGUI.INSTANCE.getMaxElements();
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setVisible(boolean bl) {
        this.isVisible = bl;
    }

    public final int getFade() {
        return this.fade;
    }

    public final void setFade(int value) {
        int parsed = ClickGui.INSTANCE.clamp(value, 0, this.elementsHeight);
        if (parsed != this.fade) {
            this.fade = parsed;
            this.x = Panel.parseX$default(this, 0, 1, null);
            this.y = Panel.parseY$default(this, 0, 1, null);
        }
    }

    private final void setScroll(int value) {
        int hiddenCount = this.elements.size() - ClickGUI.INSTANCE.getMaxElements();
        this.scroll = hiddenCount > 0 ? Math.min(hiddenCount, RangesKt.coerceAtLeast(value, 0)) : 0;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean drawScreenAndClick(int mouseX, int mouseY, @Nullable Integer mouseButton) {
        if (!this.isVisible) {
            return false;
        }
        this.updateElementsHeight();
        if (this.drag) {
            this.x = this.parseX(this.x2 + mouseX);
            this.y = this.parseY(this.y2 + mouseY);
        }
        Avocado.INSTANCE.getClickGui().getStyle().drawPanel(mouseX, mouseY, this);
        int yPos = 0;
        yPos = this.y + this.height - 2;
        IntRange visibleRange = this.getVisibleRange();
        Iterable $this$forEachIndexed$iv = this.elements;
        boolean $i$f$forEachIndexed = false;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            void element;
            int n;
            if ((n = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Element element2 = (Element)item$iv;
            int index = n;
            boolean bl = false;
            int n2 = visibleRange.getFirst();
            boolean bl2 = index <= visibleRange.getLast() ? n2 <= index : false;
            if (bl2) {
                element.setVisible(true);
                element.setLocation(this.x, yPos);
                element.setWidth(this.width);
                if (yPos <= this.y + this.fade && element.drawScreenAndClick(mouseX, mouseY, mouseButton)) {
                    this.updatePos = true;
                    return true;
                }
                yPos += element.getHeight() + 1;
                element.setVisible(true);
                continue;
            }
            element.setVisible(false);
        }
        if (this.updatePos) {
            this.x = Panel.parseX$default(this, 0, 1, null);
            this.y = Panel.parseY$default(this, 0, 1, null);
            this.updatePos = false;
        }
        return false;
    }

    public static /* synthetic */ boolean drawScreenAndClick$default(Panel panel, int n, int n2, Integer n3, int n4, Object object) {
        if ((n4 & 4) != 0) {
            n3 = null;
        }
        return panel.drawScreenAndClick(n, n2, n3);
    }

    public final boolean mouseClicked(int mouseX, int mouseY, int mouseButton) {
        boolean bl;
        block6: {
            if (!this.isVisible) {
                return false;
            }
            if (mouseButton == 1 && this.isHovered(mouseX, mouseY)) {
                this.open = !this.open;
                Avocado.INSTANCE.getClickGui().getStyle().showSettingsSound();
                return true;
            }
            Iterable $this$any$iv = this.elements;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Element it = (Element)element$iv;
                    boolean bl2 = false;
                    if (!(it.getY() <= this.y + this.fade && it.mouseClicked(mouseX, mouseY, mouseButton))) continue;
                    bl = true;
                    break block6;
                }
                bl = false;
            }
        }
        if (bl) {
            this.updatePos = true;
            return true;
        }
        return this.drawScreenAndClick(mouseX, mouseY, mouseButton);
    }

    public final boolean mouseReleased(int mouseX, int mouseY, int button) {
        boolean bl;
        block5: {
            if (!this.isVisible) {
                return false;
            }
            this.drag = false;
            if (!this.open) {
                return false;
            }
            Iterable $this$any$iv = this.elements;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Element it = (Element)element$iv;
                    boolean bl2 = false;
                    if (!(it.getY() <= this.y + this.fade && it.mouseReleased(mouseX, mouseY, button))) continue;
                    bl = true;
                    break block5;
                }
                bl = false;
            }
        }
        return bl;
    }

    public final boolean handleScroll(int mouseX, int mouseY, int wheel) {
        int n = this.x;
        boolean bl = mouseX <= this.x + this.width ? n <= mouseX : false;
        if (bl) {
            n = this.y;
            boolean bl2 = mouseY <= this.y + this.height + this.elementsHeight ? n <= mouseY : false;
            if (bl2) {
                if (wheel < 0) {
                    n = this.scroll;
                    this.setScroll(n + 1);
                } else {
                    n = this.scroll;
                    this.setScroll(n + -1);
                }
                return true;
            }
        }
        return false;
    }

    public final void updateFade(int delta) {
        this.setFade(this.fade + MathKt.roundToInt((this.open ? 0.4f : -0.4f) * (float)delta * ClickGUI.INSTANCE.getFadeSpeed()));
    }

    private final void updateElementsHeight() {
        int height = 0;
        int count2 = 0;
        for (Element element : this.elements) {
            if (count2 >= ClickGUI.INSTANCE.getMaxElements()) break;
            height += element.getHeight() + 1;
            ++count2;
        }
        this.elementsHeight = height;
    }

    @NotNull
    public final IntRange getVisibleRange() {
        int dropLastCount = this.elements.size() - ClickGUI.INSTANCE.getMaxElements() - this.scroll;
        return new IntRange(Math.max(this.scroll + Math.min(dropLastCount, 0), 0), CollectionsKt.getLastIndex(this.elements) - Math.max(dropLastCount, 0));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isHovered(int mouseX, int mouseY) {
        int n = this.x;
        if (mouseX > this.x + this.width) return false;
        if (n > mouseX) return false;
        boolean bl = true;
        if (!bl) return false;
        n = this.y;
        if (mouseY > this.y + this.height) return false;
        if (n > mouseY) return false;
        return true;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        return other instanceof Panel && Intrinsics.areEqual(((Panel)other).name, this.name);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }
}

