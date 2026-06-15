/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module.modules.misc;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.file.configs.FriendsConfig;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.render.ColorUtils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Mouse;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t\u00a8\u0006\u000b"}, d2={"Lnet/ccbluex/avocado/features/module/modules/misc/MidClick;", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "()V", "wasDown", "", "onRender", "", "getOnRender", "()Lkotlin/Unit;", "Lkotlin/Unit;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nMidClick.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MidClick.kt\nnet/ccbluex/avocado/features/module/modules/misc/MidClick\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,47:1\n22#2,7:48\n*S KotlinDebug\n*F\n+ 1 MidClick.kt\nnet/ccbluex/avocado/features/module/modules/misc/MidClick\n*L\n22#1:48,7\n*E\n"})
public final class MidClick
extends Module {
    @NotNull
    public static final MidClick INSTANCE;
    private static boolean wasDown;
    @NotNull
    private static final Unit onRender;

    private MidClick() {
        super("MidClick", Category.MISC, 0, false, null, null, true, false, false, false, 828, null);
    }

    @NotNull
    public final Unit getOnRender() {
        return onRender;
    }

    private static final Unit onRender$lambda$0(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (MidClick.INSTANCE.getMc().currentScreen != null) {
            return Unit.INSTANCE;
        }
        if (!wasDown && Mouse.isButtonDown(2)) {
            Entity entity = MidClick.INSTANCE.getMc().objectMouseOver.entityHit;
            if (entity instanceof EntityPlayer) {
                String string = ((EntityPlayer)entity).getName();
                Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
                String playerName = ColorUtils.INSTANCE.stripColor(string);
                if (!FileManager.INSTANCE.getFriendsConfig().isFriend(playerName)) {
                    FriendsConfig.addFriend$default(FileManager.INSTANCE.getFriendsConfig(), playerName, null, 2, null);
                    FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getFriendsConfig(), false, 2, null);
                    ClientUtilsKt.chat("\u00a7a\u00a7l" + playerName + "\u00a7c was added to your friends.");
                } else {
                    FileManager.INSTANCE.getFriendsConfig().removeFriend(playerName);
                    FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getFriendsConfig(), false, 2, null);
                    ClientUtilsKt.chat("\u00a7a\u00a7l" + playerName + "\u00a7c was removed from your friends.");
                }
            } else {
                ClientUtilsKt.chat("\u00a7c\u00a7lError: \u00a7aYou need to select a player.");
            }
        }
        wasDown = Mouse.isButtonDown(2);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$handler_u24default$iv;
        INSTANCE = new MidClick();
        Listenable listenable = INSTANCE;
        Function1<Render2DEvent, Unit> action$iv = MidClick::onRender$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render2DEvent>((Listenable)$this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender = Unit.INSTANCE;
    }
}

