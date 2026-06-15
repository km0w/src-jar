/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.fun;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.vecmath.Point2i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.KeyEvent;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\u0018\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u0005H\u0002J\b\u0010(\u001a\u00020\u0017H\u0002J\b\u0010)\u001a\u00020\u0017H\u0002J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020\u0005H\u0002J\b\u0010,\u001a\u00020\u0017H\u0002J\b\u0010-\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u00058BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010$\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b%\u0010\u001eR\u0013\u0010&\u001a\u00020\u0017\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b'\u0010\u001e\u00a8\u0006."}, d2={"Lnet/ccbluex/avocado/features/module/modules/fun/SnakeGame;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "BLOCK_SIZE", "", "FIELD_WIDTH", "FIELD_HEIGHT", "mode", "", "getMode", "()Ljava/lang/String;", "mode$delegate", "Lnet/ccbluex/avocado/config/ListValue;", "obstacles", "", "Ljavax/vecmath/Point2i;", "snake", "lastKey", "food", "score", "highScore", "onEnable", "", "onDisable", "speed", "getSpeed", "()I", "onKey", "getOnKey", "()Lkotlin/Unit;", "Lkotlin/Unit;", "isOppositeDirection", "", "current", "newKey", "onUpdate", "getOnUpdate", "onRender2D", "getOnRender2D", "setupGame", "moveFood", "generateObstacles", "count", "generateOneObstacle", "checkHighScore", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSnakeGame.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnakeGame.kt\nnet/ccbluex/avocado/features/module/modules/fun/SnakeGame\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,277:1\n1755#2,3:278\n1755#2,3:281\n1755#2,3:284\n1755#2,3:287\n22#3,7:290\n22#3,7:297\n22#3,7:304\n*S KotlinDebug\n*F\n+ 1 SnakeGame.kt\nnet/ccbluex/avocado/features/module/modules/fun/SnakeGame\n*L\n244#1:278,3\n245#1:281,3\n265#1:284,3\n266#1:287,3\n58#1:290,7\n78#1:297,7\n135#1:304,7\n*E\n"})
public final class SnakeGame
extends Module {
    @NotNull
    public static final SnakeGame INSTANCE;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    private static final int BLOCK_SIZE = 10;
    private static final int FIELD_WIDTH = 200;
    private static final int FIELD_HEIGHT = 150;
    @NotNull
    private static final ListValue mode$delegate;
    @NotNull
    private static List<Point2i> obstacles;
    @NotNull
    private static List<Point2i> snake;
    private static int lastKey;
    @NotNull
    private static Point2i food;
    private static int score;
    private static int highScore;
    @NotNull
    private static final Unit onKey;
    @NotNull
    private static final Unit onUpdate;
    @NotNull
    private static final Unit onRender2D;

    private SnakeGame() {
        super("SnakeGame", Category.FUN, 0, false, null, null, false, false, false, false, 892, null);
    }

    private final String getMode() {
        return (String)mode$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    @Override
    public void onEnable() {
        this.setupGame();
    }

    @Override
    public void onDisable() {
        this.checkHighScore();
        this.setupGame();
    }

    private final int getSpeed() {
        return switch (this.getMode()) {
            case "Easy" -> 3;
            case "Normal" -> 2;
            case "Hard" -> 2;
            default -> 3;
        };
    }

    @NotNull
    public final Unit getOnKey() {
        return onKey;
    }

    private final boolean isOppositeDirection(int current, int newKey) {
        return current == 205 && newKey == 203 || current == 203 && newKey == 205 || current == 200 && newKey == 208 || current == 208 && newKey == 200;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    private final void setupGame() {
        snake.clear();
        snake.add(new Point2i(0, 0));
        this.moveFood();
        lastKey = 208;
        score = 0;
        switch (this.getMode()) {
            case "Hard": {
                this.generateObstacles(7);
                break;
            }
            case "Easy": 
            case "Normal": {
                obstacles.clear();
            }
        }
    }

    private final void moveFood() {
        int px = 0;
        int py = 0;
        while (true) {
            boolean bl;
            block8: {
                Point2i it;
                boolean bl2;
                boolean $i$f$any;
                Iterable $this$any$iv;
                block7: {
                    px = RandomUtils.INSTANCE.nextInt(0, 20);
                    py = RandomUtils.INSTANCE.nextInt(0, 15);
                    $this$any$iv = snake;
                    $i$f$any = false;
                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        bl2 = false;
                    } else {
                        for (Object element$iv : $this$any$iv) {
                            it = (Point2i)element$iv;
                            boolean bl3 = false;
                            if (!(it.x == px && it.y == py)) continue;
                            bl2 = true;
                            break block7;
                        }
                        bl2 = false;
                    }
                }
                if (bl2) continue;
                $this$any$iv = obstacles;
                $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        it = (Point2i)element$iv;
                        boolean bl4 = false;
                        if (!(it.x == px && it.y == py)) continue;
                        bl = true;
                        break block8;
                    }
                    bl = false;
                }
            }
            if (!bl) break;
        }
        food = new Point2i(px, py);
    }

    private final void generateObstacles(int count2) {
        obstacles.clear();
        int n = 0;
        while (n < count2) {
            int it = n++;
            boolean bl = false;
            INSTANCE.generateOneObstacle();
        }
    }

    private final void generateOneObstacle() {
        int ox = 0;
        int oy = 0;
        while (true) {
            boolean bl;
            block8: {
                Point2i it;
                boolean bl2;
                boolean $i$f$any;
                Iterable $this$any$iv;
                block7: {
                    ox = RandomUtils.INSTANCE.nextInt(0, 20);
                    oy = RandomUtils.INSTANCE.nextInt(0, 15);
                    if (ox == SnakeGame.snake.get((int)0).x && oy == SnakeGame.snake.get((int)0).y) continue;
                    $this$any$iv = obstacles;
                    $i$f$any = false;
                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                        bl2 = false;
                    } else {
                        for (Object element$iv : $this$any$iv) {
                            it = (Point2i)element$iv;
                            boolean bl3 = false;
                            if (!(it.x == ox && it.y == oy)) continue;
                            bl2 = true;
                            break block7;
                        }
                        bl2 = false;
                    }
                }
                if (bl2) continue;
                $this$any$iv = snake;
                $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        it = (Point2i)element$iv;
                        boolean bl4 = false;
                        if (!(it.x == ox && it.y == oy)) continue;
                        bl = true;
                        break block8;
                    }
                    bl = false;
                }
            }
            if (!bl) break;
        }
        obstacles.add(new Point2i(ox, oy));
    }

    private final void checkHighScore() {
        if (score > highScore) {
            highScore = score;
        }
    }

    private static final Unit onKey$lambda$0(KeyEvent event2) {
        Intrinsics.checkNotNullParameter(event2, "event");
        int key = event2.getKey();
        if (key == 1) {
            INSTANCE.toggle();
            return Unit.INSTANCE;
        }
        if (!(key != 205 && key != 203 && key != 200 && key != 208 || INSTANCE.isOppositeDirection(lastKey, key))) {
            lastKey = key;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        block26: {
            block27: {
                Intrinsics.checkNotNullParameter(it, "it");
                EntityPlayerSP entityPlayerSP = SnakeGame.INSTANCE.getMc().thePlayer;
                if (entityPlayerSP == null) {
                    return Unit.INSTANCE;
                }
                EntityPlayerSP player = entityPlayerSP;
                if (player.ticksExisted % INSTANCE.getSpeed() != 0) break block26;
                if (SnakeGame.snake.get((int)0).x != SnakeGame.food.x || SnakeGame.snake.get((int)0).y != SnakeGame.food.y) break block27;
                int n = score;
                score = n + 1;
                switch (INSTANCE.getMode()) {
                    case "Easy": {
                        if (score % 3 == 0) {
                            INSTANCE.generateOneObstacle();
                        }
                        if (score % 10 != 0 || !(!((Collection)obstacles).isEmpty())) break;
                        obstacles.remove(CollectionsKt.getLastIndex(obstacles));
                        break;
                    }
                    case "Normal": {
                        if (score % 2 == 0) {
                            INSTANCE.generateOneObstacle();
                        }
                        if (score % 5 != 0 || !(!((Collection)obstacles).isEmpty())) break;
                        obstacles.remove(CollectionsKt.getLastIndex(obstacles));
                        break;
                    }
                    case "Hard": {
                        if (score % 5 != 0 || !(!((Collection)obstacles).isEmpty())) break;
                        obstacles.remove(CollectionsKt.getLastIndex(obstacles));
                    }
                }
                INSTANCE.moveFood();
                snake.add(new Point2i(SnakeGame.snake.get((int)0).x, SnakeGame.snake.get((int)0).y));
            }
            for (int i2 = snake.size() - 1; 0 < i2; --i2) {
                SnakeGame.snake.get((int)i2).x = SnakeGame.snake.get((int)(i2 - 1)).x;
                SnakeGame.snake.get((int)i2).y = SnakeGame.snake.get((int)(i2 - 1)).y;
            }
            switch (lastKey) {
                case 205: {
                    Point2i point2i = snake.get(0);
                    int n = point2i.x;
                    point2i.x = n + 1;
                    break;
                }
                case 203: {
                    Point2i point2i = snake.get(0);
                    int n = point2i.x;
                    point2i.x = n + -1;
                    break;
                }
                case 200: {
                    Point2i point2i = snake.get(0);
                    int n = point2i.y;
                    point2i.y = n + -1;
                    break;
                }
                case 208: {
                    Point2i point2i = snake.get(0);
                    int n = point2i.y;
                    point2i.y = n + 1;
                }
            }
            if (Intrinsics.areEqual(INSTANCE.getMode(), "Hard")) {
                for (Point2i obs : obstacles) {
                    if (SnakeGame.snake.get((int)0).x != obs.x || SnakeGame.snake.get((int)0).y != obs.y) continue;
                    INSTANCE.checkHighScore();
                    INSTANCE.setupGame();
                    return Unit.INSTANCE;
                }
            }
            int n = snake.size();
            for (int i3 = 1; i3 < n; ++i3) {
                if (SnakeGame.snake.get((int)i3).x != SnakeGame.snake.get((int)0).x || SnakeGame.snake.get((int)i3).y != SnakeGame.snake.get((int)0).y) continue;
                INSTANCE.checkHighScore();
                INSTANCE.setupGame();
                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit onRender2D$lambda$2(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ScaledResolution sr = new ScaledResolution(INSTANCE.getMc());
        int w = sr.getScaledWidth();
        int h = sr.getScaledHeight();
        float sx = w / 2 - 100;
        float sy = h / 2 - 75;
        for (int i2 = 0; i2 < 18; ++i2) {
            RenderUtils.INSTANCE.drawGradientRect((int)sx - i2 + 4, (int)sy - i2 - 3, (int)sx + 200 + i2 - 4, (int)sy + 150 + i2 - 4, new Color(0, 0, 0, 120).getRGB(), new Color(0, 0, 0, 120).getRGB(), 0.0f);
            RenderUtils.INSTANCE.drawBorder(sx - (float)i2 + (float)15, sy - (float)i2 + (float)15, sx + (float)200 + (float)i2 - (float)15, sy + (float)150 + (float)i2 - (float)15, 1.0f, new Color(6, 70, 255, 120).getRGB());
        }
        RenderUtils.INSTANCE.drawRect(sx, sy, sx + (float)200, sy + (float)150, new Color(30, 0, 0, 0).getRGB());
        float foodX = (float)(SnakeGame.food.x * 10) + sx;
        float foodY = (float)(SnakeGame.food.y * 10) + sy;
        Color foodColor = ColorUtils.INSTANCE.fade(new Color(255, 15, 15), 1, 3);
        RenderUtils.INSTANCE.drawRect(foodX, foodY, foodX + (float)10, foodY + (float)10, foodColor.getRGB());
        for (Point2i obs : obstacles) {
            float ox = (float)(obs.x * 10) + sx;
            float oy = (float)(obs.y * 10) + sy;
            Color obsColor = ColorUtils.INSTANCE.fade(new Color(255, 255, 0), 1, 3);
            RenderUtils.INSTANCE.drawRect(ox, oy, ox + (float)10, oy + (float)10, obsColor.getRGB());
        }
        int obs = ((Collection)snake).size();
        for (int i3 = 0; i3 < obs; ++i3) {
            float segX = (float)(SnakeGame.snake.get((int)i3).x * 10) + sx;
            float segY = (float)(SnakeGame.snake.get((int)i3).y * 10) + sy;
            Color segColor = ColorUtils.INSTANCE.fade(new Color(255, 253, 255), i3, snake.size());
            RenderUtils.INSTANCE.drawRect(segX, segY, segX + (float)10, segY + (float)10, segColor.getRGB());
        }
        float headPixelX = (float)(SnakeGame.snake.get((int)0).x * 10) + sx;
        float headPixelY = (float)(SnakeGame.snake.get((int)0).y * 10) + sy;
        if (headPixelX >= sx + (float)200 || headPixelX < sx || headPixelY < sy || headPixelY >= sy + (float)150) {
            INSTANCE.checkHighScore();
            INSTANCE.setupGame();
        }
        Fonts.INSTANCE.getFontProductSans40().drawStringWithShadow("Score: \u00a7a" + score, sx, sy - 14.0f, new Color(220, 220, 220).getRGB());
        String hsText = "High Score: \u00a7a" + highScore;
        int hsTextWidth = Fonts.INSTANCE.getFontProductSans40().getStringWidth(hsText);
        int hsTextHeight = Fonts.INSTANCE.getFontProductSans40().FONT_HEIGHT;
        int hsX1 = (int)sx;
        int hsY1 = (int)(sy - (float)28);
        int hsX2 = hsX1 + hsTextWidth + 6;
        int hsY2 = hsY1 + hsTextHeight + 4;
        RenderUtils.INSTANCE.drawGradientRect(hsX1, hsY1, hsX2, hsY2, new Color(0, 0, 0, 120).getRGB(), new Color(0, 0, 0, 120).getRGB(), 0.0f);
        RenderUtils.INSTANCE.drawBorder((float)hsX1, (float)hsY1, (float)hsX2, (float)hsY2, 1.0f, new Color(6, 70, 255, 120).getRGB());
        Fonts.INSTANCE.getFontProductSans40().drawStringWithShadow(hsText, hsX1 + 3, hsY1 + 2, new Color(220, 220, 220).getRGB());
        Fonts.INSTANCE.getFontProductSans40().drawStringWithShadow("mode: " + INSTANCE.getMode(), sx + (float)200 - (float)50, sy - 14.0f, new Color(220, 220, 220).getRGB());
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        Object object = new KProperty[]{Reflection.property1(new PropertyReference1Impl(SnakeGame.class, "mode", "getMode()Ljava/lang/String;", 0))};
        $$delegatedProperties = object;
        INSTANCE = new SnakeGame();
        object = new String[]{"Easy", "Normal", "Hard"};
        mode$delegate = Configurable.choices$default(INSTANCE, "Mode", (String[])object, "Easy", null, 8, null);
        obstacles = new ArrayList();
        snake = new ArrayList();
        lastKey = 208;
        food = new Point2i(0, 0);
        object = INSTANCE;
        Function1<Event, Unit> action$iv = SnakeGame::onKey$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(KeyEvent.class, new EventHook<KeyEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onKey = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = SnakeGame::onUpdate$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<KeyEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = SnakeGame::onRender2D$lambda$2;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<KeyEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
    }
}

