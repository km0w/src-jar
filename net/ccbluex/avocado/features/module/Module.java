/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.features.module;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.event.Listenable;
import net.ccbluex.avocado.features.module.Category;
import net.ccbluex.avocado.features.module.ModuleKt;
import net.ccbluex.avocado.features.module.modules.misc.GameDetector;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.hud.HUD;
import net.ccbluex.avocado.ui.client.hud.element.elements.Arraylist;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notification;
import net.ccbluex.avocado.ui.client.hud.element.elements.Notifications;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.ClientUtilsKt;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.client.MinecraftInstanceKt;
import net.ccbluex.avocado.utils.extensions.TextExtensionsKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.timing.TickedActions;
import net.minecraft.client.Minecraft;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\n\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u00a2\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u000bJ\u0006\u0010@\u001a\u00020AJ\u0010\u0010B\u001a\u00020A2\u0006\u00103\u001a\u00020\u000bH\u0016J\b\u0010C\u001a\u00020AH\u0016J\b\u0010D\u001a\u00020AH\u0016J\b\u0010E\u001a\u00020AH\u0016J\u0014\u0010F\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b2\u0006\u0010G\u001a\u00020\u0005J\u0017\u0010H\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001b2\u0006\u0010G\u001a\u00020\u0005H\u0086\u0002J\b\u0010J\u001a\u00020\u000bH\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\t@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010$\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010&R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b+\u0010\u0017R\u001a\u0010,\u001a\u00020-X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010&R\u0011\u00106\u001a\u00020-\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u001a\u00108\u001a\u00020-X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b9\u0010/\"\u0004\b:\u00101R\u001a\u0010;\u001a\u00020-X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010/\"\u0004\b=\u00101R\u0016\u0010>\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b?\u0010\u0017R\u0011\u0010I\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\bI\u0010\u0019\u00a8\u0006K"}, d2={"Lnet/ccbluex/avocado/features/module/Module;", "Lnet/ccbluex/avocado/config/Configurable;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "Lnet/ccbluex/avocado/event/Listenable;", "name", "", "category", "Lnet/ccbluex/avocado/features/module/Category;", "defaultKeyBind", "", "canBeEnabled", "", "forcedDescription", "spacedName", "subjective", "gameDetecting", "defaultState", "defaultHidden", "<init>", "(Ljava/lang/String;Lnet/ccbluex/avocado/features/module/Category;IZLjava/lang/String;Ljava/lang/String;ZZZZ)V", "getCategory", "()Lnet/ccbluex/avocado/features/module/Category;", "getSpacedName", "()Ljava/lang/String;", "getGameDetecting", "()Z", "onlyInGameValue", "Lnet/ccbluex/avocado/config/Value;", "getName", "spaced", "keyBind", "getKeyBind", "()I", "setKeyBind", "(I)V", "<set-?>", "isHidden", "setHidden", "(Z)V", "isHidden$delegate", "Lnet/ccbluex/avocado/config/Value;", "resetValue", "description", "getDescription", "slideStep", "", "getSlideStep", "()F", "setSlideStep", "(F)V", "value", "state", "getState", "setState", "hue", "getHue", "slide", "getSlide", "setSlide", "yAnim", "getYAnim", "setYAnim", "tag", "getTag", "toggle", "", "onToggle", "onEnable", "onDisable", "onUnregister", "getValue", "valueName", "get", "isActive", "handleEvents", "Avocado"})
@SourceDebugExtension(value={"SMAP\nModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Module.kt\nnet/ccbluex/avocado/features/module/Module\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n1#2:199\n1863#3,2:200\n*S KotlinDebug\n*F\n+ 1 Module.kt\nnet/ccbluex/avocado/features/module/Module\n*L\n77#1:200,2\n*E\n"})
public class Module
extends Configurable
implements MinecraftInstance,
Listenable {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private final Category category;
    private final boolean canBeEnabled;
    @Nullable
    private final String forcedDescription;
    @NotNull
    private final String spacedName;
    private final boolean gameDetecting;
    @NotNull
    private final Value<Boolean> onlyInGameValue;
    private int keyBind;
    @NotNull
    private final Value isHidden$delegate;
    @NotNull
    private final Value<Boolean> resetValue;
    private float slideStep;
    private boolean state;
    private final float hue;
    private float slide;
    private float yAnim;

    public Module(@NotNull String name, @NotNull Category category, int defaultKeyBind, boolean canBeEnabled, @Nullable String forcedDescription, @NotNull String spacedName, boolean subjective, boolean gameDetecting, boolean defaultState, boolean defaultHidden) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter((Object)category, "category");
        Intrinsics.checkNotNullParameter(spacedName, "spacedName");
        super(name);
        this.category = category;
        this.canBeEnabled = canBeEnabled;
        this.forcedDescription = forcedDescription;
        this.spacedName = spacedName;
        this.gameDetecting = gameDetecting;
        if (subjective) {
            this.subjective();
        }
        this.onlyInGameValue = this.boolean("OnlyInGame", true, Module::onlyInGameValue$lambda$0).subjective().excludeWhen(!this.gameDetecting);
        this.keyBind = defaultKeyBind;
        this.isHidden$delegate = Configurable.boolean$default(this, "Hide", defaultHidden, null, 4, null).subjective().onChanged(Module::isHidden_delegate$lambda$1);
        this.resetValue = Configurable.boolean$default(this, "Reset", false, null, 4, null).subjective().onChange((arg_0, arg_1) -> Module.resetValue$lambda$3(this, arg_0, arg_1));
        this.state = defaultState;
        this.hue = RandomUtils.nextFloat$default(RandomUtils.INSTANCE, 0.0f, 0.0f, 3, null);
    }

    public /* synthetic */ Module(String string, Category category, int n, boolean bl, String string2, String string3, boolean bl2, boolean bl3, boolean bl4, boolean bl5, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            n = 0;
        }
        if ((n2 & 8) != 0) {
            bl = true;
        }
        if ((n2 & 0x10) != 0) {
            string2 = null;
        }
        if ((n2 & 0x20) != 0) {
            CharSequence charSequence = string;
            Regex regex = ModuleKt.access$getSPLIT_REGEX$p();
            int n3 = 0;
            string3 = SequencesKt.joinToString$default(regex.splitToSequence(charSequence, n3), " ", null, null, 0, null, null, 62, null);
        }
        if ((n2 & 0x40) != 0) {
            boolean bl6 = bl2 = category == Category.RENDER;
        }
        if ((n2 & 0x80) != 0) {
            bl3 = bl;
        }
        if ((n2 & 0x100) != 0) {
            bl4 = false;
        }
        if ((n2 & 0x200) != 0) {
            bl5 = false;
        }
        this(string, category, n, bl, string2, string3, bl2, bl3, bl4, bl5);
    }

    @NotNull
    public final Category getCategory() {
        return this.category;
    }

    @NotNull
    public final String getSpacedName() {
        return this.spacedName;
    }

    public final boolean getGameDetecting() {
        return this.gameDetecting;
    }

    @NotNull
    public final String getName(boolean spaced) {
        return spaced ? this.spacedName : this.getName();
    }

    public static /* synthetic */ String getName$default(Module module, boolean bl, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getName");
        }
        if ((n & 1) != 0) {
            bl = (Boolean)Arraylist.Companion.getSpacedModulesValue().get();
        }
        return module.getName(bl);
    }

    public final int getKeyBind() {
        return this.keyBind;
    }

    public final void setKeyBind(int keyBind) {
        this.keyBind = keyBind;
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getModulesConfig(), false, 2, null);
    }

    public final boolean isHidden() {
        return (Boolean)this.isHidden$delegate.getValue(this, (KProperty<?>)$$delegatedProperties[0]);
    }

    public final void setHidden(boolean bl) {
        this.isHidden$delegate.setValue(this, (KProperty<?>)$$delegatedProperties[0], bl);
    }

    @NotNull
    public final String getDescription() {
        String string = this.forcedDescription;
        if (string == null) {
            string = LanguageKt.translation("module." + TextExtensionsKt.toLowerCamelCase(this.getName()) + ".description", new Object[0]);
        }
        return string;
    }

    public final float getSlideStep() {
        return this.slideStep;
    }

    public final void setSlideStep(float f) {
        this.slideStep = f;
    }

    public final boolean getState() {
        return this.state;
    }

    public final void setState(boolean value) {
        if (this.state == value) {
            return;
        }
        this.onToggle(value);
        TickedActions.INSTANCE.clearTicked(this);
        if (!Avocado.INSTANCE.isStarting()) {
            try {
                Object v1;
                String description;
                String title;
                Pair<String, Notifications.SeverityType> state;
                block10: {
                    state = value ? TuplesKt.to("Enabled", Notifications.SeverityType.SUCCESS) : TuplesKt.to("Disabled", Notifications.SeverityType.RED_SUCCESS);
                    Object object = new Object[]{Module.getName$default(this, false, 1, null)};
                    CharSequence charSequence = LanguageKt.translation("notification.module" + state.getFirst(), (Object[])object);
                    object = new String[]{" "};
                    List texts = StringsKt.split$default(charSequence, (String[])object, false, 0, 6, null);
                    object = TuplesKt.to(texts.get(0), texts.get(1));
                    title = (String)((Pair)object).component1();
                    description = (String)((Pair)object).component2();
                    MinecraftInstanceKt.playSound$default(this.getMc(), MinecraftInstanceKt.asResourceLocation("random.click"), 0.0f, 2, null);
                    Iterable iterable = HUD.INSTANCE.getNotifications();
                    for (Object t : iterable) {
                        Notification it = (Notification)t;
                        boolean bl = false;
                        if (!(!Intrinsics.areEqual(it.getTitle(), title) && Intrinsics.areEqual(it.getDescription(), description))) continue;
                        v1 = t;
                        break block10;
                    }
                    v1 = null;
                }
                Notification it = v1;
                boolean bl = false;
                if (it == null || it.getFadeState().ordinal() > 1) {
                    HUD.INSTANCE.addNotification(new Notification(title, description, 0L, state.getSecond(), 4, null));
                } else {
                    it.replaceModuleNotification(title, description, state.getSecond());
                }
            }
            catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (value) {
            this.onEnable();
            if (this.canBeEnabled) {
                this.state = true;
            }
        } else {
            this.onDisable();
            this.state = false;
        }
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getModulesConfig(), false, 2, null);
    }

    public final float getHue() {
        return this.hue;
    }

    public final float getSlide() {
        return this.slide;
    }

    public final void setSlide(float f) {
        this.slide = f;
    }

    public final float getYAnim() {
        return this.yAnim;
    }

    public final void setYAnim(float f) {
        this.yAnim = f;
    }

    @Nullable
    public String getTag() {
        return null;
    }

    public final void toggle() {
        this.setState(!this.state);
    }

    public void onToggle(boolean state) {
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void onUnregister() {
    }

    @Nullable
    public final Value<?> getValue(@NotNull String valueName) {
        Object v0;
        block1: {
            Intrinsics.checkNotNullParameter(valueName, "valueName");
            Iterable iterable = this.getValues();
            for (Object t : iterable) {
                Value it = (Value)t;
                boolean bl = false;
                if (!StringsKt.equals(it.getName(), valueName, true)) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        return v0;
    }

    @Nullable
    public final Value<?> get(@NotNull String valueName) {
        Intrinsics.checkNotNullParameter(valueName, "valueName");
        return this.getValue(valueName);
    }

    public final boolean isActive() {
        return !this.gameDetecting || this.onlyInGameValue.get() == false || GameDetector.INSTANCE.isInGame();
    }

    @Override
    public boolean handleEvents() {
        return this.state && this.isActive();
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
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

    private static final boolean onlyInGameValue$lambda$0() {
        return GameDetector.INSTANCE.getState();
    }

    private static final Unit isHidden_delegate$lambda$1(boolean it) {
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getModulesConfig(), false, 2, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final boolean resetValue$lambda$3(Module this$0, boolean bl, boolean bl2) {
        try {
            Iterable $this$forEach$iv = this$0.getValues();
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Value it = (Value)element$iv;
                boolean bl3 = false;
                if (it == this$0) continue;
                it.resetValue();
            }
        }
        catch (Exception any2) {
            ClientUtils.INSTANCE.getLOGGER().error("Failed to reset all values", (Throwable)any2);
            ClientUtilsKt.chat("Failed to reset all values: " + any2.getMessage());
        }
        finally {
            HUD.INSTANCE.addNotification(new Notification(this$0.spacedName, "Successfully reset settings", 0L, null, 12, null));
            FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
        }
        return false;
    }

    static {
        KProperty[] kPropertyArray = new KProperty[]{Reflection.mutableProperty1(new MutablePropertyReference1Impl(Module.class, "isHidden", "isHidden()Z", 0))};
        $$delegatedProperties = kPropertyArray;
    }
}

