/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.designer;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.lang.invoke.LambdaMetafactory;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.modules.render.ClickGUI;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.clickgui.ClickGui;
import net.ccbluex.avocado.ui.client.clickgui.style.styles.AvocadoStyle;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.designer.GuiHudDesigner;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.ui.client.hud.element.Side;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.timing.WaitTickUtils;
import net.ccbluex.avocado.utils.ui.EditableText;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00011B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005J\u0018\u0010*\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0018\u0010+\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0018\u0010,\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0012\u0010-\u001a\u00020&2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030.J\u000e\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u001e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\nR\u001e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\nR\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0017X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "hudDesigner", "Lnet/ccbluex/avocado/ui/client/hud/designer/GuiHudDesigner;", "x", "", "y", "<init>", "(Lnet/ccbluex/avocado/ui/client/hud/designer/GuiHudDesigner;II)V", "getX", "()I", "setX", "(I)V", "getY", "setY", "value", "width", "getWidth", "height", "getHeight", "realHeight", "getRealHeight", "drag", "", "dragX", "dragY", "mouseDown", "rightMouseDown", "showConfirmation", "scroll", "create", "getCreate", "()Z", "setCreate", "(Z)V", "currentElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "drawPanel", "", "mouseX", "mouseY", "wheel", "drawCreate", "drawSelection", "drawEditor", "resetChosenText", "Lnet/ccbluex/avocado/config/Value;", "moveRGBAIndexBy", "delta", "ElementEditableText", "Avocado"})
@SourceDebugExtension(value={"SMAP\nEditorPanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorPanel.kt\nnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,941:1\n1755#2,3:942\n1863#2:945\n1864#2:947\n1872#2,3:952\n1#3:946\n37#4,2:948\n37#4,2:950\n*S KotlinDebug\n*F\n+ 1 EditorPanel.kt\nnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel\n*L\n136#1:942,3\n243#1:945\n243#1:947\n632#1:952,3\n303#1:948,2\n326#1:950,2\n*E\n"})
public final class EditorPanel
implements MinecraftInstance {
    @NotNull
    private final GuiHudDesigner hudDesigner;
    private int x;
    private int y;
    private int width;
    private int height;
    private int realHeight;
    private boolean drag;
    private int dragX;
    private int dragY;
    private boolean mouseDown;
    private boolean rightMouseDown;
    private boolean showConfirmation;
    private int scroll;
    private boolean create;
    @Nullable
    private Element currentElement;

    public EditorPanel(@NotNull GuiHudDesigner hudDesigner, int x, int y) {
        Intrinsics.checkNotNullParameter(hudDesigner, "hudDesigner");
        this.hudDesigner = hudDesigner;
        this.x = x;
        this.y = y;
        this.width = 80;
        this.height = 20;
        this.realHeight = 20;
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

    public final int getRealHeight() {
        return this.realHeight;
    }

    public final boolean getCreate() {
        return this.create;
    }

    public final void setCreate(boolean bl) {
        this.create = bl;
    }

    public final void drawPanel(int mouseX, int mouseY, int wheel) {
        boolean shouldScroll;
        this.drag(mouseX, mouseY);
        if (!Intrinsics.areEqual(this.currentElement, this.hudDesigner.getSelectedElement())) {
            this.scroll = 0;
        }
        this.currentElement = this.hudDesigner.getSelectedElement();
        int currMouseY = mouseY;
        boolean bl = shouldScroll = this.realHeight > 200;
        if (shouldScroll) {
            GL11.glPushMatrix();
            RenderUtils.INSTANCE.makeScissorBox(this.x, (float)this.y + 1.0f, (float)this.x + (float)this.width, (float)this.y + 200.0f);
            GL11.glEnable(3089);
            if (this.y + 200 < currMouseY) {
                currMouseY = -1;
            }
            if (Mouse.hasWheel()) {
                int n = this.x;
                boolean bl2 = mouseX <= this.x + this.width ? n <= mouseX : false;
                if (bl2) {
                    n = this.y;
                    boolean bl3 = currMouseY <= this.y + 200 ? n <= currMouseY : false;
                    if (bl3) {
                        if (wheel < 0 && -this.scroll + 205 <= this.realHeight) {
                            this.scroll -= 12;
                        } else if (wheel > 0) {
                            this.scroll += 12;
                            if (this.scroll > 0) {
                                this.scroll = 0;
                            }
                        }
                    }
                }
            }
        }
        RenderUtils.INSTANCE.drawRect(this.x, this.y + 12, this.x + this.width, this.y + this.realHeight, new Color(0, 0, 0, 150).getRGB());
        if (this.create) {
            this.drawCreate(mouseX, currMouseY);
        } else if (this.currentElement != null) {
            this.drawEditor(mouseX, currMouseY);
        } else {
            this.drawSelection(mouseX, currMouseY);
        }
        if (shouldScroll) {
            RenderUtils.INSTANCE.drawRect(this.x + this.width - 5, this.y + 15, this.x + this.width - 2, this.y + 197, new Color(41, 41, 41).getRGB());
            float v = (float)197 * ((float)(-this.scroll) / ((float)this.realHeight - 170.0f));
            RenderUtils.INSTANCE.drawRect((float)(this.x + this.width) - 5.0f, (float)(this.y + 15) + v, (float)(this.x + this.width) - 2.0f, (float)(this.y + 20) + v, new Color(37, 126, 255).getRGB());
            GL11.glDisable(3089);
            GL11.glPopMatrix();
        }
        this.mouseDown = Mouse.isButtonDown(0);
        this.rightMouseDown = Mouse.isButtonDown(1);
    }

    private final void drawCreate(int mouseX, int mouseY) {
        this.height = 15 + this.scroll;
        this.realHeight = 15;
        this.width = 90;
        for (Map.Entry entry : ((Map)HUD.INSTANCE.getELEMENTS()).entrySet()) {
            Class element = (Class)entry.getKey();
            ElementInfo info = (ElementInfo)entry.getValue();
            if (info.single()) {
                boolean bl;
                block13: {
                    Iterable $this$any$iv = HUD.INSTANCE.getElements();
                    boolean $i$f$any = false;
                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        bl = false;
                    } else {
                        for (Object element$iv : $this$any$iv) {
                            Element it = (Element)element$iv;
                            boolean bl2 = false;
                            if (!Intrinsics.areEqual(it.getClass(), element)) continue;
                            bl = true;
                            break block13;
                        }
                        bl = false;
                    }
                }
                if (bl) continue;
            }
            String name = info.name();
            Fonts.INSTANCE.getFontProductSans40().drawString(name, (float)this.x + 2.0f, (float)this.y + (float)this.height, Color.WHITE.getRGB());
            int stringWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(name) + 8;
            if (stringWidth > this.width) {
                this.width = stringWidth;
            }
            if (Mouse.isButtonDown(0) && !this.mouseDown) {
                int n = this.x;
                boolean bl = mouseX <= this.x + this.width ? n <= mouseX : false;
                if (bl) {
                    n = this.y + this.height;
                    boolean bl3 = mouseY <= this.y + this.height + 10 ? n <= mouseY : false;
                    if (bl3) {
                        try {
                            Element newElement = (Element)element.newInstance();
                            if (newElement.createElement()) {
                                Intrinsics.checkNotNull(newElement);
                                HUD.INSTANCE.addElement(newElement);
                            }
                        }
                        catch (InstantiationException e2) {
                            e2.printStackTrace();
                        }
                        catch (IllegalAccessException e3) {
                            e3.printStackTrace();
                        }
                        this.create = false;
                    }
                }
            }
            this.height += 10;
            this.realHeight += 10;
        }
        RenderUtils.INSTANCE.drawRect(this.x, this.y, this.x + this.width, this.y + 12, ClickGUI.INSTANCE.getGuiColor());
        float centerX = MathExtensionsKt.lerpWith(new IntRange(this.x, this.x + this.width), 0.5f);
        Fonts.INSTANCE.getFontProductSans40().drawCenteredString("\u00a7lCreate element", centerX, (float)this.y + 3.5f, Color.WHITE.getRGB());
    }

    /*
     * Unable to fully structure code
     */
    private final void drawSelection(int mouseX, int mouseY) {
        block14: {
            this.height = 15 + this.scroll;
            this.realHeight = 15;
            this.width = 120;
            Fonts.INSTANCE.getFontProductSans40().drawString("\u00a7lCreate element", (float)this.x + 2.0f, (float)this.y + (float)this.height, Color.WHITE.getRGB());
            if (Mouse.isButtonDown(0) && !this.mouseDown) {
                var3_3 = this.x;
                v0 = mouseX <= this.x + this.width ? var3_3 <= mouseX : false;
                if (v0 && mouseY >= this.y + this.height && mouseY <= this.y + this.height + 10) {
                    this.create = true;
                }
            }
            this.height += 10;
            this.realHeight += 10;
            Fonts.INSTANCE.getFontProductSans40().drawString("\u00a7lReset", (float)this.x + 2.0f, (float)this.y + (float)this.height, Color.WHITE.getRGB());
            if (Mouse.isButtonDown(0) && !this.mouseDown) {
                var3_3 = this.x;
                v1 = mouseX <= this.x + this.width ? var3_3 <= mouseX : false;
                if (v1) {
                    var3_3 = this.y + this.height;
                    v2 = mouseY <= this.y + this.height + 10 ? var3_3 <= mouseY : false;
                    if (v2) {
                        this.showConfirmation = true;
                    }
                }
            }
            this.height += 15;
            this.realHeight += 15;
            Fonts.INSTANCE.getFontProductSans40().drawString("\u00a7lAvailable Elements", (float)this.x + 2.0f, (float)this.y + (float)this.height, Color.WHITE.getRGB());
            this.height += 10;
            this.realHeight += 10;
            for (Element element : HUD.INSTANCE.getElements()) {
                Fonts.INSTANCE.getFontProductSans40().drawString(element.getName(), this.x + 2, this.y + this.height, Color.WHITE.getRGB());
                stringWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(element.getName()) + 8;
                if (this.width < stringWidth) {
                    this.width = stringWidth;
                }
                if (Mouse.isButtonDown(0) && !this.mouseDown) {
                    var6_8 = this.x;
                    v3 = mouseX <= this.x + this.width ? var6_8 <= mouseX : false;
                    if (v3) {
                        var6_8 = this.y + this.height;
                        v4 = mouseY <= this.y + this.height + 10 ? var6_8 <= mouseY : false;
                        if (v4) {
                            this.hudDesigner.setSelectedElement(element);
                        }
                    }
                }
                this.height += 10;
                this.realHeight += 10;
            }
            RenderUtils.INSTANCE.drawRect(this.x, this.y, this.x + this.width, this.y + 12, ClickGUI.INSTANCE.getGuiColor());
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            centerX = MathExtensionsKt.lerpWith(new IntRange(this.x, this.x + this.width), 0.5f);
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString("\u00a7lElement Editor", centerX, (float)this.y + 3.5f, Color.WHITE.getRGB());
            if (!this.showConfirmation) break block14;
            confirmationMessage = "Are you sure you want to reset?";
            textWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(confirmationMessage);
            dialogX = this.x;
            dialogX2 = this.x + textWidth;
            dialogY = this.y + this.height;
            padding = 5;
            dialogHeight = 30;
            centerDialogX = MathExtensionsKt.lerpWith(new IntRange(dialogX, dialogX2), 0.5f);
            RenderUtils.INSTANCE.drawRect(dialogX - padding, dialogY + 10, dialogX2 + padding, dialogY + dialogHeight + 10, new Color(0, 0, 0, 150).getRGB());
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString(confirmationMessage, centerDialogX, (float)dialogY + 12.0f, Color.WHITE.getRGB());
            var13_14 = new Pair[]{TuplesKt.to(TuplesKt.to("Yes", Color.GREEN), RangesKt.rangeTo(dialogX, centerDialogX)), TuplesKt.to(TuplesKt.to("No", Color.RED), RangesKt.rangeTo(centerDialogX, dialogX2))};
            buttonData = CollectionsKt.listOf(var13_14);
            answerButtonY = MathExtensionsKt.lerpWith(new IntRange(dialogY + 12 + Fonts.INSTANCE.getFontProductSans40().getHeight(), dialogY + dialogHeight + 10), 0.5f);
            buttonWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth("Yes");
            paddingY = buttonWidth / 2;
            $this$forEach$iv = buttonData;
            $i$f$forEach = false;
            for (T element$iv : $this$forEach$iv) {
                var20_23 = (Pair)element$iv;
                $i$a$-forEach-EditorPanel$drawSelection$1 = false;
                labelAndColor = (Pair)var20_23.component1();
                bounds = (ClosedFloatingPointRange)var20_23.component2();
                label = (String)labelAndColor.component1();
                color = (Color)labelAndColor.component2();
                buttonX = MathExtensionsKt.lerpWith(bounds, (Number)Float.valueOf(0.5f));
                var27_30 = buttonX - (float)buttonWidth;
                var28_31 = buttonX + (float)buttonWidth;
                var29_33 = mouseX;
                v5 = var27_30 <= var29_33 ? var29_33 <= var28_31 : false;
                if (!v5) ** GOTO lbl-1000
                var27_30 = answerButtonY - (float)paddingY;
                var28_31 = answerButtonY + (float)paddingY;
                var29_33 = mouseY;
                v6 = var27_30 <= var29_33 ? var29_33 <= var28_31 : false;
                if (v6) {
                    v7 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v7 = false;
                }
                isHovered = v7;
                var29_32 = color;
                var31_35 = answerButtonY + (float)paddingY;
                var32_36 = buttonX + (float)buttonWidth;
                var33_37 = answerButtonY - (float)paddingY;
                var34_38 = buttonX - (float)buttonWidth;
                var35_39 = RenderUtils.INSTANCE;
                $i$a$-let-EditorPanel$drawSelection$1$1 = false;
                v8 = var37_41 = isHovered != false ? it.darker() : it;
                Intrinsics.checkNotNullExpressionValue(v8, "let(...)");
                var35_39.drawRect(var34_38, var33_37, var32_36, var31_35, v8);
                Fonts.INSTANCE.getFontProductSans40().drawCenteredString(label, buttonX, answerButtonY - (float)2, Color.WHITE.getRGB(), true);
                if (!Mouse.isButtonDown(0) || this.mouseDown || !isHovered) continue;
                if (Intrinsics.areEqual(label, "Yes")) {
                    HUD.INSTANCE.setDefault();
                }
                this.showConfirmation = false;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void drawEditor(int mouseX, int mouseY) {
        this.height = this.scroll + 15;
        this.realHeight = 15;
        prevWidth = this.width;
        v0 = this.currentElement;
        if (v0 == null) {
            return;
        }
        element = v0;
        v1 = Fonts.INSTANCE.getFontProductSans40();
        var5_5 = "%.2f";
        var6_12 = new Object[]{element.getRenderX()};
        v2 = String.format(var5_5, Arrays.copyOf(var6_12, var6_12.length));
        Intrinsics.checkNotNullExpressionValue(v2, "format(...)");
        var5_5 = "%.2f";
        var6_12 = new Object[]{element.getX()};
        v3 = String.format(var5_5, Arrays.copyOf(var6_12, var6_12.length));
        Intrinsics.checkNotNullExpressionValue(v3, "format(...)");
        v1.drawString("X: " + v2 + " (" + v3 + ")", this.x + 2, this.y + this.height, Color.WHITE.getRGB());
        this.height += 10;
        this.realHeight += 10;
        v4 = Fonts.INSTANCE.getFontProductSans40();
        var5_5 = "%.2f";
        var6_12 = new Object[]{element.getRenderY()};
        v5 = String.format(var5_5, Arrays.copyOf(var6_12, var6_12.length));
        Intrinsics.checkNotNullExpressionValue(v5, "format(...)");
        var5_5 = "%.2f";
        var6_12 = new Object[]{element.getY()};
        v6 = String.format(var5_5, Arrays.copyOf(var6_12, var6_12.length));
        Intrinsics.checkNotNullExpressionValue(v6, "format(...)");
        v4.drawString("Y: " + v5 + " (" + v6 + ")", this.x + 2, this.y + this.height, Color.WHITE.getRGB());
        this.height += 10;
        this.realHeight += 10;
        v7 = Fonts.INSTANCE.getFontProductSans40();
        var5_5 = "%.2f";
        var6_12 = new Object[]{Float.valueOf(element.getScale())};
        v8 = String.format(var5_5, Arrays.copyOf(var6_12, var6_12.length));
        Intrinsics.checkNotNullExpressionValue(v8, "format(...)");
        v7.drawString("Scale: " + v8, this.x + 2, this.y + this.height, Color.WHITE.getRGB());
        this.height += 10;
        this.realHeight += 10;
        Fonts.INSTANCE.getFontProductSans40().drawString("H:", this.x + 2, this.y + this.height, Color.WHITE.getRGB());
        Fonts.INSTANCE.getFontProductSans40().drawString(element.getSide().getHorizontal().getSideName(), this.x + 12, this.y + this.height, Color.GRAY.getRGB());
        if (Mouse.isButtonDown(0) && !this.mouseDown) {
            var5_6 = this.x;
            v9 = mouseX <= this.x + this.width ? var5_6 <= mouseX : false;
            if (v9) {
                var5_6 = this.y + this.height;
                v10 = mouseY <= this.y + this.height + 10 ? var5_6 <= mouseY : false;
                if (v10) {
                    $this$toTypedArray$iv = Side.Horizontal.getEntries();
                    $i$f$toTypedArray = false;
                    thisCollection$iv = $this$toTypedArray$iv;
                    values = thisCollection$iv.toArray(new Side.Horizontal[0]);
                    currIndex = ArraysKt.indexOf(values, element.getSide().getHorizontal());
                    x = element.getRenderX();
                    element.getSide().setHorizontal(values[(currIndex + 1) % values.length]);
                    switch (WhenMappings.$EnumSwitchMapping$0[element.getSide().getHorizontal().ordinal()]) {
                        case 1: {
                            v11 = x;
                            break;
                        }
                        case 2: {
                            v11 = (double)(new ScaledResolution(this.getMc()).getScaledWidth() / 2) - x;
                            break;
                        }
                        case 3: {
                            v11 = (double)new ScaledResolution(this.getMc()).getScaledWidth() - x;
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    element.setX(v11);
                }
            }
        }
        this.height += 10;
        this.realHeight += 10;
        Fonts.INSTANCE.getFontProductSans40().drawString("V:", this.x + 2, this.y + this.height, Color.WHITE.getRGB());
        Fonts.INSTANCE.getFontProductSans40().drawString(element.getSide().getVertical().getSideName(), this.x + 12, this.y + this.height, Color.GRAY.getRGB());
        if (Mouse.isButtonDown(0) && !this.mouseDown) {
            values = this.x;
            v12 = mouseX <= this.x + this.width ? values <= mouseX : false;
            if (v12) {
                values = this.y + this.height;
                v13 = mouseY <= this.y + this.height + 10 ? values <= mouseY : false;
                if (v13) {
                    $this$toTypedArray$iv = Side.Vertical.getEntries();
                    $i$f$toTypedArray = false;
                    thisCollection$iv = $this$toTypedArray$iv;
                    values = thisCollection$iv.toArray(new Side.Vertical[0]);
                    currIndex = ArraysKt.indexOf(values, element.getSide().getVertical());
                    y = element.getRenderY();
                    element.getSide().setVertical(values[(currIndex + 1) % values.length]);
                    switch (WhenMappings.$EnumSwitchMapping$1[element.getSide().getVertical().ordinal()]) {
                        case 1: {
                            v14 = y;
                            break;
                        }
                        case 2: {
                            v14 = (double)(new ScaledResolution(this.getMc()).getScaledHeight() / 2) - y;
                            break;
                        }
                        case 3: {
                            v14 = (double)new ScaledResolution(this.getMc()).getScaledHeight() - y;
                            break;
                        }
                        default: {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    element.setY(v14);
                }
            }
        }
        this.height += 10;
        this.realHeight += 10;
        for (Value<?> value : element.getValues()) {
            block92: {
                block91: {
                    if (!value.isSupported()) continue;
                    leftClickPressed = Mouse.isButtonDown(0) != false && this.mouseDown == false;
                    rightClickPressed = Mouse.isButtonDown(1) != false && this.rightMouseDown == false;
                    var9_24 = value;
                    if (var9_24 instanceof BoolValue) {
                        Fonts.INSTANCE.getFontProductSans40().drawString(((BoolValue)value).getName(), this.x + 2, this.y + this.height, (Boolean)((BoolValue)value).get() != false ? Color.WHITE.getRGB() : Color.GRAY.getRGB());
                        stringWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(((BoolValue)value).getName());
                        if (this.width < stringWidth + 8) {
                            this.width = stringWidth + 8;
                        }
                        if (Mouse.isButtonDown(0) && !this.mouseDown) {
                            var11_31 = this.x;
                            v15 = mouseX <= this.x + this.width ? var11_31 <= mouseX : false;
                            if (v15) {
                                var11_31 = this.y + this.height;
                                v16 = mouseY <= this.y + this.height + 10 ? var11_31 <= mouseY : false;
                                if (v16) {
                                    ((BoolValue)value).toggle();
                                    element.updateElement();
                                    ClickGui.INSTANCE.getStyle().clickSound();
                                }
                            }
                        }
                        this.height += 10;
                        this.realHeight += 10;
                        continue;
                    }
                    if (var9_24 instanceof FloatValue) {
                        current = ((Number)((FloatValue)value).get()).floatValue();
                        min = ((FloatValue)value).getMinimum();
                        max = ((FloatValue)value).getMaximum();
                        v17 = ((FloatValue)value).getName();
                        var14_43 = "%.2f";
                        var15_49 = new Object[]{Float.valueOf(current)};
                        v18 = String.format(var14_43, Arrays.copyOf(var15_49, var15_49.length));
                        Intrinsics.checkNotNullExpressionValue(v18, "format(...)");
                        text = v17 + ": \u00a7c" + v18;
                        Fonts.INSTANCE.getFontProductSans40().drawString(text, this.x + 2, this.y + this.height, Color.WHITE.getRGB());
                        stringWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(text);
                        if (this.width < stringWidth + 8) {
                            this.width = stringWidth + 8;
                        }
                        v19 = (float)this.x + 8.0f;
                        v20 = (float)(this.y + this.height) + 12.0f;
                        v21 = (float)(this.x + prevWidth) - 8.0f;
                        v22 = (float)(this.y + this.height) + 13.0f;
                        v23 = Color.WHITE;
                        Intrinsics.checkNotNullExpressionValue(v23, "WHITE");
                        RenderUtils.INSTANCE.drawRect(v19, v20, v21, v22, v23);
                        sliderValue = (float)this.x + ((float)prevWidth - 18.0f) * (current - min) / (max - min);
                        RenderUtils.INSTANCE.drawRect(8.0f + sliderValue, (float)(this.y + this.height) + 9.0f, sliderValue + 11.0f, (float)(this.y + this.height) + 15.0f, new Color(37, 126, 255).getRGB());
                        if (Mouse.isButtonDown(0)) {
                            var16_54 = this.x + 8;
                            v24 = mouseX <= this.x + prevWidth ? var16_54 <= mouseX : false;
                            if (v24) {
                                var16_54 = this.y + this.height + 9;
                                v25 = mouseY <= this.y + this.height + 15 ? var16_54 <= mouseY : false;
                                if (v25) {
                                    curr = MathHelper.clamp_float(((float)(mouseX - this.x) - 8.0f) / ((float)prevWidth - 18.0f), 0.0f, 1.0f);
                                    Value.set$default(value, Float.valueOf(min + (max - min) * curr), false, 2, null);
                                    element.updateElement();
                                }
                            }
                        }
                        this.height += 20;
                        this.realHeight += 20;
                        continue;
                    }
                    if (var9_24 instanceof IntValue) {
                        current = ((Number)((IntValue)value).get()).intValue();
                        min = ((IntValue)value).getMinimum();
                        max = ((IntValue)value).getMaximum();
                        text = ((IntValue)value).getName() + ": \u00a7c" + current;
                        Fonts.INSTANCE.getFontProductSans40().drawString(text, this.x + 2, this.y + this.height, Color.WHITE.getRGB());
                        stringWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(text);
                        if (this.width < stringWidth + 8) {
                            this.width = stringWidth + 8;
                        }
                        v26 = (float)this.x + 8.0f;
                        v27 = (float)(this.y + this.height) + 12.0f;
                        v28 = (float)(this.x + prevWidth) - 8.0f;
                        v29 = (float)(this.y + this.height) + 13.0f;
                        v30 = Color.WHITE;
                        Intrinsics.checkNotNullExpressionValue(v30, "WHITE");
                        RenderUtils.INSTANCE.drawRect(v26, v27, v28, v29, v30);
                        sliderValue = (float)this.x + ((float)prevWidth - 18.0f) * (float)(current - min) / (float)(max - min);
                        RenderUtils.INSTANCE.drawRect(8.0f + sliderValue, (float)(this.y + this.height) + 9.0f, sliderValue + 11.0f, (float)(this.y + this.height) + 15.0f, new Color(37, 126, 255).getRGB());
                        if (Mouse.isButtonDown(0)) {
                            curr = this.x + 8;
                            v31 = mouseX <= this.x + prevWidth ? curr <= mouseX : false;
                            if (v31) {
                                curr = this.y + this.height + 9;
                                v32 = mouseY <= this.y + this.height + 15 ? curr <= mouseY : false;
                                if (v32) {
                                    curr = MathHelper.clamp_float(((float)(mouseX - this.x) - 8.0f) / ((float)prevWidth - 18.0f), 0.0f, 1.0f);
                                    Value.set$default(value, (int)((float)min + (float)(max - min) * curr), false, 2, null);
                                    element.updateElement();
                                }
                            }
                        }
                        this.height += 20;
                        this.realHeight += 20;
                        continue;
                    }
                    if (var9_24 instanceof ListValue) {
                        Fonts.INSTANCE.getFontProductSans40().drawString(((ListValue)value).getName(), this.x + 2, this.y + this.height, Color.WHITE.getRGB());
                        this.height += 10;
                        this.realHeight += 10;
                        for (String s : ((ListValue)value).getValues()) {
                            text = "\u00a7c> \u00a7r" + s;
                            Fonts.INSTANCE.getFontProductSans40().drawString(text, this.x + 2, this.y + this.height, Intrinsics.areEqual(s, ((ListValue)value).get()) != false ? Color.WHITE.getRGB() : Color.GRAY.getRGB());
                            stringWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(text);
                            if (this.width < stringWidth + 8) {
                                this.width = stringWidth + 8;
                            }
                            if (Mouse.isButtonDown(0) && !this.mouseDown) {
                                curr = this.x;
                                v33 = mouseX <= this.x + this.width ? curr <= mouseX : false;
                                if (v33) {
                                    curr = this.y + this.height;
                                    v34 = mouseY <= this.y + this.height + 10 ? curr <= mouseY : false;
                                    if (v34) {
                                        Value.set$default(value, s, false, 2, null);
                                        element.updateElement();
                                        ClickGui.INSTANCE.getStyle().clickSound();
                                    }
                                }
                            }
                            this.height += 10;
                            this.realHeight += 10;
                        }
                        continue;
                    }
                    if (var9_24 instanceof FontValue) {
                        displayString = ((FontValue)value).getDisplayName();
                        Fonts.INSTANCE.getFontProductSans40().drawString(displayString, this.x + 2, this.y + this.height, Color.WHITE.getRGB());
                        stringWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(displayString);
                        if (this.width < stringWidth + 8) {
                            this.width = stringWidth + 8;
                        }
                        if (Mouse.isButtonDown(0) && !this.mouseDown || Mouse.isButtonDown(1) && !this.rightMouseDown) {
                            max = this.x;
                            v35 = mouseX <= this.x + this.width ? max <= mouseX : false;
                            if (v35) {
                                max = this.y + this.height;
                                v36 = mouseY <= this.y + this.height + 10 ? max <= mouseY : false;
                                if (v36) {
                                    if (Mouse.isButtonDown(0)) {
                                        ((FontValue)value).next();
                                    } else {
                                        ((FontValue)value).previous();
                                    }
                                    element.updateElement();
                                    ClickGui.INSTANCE.getStyle().clickSound();
                                }
                            }
                        }
                        this.height += 10;
                        this.realHeight += 10;
                        continue;
                    }
                    if (!(var9_24 instanceof ColorValue)) continue;
                    currentColor = ((ColorValue)value).selectedColor();
                    startText = ((ColorValue)value).getName() + ": ";
                    s = "#%08X";
                    text = new Object[]{currentColor.getRGB()};
                    Intrinsics.checkNotNullExpressionValue(String.format(s, Arrays.copyOf(text, text.length)), "format(...)");
                    combinedText = startText + valueText;
                    optimalWidth = MathKt.roundToInt((float)Fonts.INSTANCE.getFontProductSans40().getStringWidth(combinedText) * 1.5f);
                    if (optimalWidth > this.width) {
                        this.width = optimalWidth;
                    }
                    spacing = 14;
                    maxX = this.x + this.width;
                    startX = this.x;
                    startY = this.y + this.height - 1;
                    rgbaOptionHeight = ((ColorValue)value).getShowOptions() != false ? Fonts.INSTANCE.getFontProductSans40().getHeight() * 4 : 0;
                    colorPreviewSize = 9;
                    colorPreviewX2 = maxX - colorPreviewSize;
                    colorPreviewX1 = colorPreviewX2 - colorPreviewSize;
                    colorPreviewY1 = startY + 1;
                    colorPreviewY2 = colorPreviewY1 + colorPreviewSize;
                    rainbowPreviewX2 = colorPreviewX1 - MathKt.roundToInt((float)colorPreviewSize / 1.5f);
                    rainbowPreviewX1 = rainbowPreviewX2 - colorPreviewSize;
                    textX = (float)startX + 2.0f;
                    textY = (float)startY + 3.0f;
                    hueSliderWidth = 7;
                    hueSliderHeight = 50;
                    colorPickerWidth = 75;
                    colorPickerHeight = 50;
                    spacingBetweenSliders = 5;
                    colorPickerStartX = (int)textX;
                    colorPickerEndX = colorPickerStartX + colorPickerWidth;
                    colorPickerStartY = rgbaOptionHeight + colorPreviewY2 + spacing / 3;
                    colorPickerEndY = colorPickerStartY + colorPickerHeight;
                    hueSliderStartY = colorPickerStartY;
                    hueSliderEndY = colorPickerStartY + hueSliderHeight;
                    hueSliderX = colorPickerEndX + spacingBetweenSliders;
                    opacityStartX = hueSliderX + hueSliderWidth + spacingBetweenSliders;
                    opacityEndX = opacityStartX + hueSliderWidth;
                    rainbow = ((ColorValue)value).getRainbow();
                    if (!leftClickPressed && !rightClickPressed) break block91;
                    v37 = colorPreviewX1 <= mouseX ? mouseX <= colorPreviewX2 : false;
                    if (!v37) ** GOTO lbl-1000
                    v38 = colorPreviewY1 <= mouseY ? mouseY <= colorPreviewY2 : false;
                    if (v38) {
                        v39 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v39 = isColorPreview = false;
                    }
                    v40 = rainbowPreviewX1 <= mouseX ? mouseX <= rainbowPreviewX2 : false;
                    if (!v40) ** GOTO lbl-1000
                    v41 = colorPreviewY1 <= mouseY ? mouseY <= colorPreviewY2 : false;
                    if (v41) {
                        v42 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v42 = false;
                    }
                    isRainbowPreview = v42;
                    if (isColorPreview) {
                        if (leftClickPressed && rainbow) {
                            ((ColorValue)value).setRainbow(false);
                        }
                        if (rightClickPressed) {
                            ((ColorValue)value).setShowPicker(((ColorValue)value).getShowPicker() == false);
                        }
                        ClickGui.INSTANCE.getStyle().clickSound();
                        element.updateElement();
                    } else if (isRainbowPreview) {
                        if (leftClickPressed) {
                            ((ColorValue)value).setRainbow(true);
                        }
                        if (rightClickPressed) {
                            ((ColorValue)value).setShowPicker(((ColorValue)value).getShowPicker() == false);
                        }
                        ClickGui.INSTANCE.getStyle().clickSound();
                        element.updateElement();
                    }
                }
                valueX = startX + Fonts.INSTANCE.getFontProductSans40().getStringWidth(startText);
                valueWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(valueText);
                if (rightClickPressed) {
                    v43 = valueX <= mouseX ? mouseX <= valueX + valueWidth : false;
                    if (v43) {
                        var46_90 = textY - (float)2;
                        var47_92 = textY + (float)Fonts.INSTANCE.getFontProductSans40().getHeight() - 3.0f;
                        var48_94 = mouseY;
                        v44 = var46_90 <= var48_94 ? var48_94 <= var47_92 : false;
                        if (v44) {
                            ((ColorValue)value).setShowOptions(((ColorValue)value).getShowOptions() == false);
                            if (!((ColorValue)value).getShowOptions()) {
                                this.resetChosenText(value);
                            }
                        }
                    }
                }
                if (!(var48_95 = ((Iterable)AvocadoStyle.INSTANCE.getRgbaLabels()).iterator()).hasNext()) {
                    throw new NoSuchElementException();
                }
                it = (String)var48_95.next();
                $i$a$-maxOf-EditorPanel$drawEditor$widestLabel$1 = false;
                it = Fonts.INSTANCE.getFontProductSans40().getStringWidth(it);
                while (var48_95.hasNext()) {
                    it = (String)var48_95.next();
                    $i$a$-maxOf-EditorPanel$drawEditor$widestLabel$1 = false;
                    it = Fonts.INSTANCE.getFontProductSans40().getStringWidth(it);
                    if (it >= it) continue;
                    it = it;
                }
                widestLabel = it;
                highlightCursor = null;
                highlightCursor = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawEditor$lambda$4(), ()Lkotlin/Unit;)();
                v45 = this.hudDesigner.getElementEditableText();
                if (v45 != null && (v45 = v45.getChosenText()) != null) {
                    it = v45;
                    $i$a$-let-EditorPanel$drawEditor$1 = false;
                    if (Intrinsics.areEqual(it.getValue(), value)) {
                        startValueX = textX + (float)widestLabel + (float)3;
                        cursorY = textY + (float)(((ColorValue)value).getRgbaIndex() * Fonts.INSTANCE.getFontProductSans40().getHeight()) + (float)10;
                        if (it.selectionActive()) {
                            v46 = Fonts.INSTANCE.getFontProductSans40();
                            v47 = it.getString();
                            v48 = it.getSelectionStart();
                            Intrinsics.checkNotNull(v48);
                            start = startValueX + (float)v46.getStringWidth(StringsKt.take(v47, (int)v48));
                            v49 = Fonts.INSTANCE.getFontProductSans40();
                            v50 = it.getString();
                            v51 = it.getSelectionEnd();
                            Intrinsics.checkNotNull(v51);
                            end = startValueX + (float)v49.getStringWidth(StringsKt.take(v50, (int)v51));
                            RenderUtils.INSTANCE.drawRect(start, cursorY - 3.0f, end, cursorY + (float)Fonts.INSTANCE.getFontProductSans40().getFontHeight() - (float)2, new Color(7, 152, 252).getRGB());
                        }
                        highlightCursor = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, drawEditor$lambda$6$lambda$5(float net.ccbluex.avocado.utils.ui.EditableText float ), ()Lkotlin/Unit;)((float)startValueX, (EditableText)it, (float)cursorY);
                    }
                    v52 = Unit.INSTANCE;
                } else {
                    v52 = null;
                }
                if (((ColorValue)value).getShowOptions()) {
                    mainColor = (Color)((ColorValue)value).get();
                    it = new Integer[]{mainColor.getRed(), mainColor.getGreen(), mainColor.getBlue(), mainColor.getAlpha()};
                    rgbaValues = CollectionsKt.listOf(it);
                    rgbaYStart = textY + (float)10;
                    noClickAmount = 0;
                    maxWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth("255");
                    v53 = this.hudDesigner.getElementEditableText();
                    chosenText = v53 != null ? v53.getChosenText() : null;
                    $this$forEachIndexed$iv = AvocadoStyle.INSTANCE.getRgbaLabels();
                    $i$f$forEachIndexed = false;
                    index$iv = 0;
                    for (T item$iv : $this$forEachIndexed$iv) {
                        if ((var59_125 = index$iv++) < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        var60_129 = (String)item$iv;
                        index = var59_125;
                        $i$a$-forEachIndexed-EditorPanel$drawEditor$2 = false;
                        rgbaValueText = String.valueOf(((Number)rgbaValues.get(index)).intValue());
                        colorX = textX + (float)widestLabel + (float)4;
                        yPosition = rgbaYStart + (float)(index * Fonts.INSTANCE.getFontProductSans40().getHeight());
                        v54 = chosenText;
                        isEmpty = Intrinsics.areEqual(v54 != null ? v54.getValue() : null, value) != false && ((ColorValue)value).getRgbaIndex() == index && ((CharSequence)chosenText.getString()).length() == 0 != false;
                        extraSpacing = isEmpty != false ? maxWidth + 4 : 0;
                        finalX = colorX + (float)extraSpacing;
                        defaultColor = isEmpty != false ? Color.LIGHT_GRAY : ColorUtils.INSTANCE.getMinecraftRed();
                        defaultText = isEmpty != false ? "(" + rgbaValueText + ")" : rgbaValueText;
                        Fonts.INSTANCE.getFontProductSans40().drawString((String)label, textX, yPosition, Color.WHITE.getRGB());
                        Fonts.INSTANCE.getFontProductSans40().drawString((String)defaultText, finalX, yPosition, defaultColor.getRGB());
                        if (!leftClickPressed) continue;
                        var71_141 = finalX + (float)maxWidth;
                        var72_143 = mouseX;
                        v55 = finalX <= var72_143 ? var72_143 <= var71_141 : false;
                        if (v55) {
                            var71_141 = yPosition - (float)2;
                            var72_143 = yPosition + (float)6;
                            var73_144 = mouseY;
                            v56 = var71_141 <= var73_144 ? var73_144 <= var72_143 : false;
                            if (v56) {
                                this.hudDesigner.setElementEditableText(new ElementEditableText(element, EditableText.Companion.forRGBA((ColorValue)value, index)));
                                v57 = Unit.INSTANCE;
                                continue;
                            }
                        }
                        var71_142 = noClickAmount;
                        noClickAmount = var71_142 + 1;
                        v57 = var71_142;
                    }
                    if (noClickAmount == AvocadoStyle.INSTANCE.getRgbaLabels().size()) {
                        this.resetChosenText(value);
                    }
                }
                Fonts.INSTANCE.getFontProductSans40().drawString(combinedText, textX, textY, Color.WHITE.getRGB());
                highlightCursor.invoke();
                normalBorderColor = rainbow != false ? 0 : Color.BLUE.getRGB();
                rainbowBorderColor = rainbow != false ? Color.BLUE.getRGB() : 0;
                v58 = hue = rainbow != false ? Color.RGBtoHSB(currentColor.getRed(), currentColor.getGreen(), currentColor.getBlue(), null)[0] : ((ColorValue)value).getHueSliderY();
                if (!((ColorValue)value).getShowPicker()) break block92;
                RenderUtils.INSTANCE.updateTextureCache((ColorValue)value, 0, hue, colorPickerWidth, colorPickerHeight, (Function2<BufferedImage, Graphics2D, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, drawEditor$lambda$8(int int float java.awt.image.BufferedImage java.awt.Graphics2D ), (Ljava/awt/image/BufferedImage;Ljava/awt/Graphics2D;)Lkotlin/Unit;)((int)colorPickerWidth, (int)colorPickerHeight, (float)hue), (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawEditor$lambda$9(int int int int int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((int)colorPickerStartX, (int)colorPickerStartY, (int)colorPickerWidth, (int)colorPickerHeight));
                markerX = MathExtensionsKt.lerpWith(new IntRange(colorPickerStartX, colorPickerEndX), ((ColorValue)value).getColorPickerPos().x);
                markerY = MathExtensionsKt.lerpWith(new IntRange(colorPickerStartY, colorPickerEndY), ((ColorValue)value).getColorPickerPos().y);
                if (!rainbow) {
                    RenderUtils.INSTANCE.drawBorder(markerX - 2.0f, markerY - 2.0f, markerX + 3.0f, markerY + 3.0f, 1.5f, Color.WHITE.getRGB());
                }
                RenderUtils.INSTANCE.updateTextureCache((ColorValue)value, 1, hue, hueSliderWidth, hueSliderHeight, (Function2<BufferedImage, Graphics2D, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, drawEditor$lambda$10(int int java.awt.image.BufferedImage java.awt.Graphics2D ), (Ljava/awt/image/BufferedImage;Ljava/awt/Graphics2D;)Lkotlin/Unit;)((int)hueSliderHeight, (int)hueSliderWidth), (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawEditor$lambda$11(int int int int int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((int)hueSliderX, (int)colorPickerStartY, (int)hueSliderWidth, (int)hueSliderHeight));
                RenderUtils.INSTANCE.updateTextureCache((ColorValue)value, 2, currentColor.getRGB(), hueSliderWidth, hueSliderHeight, (Function2<BufferedImage, Graphics2D, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, drawEditor$lambda$12(int int java.awt.Color java.awt.image.BufferedImage java.awt.Graphics2D ), (Ljava/awt/image/BufferedImage;Ljava/awt/Graphics2D;)Lkotlin/Unit;)((int)hueSliderHeight, (int)hueSliderWidth, (Color)currentColor), (Function1<Integer, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawEditor$lambda$13(int int int int int ), (Ljava/lang/Integer;)Lkotlin/Unit;)((int)opacityStartX, (int)colorPickerStartY, (int)hueSliderWidth, (int)hueSliderHeight));
                opacityMarkerY = MathExtensionsKt.lerpWith(new IntRange(hueSliderStartY, hueSliderEndY), (float)true - ((ColorValue)value).getOpacitySliderY());
                hueMarkerY = MathExtensionsKt.lerpWith(new IntRange(hueSliderStartY, hueSliderEndY), hue);
                RenderUtils.INSTANCE.drawBorder((float)hueSliderX - (float)true, hueMarkerY - 1.0f, (float)(hueSliderX + hueSliderWidth) + 1.0f, hueMarkerY + 1.0f, 1.5f, Color.WHITE.getRGB());
                RenderUtils.INSTANCE.drawBorder((float)opacityStartX - (float)true, opacityMarkerY - 1.0f, (float)opacityEndX + 1.0f, opacityMarkerY + 1.0f, 1.5f, Color.WHITE.getRGB());
                v59 = colorPickerStartX <= mouseX ? mouseX < colorPickerEndX : false;
                if (!v59) ** GOTO lbl-1000
                v60 = colorPickerStartY <= mouseY ? mouseY < colorPickerEndY : false;
                if (v60 && !rainbow) {
                    v61 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v61 = false;
                }
                inColorPicker = v61;
                var57_122 = hueSliderX - 1;
                v62 = mouseX <= hueSliderX + hueSliderWidth + 1 ? var57_122 <= mouseX : false;
                if (!v62) ** GOTO lbl-1000
                v63 = hueSliderStartY <= mouseY ? mouseY < hueSliderEndY : false;
                if (v63 && !rainbow) {
                    v64 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v64 = false;
                }
                inHueSlider = v64;
                item$iv = opacityStartX - 1;
                v65 = mouseX <= opacityEndX + 1 ? item$iv <= mouseX : false;
                if (!v65) ** GOTO lbl-1000
                v66 = hueSliderStartY <= mouseY ? mouseY < hueSliderEndY : false;
                if (v66) {
                    v67 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v67 = false;
                }
                inOpacitySlider = v67;
                sliderType = ((ColorValue)value).getLastChosenSlider();
                if (leftClickPressed && (inColorPicker || inHueSlider || inOpacitySlider) || ((ColorValue)value).getLastChosenSlider() != null) {
                    if (inColorPicker && sliderType == null || sliderType == ColorValue.SliderType.COLOR) {
                        newS = RangesKt.coerceIn((float)(mouseX - colorPickerStartX) / (float)colorPickerWidth, 0.0f, 1.0f);
                        newB = RangesKt.coerceIn(1.0f - (float)(mouseY - colorPickerStartY) / (float)colorPickerHeight, 0.0f, 1.0f);
                        ((ColorValue)value).getColorPickerPos().x = newS;
                        ((ColorValue)value).getColorPickerPos().y = (float)true - newB;
                    }
                    finalColor = new Color(Color.HSBtoRGB(((ColorValue)value).getHueSliderY(), ((ColorValue)value).getColorPickerPos().x, (float)true - ((ColorValue)value).getColorPickerPos().y));
                    if (inHueSlider && sliderType == null || sliderType == ColorValue.SliderType.HUE) {
                        ((ColorValue)value).setHueSliderY(RangesKt.coerceIn((float)(mouseY - hueSliderStartY) / (float)hueSliderHeight, 0.0f, 1.0f));
                        finalColor = new Color(Color.HSBtoRGB(((ColorValue)value).getHueSliderY(), ((ColorValue)value).getColorPickerPos().x, (float)true - ((ColorValue)value).getColorPickerPos().y));
                    }
                    if (inOpacitySlider && sliderType == null || sliderType == ColorValue.SliderType.OPACITY) {
                        ((ColorValue)value).setOpacitySliderY((float)true - RangesKt.coerceIn((float)(mouseY - hueSliderStartY) / (float)hueSliderHeight, 0.0f, 1.0f));
                    }
                    finalColor = ColorUtils.INSTANCE.withAlpha(finalColor, MathKt.roundToInt(((ColorValue)value).getOpacitySliderY() * (float)255));
                    ((ColorValue)value).changeValue(finalColor);
                    if (!WaitTickUtils.INSTANCE.hasScheduled(this)) {
                        WaitTickUtils.conditionalSchedule$default(WaitTickUtils.INSTANCE, this, 10, false, (Function1<Integer, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, drawEditor$lambda$15(net.ccbluex.avocado.config.Value int ), (Ljava/lang/Integer;)Ljava/lang/Boolean;)(value), 4, null);
                    }
                    if (leftClickPressed) {
                        ((ColorValue)value).setLastChosenSlider(inColorPicker != false && rainbow == false ? ColorValue.SliderType.COLOR : (inHueSlider != false && rainbow == false ? ColorValue.SliderType.HUE : (inOpacitySlider != false ? ColorValue.SliderType.OPACITY : null)));
                    }
                }
                inc = colorPickerHeight + colorPreviewSize - 6;
                this.height += inc;
                this.realHeight += inc;
            }
            RenderUtils.INSTANCE.drawBorderedRect(colorPreviewX1, colorPreviewY1, colorPreviewX2, colorPreviewY2, Float.valueOf(1.5f), normalBorderColor, ((Color)((ColorValue)value).get()).getRGB());
            RenderUtils.INSTANCE.drawBorderedRect(rainbowPreviewX1, colorPreviewY1, rainbowPreviewX2, colorPreviewY2, Float.valueOf(1.5f), rainbowBorderColor, ColorUtils.rainbow$default(ColorUtils.INSTANCE, 0L, ((ColorValue)value).getOpacitySliderY(), 1, null).getRGB());
            this.height += spacing + rgbaOptionHeight;
            this.realHeight += spacing + rgbaOptionHeight;
        }
        RenderUtils.INSTANCE.drawRect(this.x, this.y, this.x + this.width, this.y + 12, ClickGUI.INSTANCE.getGuiColor());
        Fonts.INSTANCE.getFontProductSans40().drawString("\u00a7l" + element.getName(), (float)this.x + 2.0f, (float)this.y + 3.5f, Color.WHITE.getRGB());
        if (!element.getInfo().force()) {
            deleteWidth = this.x + this.width - Fonts.INSTANCE.getFontProductSans40().getStringWidth("\u00a7lDelete") - 2;
            Fonts.INSTANCE.getFontProductSans40().drawString("\u00a7lDelete", (float)deleteWidth, (float)this.y + 3.5f, Color.WHITE.getRGB());
            if (Mouse.isButtonDown(0) && !this.mouseDown) {
                v68 = deleteWidth <= mouseX ? mouseX <= this.x + this.width : false;
                if (v68) {
                    var6_17 = this.y;
                    v69 = mouseY <= this.y + 10 ? var6_17 <= mouseY : false;
                    if (v69) {
                        HUD.INSTANCE.removeElement(this.hudDesigner, element);
                    }
                }
            }
        }
    }

    private final void drag(int mouseX, int mouseY) {
        if (Mouse.isButtonDown(0) && !this.mouseDown) {
            int n = this.x;
            boolean bl = mouseX <= this.x + this.width ? n <= mouseX : false;
            if (bl) {
                n = this.y;
                boolean bl2 = mouseY <= this.y + 12 ? n <= mouseY : false;
                if (bl2) {
                    this.drag = true;
                    this.dragX = mouseX - this.x;
                    this.dragY = mouseY - this.y;
                }
            }
        }
        if (Mouse.isButtonDown(0) && this.drag) {
            this.x = mouseX - this.dragX;
            this.y = mouseY - this.dragY;
        } else {
            this.drag = false;
        }
    }

    public final void resetChosenText(@NotNull Value<?> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object object = this.hudDesigner.getElementEditableText();
        if (Intrinsics.areEqual(object != null && (object = ((ElementEditableText)object).getChosenText()) != null ? ((EditableText)object).getValue() : null, value)) {
            this.hudDesigner.setElementEditableText(null);
        }
    }

    public final void moveRGBAIndexBy(int delta) {
        ElementEditableText elementEditableText = this.hudDesigner.getElementEditableText();
        if (elementEditableText == null) {
            return;
        }
        ElementEditableText elementEditableText2 = elementEditableText;
        EditableText editableText = elementEditableText2.getChosenText();
        if (!(editableText.getValue() instanceof ColorValue)) {
            return;
        }
        int n = ((ColorValue)editableText.getValue()).getRgbaIndex() + delta;
        int n2 = 4;
        int n3 = n % n2;
        this.hudDesigner.setElementEditableText(new ElementEditableText(elementEditableText2.getElement(), EditableText.Companion.forRGBA((ColorValue)editableText.getValue(), n3 + (n2 & ((n3 ^ n2) & (n3 | -n3)) >> 31))));
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final Unit drawEditor$lambda$4() {
        return Unit.INSTANCE;
    }

    private static final Unit drawEditor$lambda$6$lambda$5(float $startValueX, EditableText $it, float $cursorY) {
        float cursorX = $startValueX + (float)Fonts.INSTANCE.getFontProductSans40().getStringWidth($it.getCursorString());
        RenderUtils.INSTANCE.drawRect(cursorX, $cursorY - 3.0f, cursorX + 1.0f, $cursorY + (float)Fonts.INSTANCE.getFontProductSans40().getFontHeight() - (float)2, Color.WHITE.getRGB());
        return Unit.INSTANCE;
    }

    private static final Unit drawEditor$lambda$8(int $colorPickerWidth, int $colorPickerHeight, float $hue, BufferedImage image, Graphics2D graphics2D) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(graphics2D, "<unused var>");
        for (int px = 0; px < $colorPickerWidth; ++px) {
            for (int py = 0; py < $colorPickerHeight; ++py) {
                float localS = (float)px / (float)$colorPickerWidth;
                float localB = 1.0f - (float)py / (float)$colorPickerHeight;
                int rgb = Color.HSBtoRGB($hue, localS, localB);
                image.setRGB(px, py, rgb);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit drawEditor$lambda$9(int $colorPickerStartX, int $colorPickerStartY, int $colorPickerWidth, int $colorPickerHeight, int id) {
        RenderUtils.INSTANCE.drawTexture(id, $colorPickerStartX, $colorPickerStartY, $colorPickerWidth, $colorPickerHeight);
        return Unit.INSTANCE;
    }

    private static final Unit drawEditor$lambda$10(int $hueSliderHeight, int $hueSliderWidth, BufferedImage image, Graphics2D graphics2D) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(graphics2D, "<unused var>");
        for (int y = 0; y < $hueSliderHeight; ++y) {
            for (int x = 0; x < $hueSliderWidth; ++x) {
                float localHue = (float)y / (float)$hueSliderHeight;
                int rgb = Color.HSBtoRGB(localHue, 1.0f, 1.0f);
                image.setRGB(x, y, rgb);
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit drawEditor$lambda$11(int $hueSliderX, int $colorPickerStartY, int $hueSliderWidth, int $hueSliderHeight, int id) {
        RenderUtils.INSTANCE.drawTexture(id, $hueSliderX, $colorPickerStartY, $hueSliderWidth, $hueSliderHeight);
        return Unit.INSTANCE;
    }

    private static final Unit drawEditor$lambda$12(int $hueSliderHeight, int $hueSliderWidth, Color $currentColor, BufferedImage image, Graphics2D graphics2D) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(graphics2D, "<unused var>");
        int gridSize = 1;
        for (int y = 0; y < $hueSliderHeight; ++y) {
            for (int x = 0; x < $hueSliderWidth; ++x) {
                int gridY = y / gridSize;
                int gridX = x / gridSize;
                int checkerboardColor = (gridY + gridX) % 2 == 0 ? Color.WHITE.getRGB() : Color.BLACK.getRGB();
                int alpha = MathKt.roundToInt((1.0f - (float)y / (float)$hueSliderHeight) * (float)255);
                Color finalColor = ColorUtils.INSTANCE.blendColors(new Color(checkerboardColor), ColorUtils.INSTANCE.withAlpha($currentColor, alpha));
                image.setRGB(x, y, finalColor.getRGB());
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit drawEditor$lambda$13(int $opacityStartX, int $colorPickerStartY, int $hueSliderWidth, int $hueSliderHeight, int id) {
        RenderUtils.INSTANCE.drawTexture(id, $opacityStartX, $colorPickerStartY, $hueSliderWidth, $hueSliderHeight);
        return Unit.INSTANCE;
    }

    private static final Boolean drawEditor$lambda$15(Value $value, int it) {
        Boolean bl = ((ColorValue)$value).getLastChosenSlider() == null;
        boolean it2 = bl;
        boolean bl2 = false;
        if (it2) {
            FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
        }
        return bl;
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/designer/EditorPanel$ElementEditableText;", "", "element", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "chosenText", "Lnet/ccbluex/avocado/utils/ui/EditableText;", "<init>", "(Lnet/ccbluex/avocado/ui/client/hud/element/Element;Lnet/ccbluex/avocado/utils/ui/EditableText;)V", "getElement", "()Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "getChosenText", "()Lnet/ccbluex/avocado/utils/ui/EditableText;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Avocado"})
    public static final class ElementEditableText {
        @NotNull
        private final Element element;
        @NotNull
        private final EditableText chosenText;

        public ElementEditableText(@NotNull Element element, @NotNull EditableText chosenText) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(chosenText, "chosenText");
            this.element = element;
            this.chosenText = chosenText;
        }

        @NotNull
        public final Element getElement() {
            return this.element;
        }

        @NotNull
        public final EditableText getChosenText() {
            return this.chosenText;
        }

        @NotNull
        public final Element component1() {
            return this.element;
        }

        @NotNull
        public final EditableText component2() {
            return this.chosenText;
        }

        @NotNull
        public final ElementEditableText copy(@NotNull Element element, @NotNull EditableText chosenText) {
            Intrinsics.checkNotNullParameter(element, "element");
            Intrinsics.checkNotNullParameter(chosenText, "chosenText");
            return new ElementEditableText(element, chosenText);
        }

        public static /* synthetic */ ElementEditableText copy$default(ElementEditableText elementEditableText, Element element, EditableText editableText, int n, Object object) {
            if ((n & 1) != 0) {
                element = elementEditableText.element;
            }
            if ((n & 2) != 0) {
                editableText = elementEditableText.chosenText;
            }
            return elementEditableText.copy(element, editableText);
        }

        @NotNull
        public String toString() {
            return "ElementEditableText(element=" + this.element + ", chosenText=" + this.chosenText + ")";
        }

        public int hashCode() {
            int result2 = this.element.hashCode();
            result2 = result2 * 31 + this.chosenText.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ElementEditableText)) {
                return false;
            }
            ElementEditableText elementEditableText = (ElementEditableText)other;
            if (!Intrinsics.areEqual(this.element, elementEditableText.element)) {
                return false;
            }
            return Intrinsics.areEqual(this.chosenText, elementEditableText.chosenText);
        }
    }

    @Metadata(mv={2, 0, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[Side.Horizontal.values().length];
            try {
                nArray[Side.Horizontal.LEFT.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Horizontal.MIDDLE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Horizontal.RIGHT.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[Side.Vertical.values().length];
            try {
                nArray[Side.Vertical.UP.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Vertical.MIDDLE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Side.Vertical.DOWN.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

