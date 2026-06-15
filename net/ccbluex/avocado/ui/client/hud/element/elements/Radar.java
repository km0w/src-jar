/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.hud.element.elements;

import java.awt.Color;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.ColorValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.features.module.modules.render.ESP;
import net.ccbluex.avocado.ui.client.hud.element.Border;
import net.ccbluex.avocado.ui.client.hud.element.Element;
import net.ccbluex.avocado.ui.client.hud.element.ElementInfo;
import net.ccbluex.avocado.utils.attack.EntityUtils;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.MiniMapRegister;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.ccbluex.avocado.utils.render.SafeVertexBuffer;
import net.ccbluex.avocado.utils.render.shader.shaders.RainbowShader;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;

@ElementInfo(name="Radar", disableScale=true, priority=2)
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BB\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020<2\u0006\u0010A\u001a\u00020\bH\u0002R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0017\u0010\nR\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001f\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b \u0010\nR\u001b\u0010\"\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b#\u0010\nR\u001b\u0010%\u001a\u00020\u001a8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b&\u0010\u001cR\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b/\u0010\nR\u001b\u00101\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b3\u0010\f\u001a\u0004\b2\u0010\nR\u001b\u00104\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b6\u0010\f\u001a\u0004\b5\u0010\nR\u000e\u00107\u001a\u000208X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00109\u001a\u00020\u001a8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b:\u0010\u001cR\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006C"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Radar;", "Lnet/ccbluex/avocado/ui/client/hud/element/Element;", "x", "", "y", "<init>", "(DD)V", "size", "", "getSize", "()F", "size$delegate", "Lnet/ccbluex/avocado/config/FloatValue;", "viewDistance", "getViewDistance", "viewDistance$delegate", "playerShape", "", "getPlayerShape", "()Ljava/lang/String;", "playerShape$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "playerSize", "getPlayerSize", "playerSize$delegate", "useESPColors", "", "getUseESPColors", "()Z", "useESPColors$delegate", "Lnet/ccbluex/avocado/config/BoolValue;", "fovSize", "getFovSize", "fovSize$delegate", "fovAngle", "getFovAngle", "fovAngle$delegate", "minimap", "getMinimap", "minimap$delegate", "bgColor", "Ljava/awt/Color;", "getBgColor", "()Ljava/awt/Color;", "bgColor$delegate", "Lnet/ccbluex/avocado/config/ColorValue;", "borderStrength", "getBorderStrength", "borderStrength$delegate", "rainbowX", "getRainbowX", "rainbowX$delegate", "rainbowY", "getRainbowY", "rainbowY$delegate", "borderColor", "Lnet/ccbluex/avocado/config/ColorValue;", "borderRainbow", "getBorderRainbow", "fovMarkerVertexBuffer", "Lnet/minecraft/client/renderer/vertex/VertexBuffer;", "lastFov", "drawElement", "Lnet/ccbluex/avocado/ui/client/hud/element/Border;", "createFovIndicator", "angle", "Companion", "Avocado"})
public final class Radar
extends Element {
    @NotNull
    public static final Companion Companion;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final FloatValue size$delegate;
    @NotNull
    private final FloatValue viewDistance$delegate;
    @NotNull
    private final ListValue playerShape$delegate;
    @NotNull
    private final FloatValue playerSize$delegate;
    @NotNull
    private final BoolValue useESPColors$delegate;
    @NotNull
    private final FloatValue fovSize$delegate;
    @NotNull
    private final FloatValue fovAngle$delegate;
    @NotNull
    private final BoolValue minimap$delegate;
    @NotNull
    private final ColorValue bgColor$delegate;
    @NotNull
    private final FloatValue borderStrength$delegate;
    @NotNull
    private final FloatValue rainbowX$delegate;
    @NotNull
    private final FloatValue rainbowY$delegate;
    @NotNull
    private final ColorValue borderColor;
    @Nullable
    private VertexBuffer fovMarkerVertexBuffer;
    private float lastFov;
    private static final float SQRT_OF_TWO;

    public Radar(double x, double y) {
        super("Radar", x, y, 0.0f, null, 24, null);
        this.size$delegate = Configurable.float$default(this, "Size", 90.0f, RangesKt.rangeTo(30.0f, 500.0f), null, null, 24, null);
        this.viewDistance$delegate = Configurable.float$default(this, "View Distance", 4.0f, RangesKt.rangeTo(0.5f, 32.0f), null, null, 24, null);
        String[] stringArray = new String[]{"Triangle", "Rectangle", "Circle"};
        this.playerShape$delegate = Configurable.choices$default(this, "Player Shape", stringArray, "Triangle", null, 8, null);
        this.playerSize$delegate = Configurable.float$default(this, "Player Size", 2.0f, RangesKt.rangeTo(0.5f, 20.0f), null, null, 24, null);
        this.useESPColors$delegate = Configurable.boolean$default(this, "Use ESP Colors", true, null, 4, null);
        this.fovSize$delegate = Configurable.float$default(this, "FOV Size", 10.0f, RangesKt.rangeTo(0.0f, 50.0f), null, null, 24, null);
        this.fovAngle$delegate = Configurable.float$default(this, "FOV Angle", 70.0f, RangesKt.rangeTo(30.0f, 160.0f), null, null, 24, null);
        this.minimap$delegate = Configurable.boolean$default(this, "Minimap", true, null, 4, null);
        Configurable configurable = this;
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, "BLACK");
        this.bgColor$delegate = Configurable.color$default(configurable, "BackgroundColor", ColorUtils.INSTANCE.withAlpha(color, 50), false, null, 12, null);
        this.borderStrength$delegate = Configurable.float$default(this, "Border-Strength", 2.0f, RangesKt.rangeTo(1.0f, 5.0f), null, null, 24, null);
        this.rainbowX$delegate = Configurable.float$default(this, "Rainbow-X", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Radar.rainbowX_delegate$lambda$0(this), 8, null);
        this.rainbowY$delegate = Configurable.float$default(this, "Rainbow-Y", -1000.0f, RangesKt.rangeTo(-2000.0f, 2000.0f), null, () -> Radar.rainbowY_delegate$lambda$1(this), 8, null);
        Configurable configurable2 = this;
        Color color2 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color2, "BLACK");
        this.borderColor = Configurable.color$default(configurable2, "BorderColor", ColorUtils.INSTANCE.withAlpha(color2, 150), false, null, 12, null);
    }

    public /* synthetic */ Radar(double d2, double d3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            d2 = 5.0;
        }
        if ((n & 2) != 0) {
            d3 = 130.0;
        }
        this(d2, d3);
    }

    private final float getSize() {
        return ((Number)this.size$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0])).floatValue();
    }

    private final float getViewDistance() {
        return ((Number)this.viewDistance$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[1])).floatValue();
    }

    private final String getPlayerShape() {
        return (String)this.playerShape$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[2]);
    }

    private final float getPlayerSize() {
        return ((Number)this.playerSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[3])).floatValue();
    }

    private final boolean getUseESPColors() {
        return (Boolean)this.useESPColors$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[4]);
    }

    private final float getFovSize() {
        return ((Number)this.fovSize$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[5])).floatValue();
    }

    private final float getFovAngle() {
        return ((Number)this.fovAngle$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[6])).floatValue();
    }

    private final boolean getMinimap() {
        return (Boolean)this.minimap$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[7]);
    }

    private final Color getBgColor() {
        return this.bgColor$delegate.getValue((Object)this, (KProperty)$$delegatedProperties[8]);
    }

    private final float getBorderStrength() {
        return ((Number)this.borderStrength$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[9])).floatValue();
    }

    private final float getRainbowX() {
        return ((Number)this.rainbowX$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[10])).floatValue();
    }

    private final float getRainbowY() {
        return ((Number)this.rainbowY$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[11])).floatValue();
    }

    private final boolean getBorderRainbow() {
        return this.borderColor.getRainbow();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    @NotNull
    public Border drawElement() {
        if (!(this.lastFov == this.getFovAngle()) || this.fovMarkerVertexBuffer == null) {
            VertexBuffer vertexBuffer = this.fovMarkerVertexBuffer;
            if (vertexBuffer != null) {
                vertexBuffer.deleteGlBuffers();
            }
            this.fovMarkerVertexBuffer = this.createFovIndicator(this.getFovAngle());
            this.lastFov = this.getFovAngle();
        }
        Entity renderViewEntity = this.getMc().getRenderViewEntity();
        float size = this.getSize();
        if (!this.getMinimap()) {
            RenderUtils.INSTANCE.drawRect(0.0f, 0.0f, size, size, this.getBgColor().getRGB());
        }
        float viewDistance = this.getViewDistance() * 16.0f;
        double maxDisplayableDistanceSquare = ((double)viewDistance + (double)this.getFovSize()) * ((double)viewDistance + (double)this.getFovSize());
        float halfSize = size / 2.0f;
        RenderUtils.INSTANCE.makeScissorBox((float)this.getX(), (float)this.getY(), (float)this.getX() + (float)Math.ceil(size), (float)this.getY() + (float)Math.ceil(size));
        GL11.glEnable(3089);
        GL11.glPushMatrix();
        GL11.glTranslatef(halfSize, halfSize, 0.0f);
        GL11.glRotatef(renderViewEntity.rotationYaw, 0.0f, 0.0f, -1.0f);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.getMinimap()) {
            GL11.glEnable(3553);
            float chunkSizeOnScreen = size / viewDistance;
            int chunksToRender = Math.max(1, (int)Math.ceil(SQRT_OF_TWO * (viewDistance * 0.5f)));
            double currX = renderViewEntity.posX / 16.0;
            double currZ = renderViewEntity.posZ / 16.0;
            int x = -chunksToRender;
            if (x <= chunksToRender) {
                while (true) {
                    int z;
                    if ((z = -chunksToRender) <= chunksToRender) {
                        while (true) {
                            MiniMapRegister.MiniMapTexture currChunk;
                            if ((currChunk = MiniMapRegister.INSTANCE.getChunkTextureAt((int)Math.floor(currX) + x, (int)Math.floor(currZ) + z)) != null) {
                                double sc = chunkSizeOnScreen;
                                double onScreenX = (currX - (double)((long)Math.floor(currX)) - 1.0 - (double)x) * sc;
                                double onScreenZ = (currZ - (double)((long)Math.floor(currZ)) - 1.0 - (double)z) * sc;
                                GlStateManager.bindTexture(currChunk.getTexture().getGlTextureId());
                                GL11.glBegin(7);
                                GL11.glTexCoord2f(0.0f, 0.0f);
                                GL11.glVertex2d(onScreenX, onScreenZ);
                                GL11.glTexCoord2f(0.0f, 1.0f);
                                GL11.glVertex2d(onScreenX, onScreenZ + (double)chunkSizeOnScreen);
                                GL11.glTexCoord2f(1.0f, 1.0f);
                                GL11.glVertex2d(onScreenX + (double)chunkSizeOnScreen, onScreenZ + (double)chunkSizeOnScreen);
                                GL11.glTexCoord2f(1.0f, 0.0f);
                                GL11.glVertex2d(onScreenX + (double)chunkSizeOnScreen, onScreenZ);
                                GL11.glEnd();
                            }
                            if (z == chunksToRender) break;
                            ++z;
                        }
                    }
                    if (x == chunksToRender) break;
                    ++x;
                }
            }
            GlStateManager.bindTexture(0);
            GL11.glDisable(3553);
        }
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        boolean triangleMode = Intrinsics.areEqual(this.getPlayerShape(), "Triangle");
        boolean circleMode = Intrinsics.areEqual(this.getPlayerShape(), "Circle");
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        if (circleMode) {
            GL11.glEnable(2832);
        }
        float playerSize = this.getPlayerSize();
        GL11.glEnable(2881);
        if (triangleMode) {
            playerSize *= (float)2;
        } else {
            worldRenderer.begin(0, DefaultVertexFormats.POSITION);
            GL11.glPointSize(playerSize);
        }
        for (Entity entity : this.getMc().theWorld.loadedEntityList) {
            boolean transform2;
            Vector2f positionRelativeToPlayer;
            if (Intrinsics.areEqual(entity, this.getMc().thePlayer) || !EntityUtils.INSTANCE.isSelected(entity, false) || maxDisplayableDistanceSquare < (double)(positionRelativeToPlayer = new Vector2f((float)(renderViewEntity.posX - entity.posX), (float)(renderViewEntity.posZ - entity.posZ))).lengthSquared()) continue;
            boolean bl = transform2 = triangleMode || this.getFovSize() > 0.0f;
            if (transform2) {
                GL11.glPushMatrix();
                GL11.glTranslatef(positionRelativeToPlayer.x / viewDistance * size, positionRelativeToPlayer.y / viewDistance * size, 0.0f);
                GL11.glRotatef(entity.rotationYaw, 0.0f, 0.0f, 1.0f);
            }
            if (this.getFovSize() > 0.0f) {
                VertexBuffer vbo;
                GL11.glPushMatrix();
                GL11.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
                float sc = this.getFovSize() / viewDistance * size;
                GL11.glScalef(sc, sc, sc);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, this.getMinimap() ? 0.75f : 0.25f);
                Intrinsics.checkNotNull(this.fovMarkerVertexBuffer);
                vbo.bindBuffer();
                GL11.glEnableClientState(32884);
                GL11.glVertexPointer(3, 5126, 12, 0L);
                vbo.drawArrays(6);
                vbo.unbindBuffer();
                GL11.glDisableClientState(32884);
                GL11.glPopMatrix();
            }
            if (triangleMode) {
                if (this.getUseESPColors()) {
                    Color color = ESP.INSTANCE.getColor(entity);
                    GL11.glColor4f((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, 1.0f);
                } else {
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                }
                GL11.glBegin(4);
                GL11.glVertex2f(-playerSize * 0.25f, playerSize * 0.5f);
                GL11.glVertex2f(playerSize * 0.25f, playerSize * 0.5f);
                GL11.glVertex2f(0.0f, -playerSize * 0.5f);
                GL11.glEnd();
            } else {
                Color color = ESP.INSTANCE.getColor(entity);
                worldRenderer.pos(positionRelativeToPlayer.x / viewDistance * size, positionRelativeToPlayer.y / viewDistance * size, 0.0).color((float)color.getRed() / 255.0f, (float)color.getGreen() / 255.0f, (float)color.getBlue() / 255.0f, 1.0f).endVertex();
            }
            if (!transform2) continue;
            GL11.glPopMatrix();
        }
        if (!triangleMode) {
            tessellator.draw();
        }
        if (circleMode) {
            GL11.glDisable(2832);
        }
        GL11.glDisable(2881);
        GL11.glEnable(3553);
        GL11.glDisable(3042);
        GL11.glDisable(2848);
        GL11.glDisable(3089);
        GL11.glPopMatrix();
        Closeable closeable = RainbowShader.begin(this.getBorderRainbow(), this.getRainbowX() == 0.0f ? 0.0f : 1.0f / this.getRainbowX(), this.getRainbowY() == 0.0f ? 0.0f : 1.0f / this.getRainbowY(), (float)(System.currentTimeMillis() % (long)10000) / 10000.0f);
        Throwable throwable = null;
        try {
            RainbowShader it = (RainbowShader)closeable;
            boolean bl = false;
            Color borderColor = this.borderColor.selectedColor();
            RenderUtils.INSTANCE.drawBorder(0.0f, 0.0f, size, size, this.getBorderStrength(), borderColor.getRGB());
            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            RenderUtils.INSTANCE.glColor(borderColor);
            GL11.glLineWidth(this.getBorderStrength());
            GL11.glBegin(1);
            GL11.glVertex2f(halfSize, 0.0f);
            GL11.glVertex2f(halfSize, size);
            GL11.glVertex2f(0.0f, halfSize);
            GL11.glVertex2f(size, halfSize);
            GL11.glEnd();
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDisable(2848);
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        return new Border(0.0f, 0.0f, size, size);
    }

    private final VertexBuffer createFovIndicator(float angle) {
        float end;
        WorldRenderer worldRenderer = Tessellator.getInstance().getWorldRenderer();
        worldRenderer.begin(6, DefaultVertexFormats.POSITION);
        float start = MathExtensionsKt.toRadians(90.0f - angle * 0.5f);
        double radius = 1.0;
        worldRenderer.pos(0.0, 0.0, 0.0).endVertex();
        for (float curr = end = MathExtensionsKt.toRadians(90.0f + angle * 0.5f); curr >= start; curr -= 0.15f) {
            worldRenderer.pos((double)((float)Math.cos(curr)) * radius, (double)((float)Math.sin(curr)) * radius, 0.0).endVertex();
        }
        VertexFormat vertexFormat = worldRenderer.getVertexFormat();
        Intrinsics.checkNotNullExpressionValue(vertexFormat, "getVertexFormat(...)");
        SafeVertexBuffer safeVertexBuffer = new SafeVertexBuffer(vertexFormat);
        worldRenderer.finishDrawing();
        worldRenderer.reset();
        safeVertexBuffer.bufferData(worldRenderer.getByteBuffer());
        return safeVertexBuffer;
    }

    private static final boolean rainbowX_delegate$lambda$0(Radar this$0) {
        return this$0.getBorderRainbow();
    }

    private static final boolean rainbowY_delegate$lambda$1(Radar this$0) {
        return this$0.getBorderRainbow();
    }

    public Radar() {
        this(0.0, 0.0, 3, null);
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.property1(new PropertyReference1Impl(Radar.class, "size", "getSize()F", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "viewDistance", "getViewDistance()F", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "playerShape", "getPlayerShape()Ljava/lang/String;", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "playerSize", "getPlayerSize()F", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "useESPColors", "getUseESPColors()Z", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "fovSize", "getFovSize()F", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "fovAngle", "getFovAngle()F", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "minimap", "getMinimap()Z", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "bgColor", "getBgColor()Ljava/awt/Color;", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "borderStrength", "getBorderStrength()F", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "rainbowX", "getRainbowX()F", 0)), Reflection.property1(new PropertyReference1Impl(Radar.class, "rainbowY", "getRainbowY()F", 0))};
        $$delegatedProperties = kPropertyArray;
        Companion = new Companion(null);
        SQRT_OF_TWO = (float)Math.sqrt(2.0f);
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lnet/ccbluex/avocado/ui/client/hud/element/elements/Radar$Companion;", "", "<init>", "()V", "SQRT_OF_TWO", "", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

