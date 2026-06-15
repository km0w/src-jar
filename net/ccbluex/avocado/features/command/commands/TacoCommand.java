/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.command.commands;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventHook;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.event.Render2DEvent;
import net.ccbluex.avocado.event.UpdateEvent;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.extensions.MathExtensionsKt;
import net.ccbluex.avocado.utils.render.RenderUtils;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0016\u00a2\u0006\u0002\u0010\u0017J!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u001f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0016\u00a2\u0006\u0002\u0010 R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0012R\u0013\u0010\u0018\u001a\u00020\u0014\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001c\u001a\u00020\u0014\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001d\u0010\u001a\u00a8\u0006!"}, d2={"Lnet/ccbluex/avocado/features/command/commands/TacoCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "Lnet/ccbluex/avocado/event/Listenable;", "<init>", "()V", "tacoToggle", "", "getTacoToggle", "()Z", "setTacoToggle", "(Z)V", "image", "", "running", "", "tacoTextures", "", "Lnet/minecraft/util/ResourceLocation;", "[Lnet/minecraft/util/ResourceLocation;", "execute", "", "args", "", "([Ljava/lang/String;)V", "onRender2D", "getOnRender2D", "()Lkotlin/Unit;", "Lkotlin/Unit;", "onUpdate", "getOnUpdate", "tabComplete", "", "([Ljava/lang/String;)Ljava/util/List;", "Avocado"})
@SourceDebugExtension(value={"SMAP\nTacoCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TacoCommand.kt\nnet/ccbluex/avocado/features/command/commands/TacoCommand\n+ 2 Listenable.kt\nnet/ccbluex/avocado/event/ListenableKt\n*L\n1#1,70:1\n22#2,7:71\n22#2,7:78\n*S KotlinDebug\n*F\n+ 1 TacoCommand.kt\nnet/ccbluex/avocado/features/command/commands/TacoCommand\n*L\n47#1:71,7\n58#1:78,7\n*E\n"})
public final class TacoCommand
extends Command
implements Listenable {
    @NotNull
    public static final TacoCommand INSTANCE;
    private static boolean tacoToggle;
    private static int image;
    private static float running;
    @NotNull
    private static final ResourceLocation[] tacoTextures;
    @NotNull
    private static final Unit onRender2D;
    @NotNull
    private static final Unit onUpdate;

    private TacoCommand() {
        super("taco", new String[0]);
    }

    public final boolean getTacoToggle() {
        return tacoToggle;
    }

    public final void setTacoToggle(boolean bl) {
        tacoToggle = bl;
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        tacoToggle = !tacoToggle;
        this.chat(tacoToggle ? "\u00a7aTACO TACO TACO. :)" : "\u00a7cYou made the little taco sad! :(");
    }

    @NotNull
    public final Unit getOnRender2D() {
        return onRender2D;
    }

    @NotNull
    public final Unit getOnUpdate() {
        return onUpdate;
    }

    @Override
    @NotNull
    public List<String> tabComplete(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        return CollectionsKt.listOf("TACO");
    }

    @Override
    public boolean handleEvents() {
        return Listenable.DefaultImpls.handleEvents(this);
    }

    @Override
    @NotNull
    public Listenable[] getSubListeners() {
        return Listenable.DefaultImpls.getSubListeners(this);
    }

    @Override
    @Nullable
    public Listenable getParent() {
        return Listenable.DefaultImpls.getParent(this);
    }

    private static final Unit onRender2D$lambda$0(Render2DEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!tacoToggle) {
            return Unit.INSTANCE;
        }
        ScaledResolution scaledResolution = new ScaledResolution(INSTANCE.getMc());
        int width = MathExtensionsKt.component1(scaledResolution);
        int height = MathExtensionsKt.component2(scaledResolution);
        RenderUtils.drawImage$default(RenderUtils.INSTANCE, tacoTextures[image], (int)(running += 0.15f * (float)RenderUtils.INSTANCE.getDeltaTime()), height - 60, 64, 32, null, 0.0f, 96, null);
        if ((float)width <= running) {
            running = -64.0f;
        }
        return Unit.INSTANCE;
    }

    private static final Unit onUpdate$lambda$1(UpdateEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!tacoToggle) {
            image = 0;
            return Unit.INSTANCE;
        }
        int n = image;
        image = n + 1;
        if (image >= tacoTextures.length) {
            image = 0;
        }
        return Unit.INSTANCE;
    }

    static {
        Listenable $this$handler_u24default$iv;
        INSTANCE = new TacoCommand();
        Object object = new ResourceLocation[]{new ResourceLocation("avocado/taco/1.png"), new ResourceLocation("avocado/taco/2.png"), new ResourceLocation("avocado/taco/3.png"), new ResourceLocation("avocado/taco/4.png"), new ResourceLocation("avocado/taco/5.png"), new ResourceLocation("avocado/taco/6.png"), new ResourceLocation("avocado/taco/7.png"), new ResourceLocation("avocado/taco/8.png"), new ResourceLocation("avocado/taco/9.png"), new ResourceLocation("avocado/taco/10.png"), new ResourceLocation("avocado/taco/11.png"), new ResourceLocation("avocado/taco/12.png")};
        tacoTextures = object;
        object = INSTANCE;
        Function1<Event, Unit> action$iv = TacoCommand::onRender2D$lambda$0;
        boolean always$iv = false;
        byte priority$iv = 0;
        boolean $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(Render2DEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onRender2D = Unit.INSTANCE;
        $this$handler_u24default$iv = INSTANCE;
        action$iv = TacoCommand::onUpdate$lambda$1;
        always$iv = false;
        priority$iv = 0;
        $i$f$handler = false;
        EventManager.INSTANCE.registerEventHook(UpdateEvent.class, new EventHook<Render2DEvent>($this$handler_u24default$iv, always$iv, priority$iv, action$iv));
        onUpdate = Unit.INSTANCE;
    }
}

