/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.api.global;

import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.ScriptObjectMirror;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.config.BlockValue;
import net.ccbluex.avocado.config.BoolValue;
import net.ccbluex.avocado.config.Configurable;
import net.ccbluex.avocado.config.FloatValue;
import net.ccbluex.avocado.config.FontValue;
import net.ccbluex.avocado.config.IntValue;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.TextValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.script.api.global.SettingKt;
import net.ccbluex.avocado.ui.font.Fonts;
import net.minecraft.client.gui.FontRenderer;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/script/api/global/Setting;", "Lnet/ccbluex/avocado/config/Configurable;", "<init>", "()V", "boolean", "Lnet/ccbluex/avocado/config/BoolValue;", "settingInfo", "Ljdk/nashorn/api/scripting/JSObject;", "integer", "Lnet/ccbluex/avocado/config/IntValue;", "float", "Lnet/ccbluex/avocado/config/FloatValue;", "text", "Lnet/ccbluex/avocado/config/TextValue;", "block", "Lnet/ccbluex/avocado/config/BlockValue;", "list", "Lnet/ccbluex/avocado/config/ListValue;", "font", "Lnet/ccbluex/avocado/config/FontValue;", "Avocado"})
public final class Setting
extends Configurable {
    @NotNull
    public static final Setting INSTANCE = new Setting();

    private Setting() {
        super("ScriptSetting");
    }

    @JvmStatic
    @NotNull
    public static final BoolValue boolean(@NotNull JSObject settingInfo) {
        Intrinsics.checkNotNullParameter(settingInfo, "settingInfo");
        Object object = SettingKt.access$get(settingInfo, "name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        Object object2 = SettingKt.access$get(settingInfo, "default");
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean bl = (Boolean)object2;
        Object object3 = SettingKt.access$get(settingInfo, "isSupported");
        ScriptObjectMirror isSupportedCallback = object3 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object3 : null;
        Object object4 = SettingKt.access$get(settingInfo, "onChange");
        ScriptObjectMirror onChangeCallback = object4 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object4 : null;
        Value<Boolean> value = SettingKt.access$get(settingInfo, "onChanged");
        ScriptObjectMirror onChangedCallback = value instanceof ScriptObjectMirror ? (ScriptObjectMirror)((Object)value) : null;
        value = INSTANCE.boolean(name, bl, () -> Setting.boolean$lambda$0(isSupportedCallback)).onChange((arg_0, arg_1) -> Setting.boolean$lambda$1(onChangeCallback, arg_0, arg_1)).onChanged(arg_0 -> Setting.boolean$lambda$2(onChangedCallback, arg_0));
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.BoolValue");
        return (BoolValue)value;
    }

    @JvmStatic
    @NotNull
    public static final IntValue integer(@NotNull JSObject settingInfo) {
        Intrinsics.checkNotNullParameter(settingInfo, "settingInfo");
        Object object = SettingKt.access$get(settingInfo, "name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        Object object2 = SettingKt.access$get(settingInfo, "default");
        Intrinsics.checkNotNull(object2);
        int n = SettingKt.access$toInt(object2);
        Object object3 = SettingKt.access$get(settingInfo, "min");
        Intrinsics.checkNotNull(object3);
        int min = SettingKt.access$toInt(object3);
        Object object4 = SettingKt.access$get(settingInfo, "max");
        Intrinsics.checkNotNull(object4);
        int max = SettingKt.access$toInt(object4);
        Object object5 = SettingKt.access$get(settingInfo, "isSupported");
        ScriptObjectMirror isSupportedCallback = object5 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object5 : null;
        Object object6 = SettingKt.access$get(settingInfo, "onChange");
        ScriptObjectMirror onChangeCallback = object6 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object6 : null;
        Value<Integer> value = SettingKt.access$get(settingInfo, "onChanged");
        ScriptObjectMirror onChangedCallback = value instanceof ScriptObjectMirror ? (ScriptObjectMirror)((Object)value) : null;
        value = Configurable.int$default(INSTANCE, name, n, new IntRange(min, max), null, () -> Setting.integer$lambda$3(isSupportedCallback), 8, null).onChange((arg_0, arg_1) -> Setting.integer$lambda$4(onChangeCallback, arg_0, arg_1)).onChanged(arg_0 -> Setting.integer$lambda$5(onChangedCallback, arg_0));
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.IntValue");
        return (IntValue)value;
    }

    @JvmStatic
    @NotNull
    public static final FloatValue float(@NotNull JSObject settingInfo) {
        Intrinsics.checkNotNullParameter(settingInfo, "settingInfo");
        Object object = SettingKt.access$get(settingInfo, "name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        Object object2 = SettingKt.access$get(settingInfo, "default");
        Intrinsics.checkNotNull(object2);
        float f = SettingKt.access$toFloat(object2);
        Object object3 = SettingKt.access$get(settingInfo, "min");
        Intrinsics.checkNotNull(object3);
        float min = SettingKt.access$toFloat(object3);
        Object object4 = SettingKt.access$get(settingInfo, "max");
        Intrinsics.checkNotNull(object4);
        float max = SettingKt.access$toFloat(object4);
        Object object5 = SettingKt.access$get(settingInfo, "isSupported");
        ScriptObjectMirror isSupportedCallback = object5 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object5 : null;
        Object object6 = SettingKt.access$get(settingInfo, "onChange");
        ScriptObjectMirror onChangeCallback = object6 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object6 : null;
        Value<Float> value = SettingKt.access$get(settingInfo, "onChanged");
        ScriptObjectMirror onChangedCallback = value instanceof ScriptObjectMirror ? (ScriptObjectMirror)((Object)value) : null;
        value = Configurable.float$default(INSTANCE, name, f, RangesKt.rangeTo(min, max), null, () -> Setting.float$lambda$6(isSupportedCallback), 8, null).onChange((arg_0, arg_1) -> Setting.float$lambda$7(onChangeCallback, arg_0, arg_1)).onChanged(arg_0 -> Setting.float$lambda$8(onChangedCallback, arg_0));
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.FloatValue");
        return (FloatValue)value;
    }

    @JvmStatic
    @NotNull
    public static final TextValue text(@NotNull JSObject settingInfo) {
        Intrinsics.checkNotNullParameter(settingInfo, "settingInfo");
        Object object = SettingKt.access$get(settingInfo, "name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        Object object2 = SettingKt.access$get(settingInfo, "default");
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.String");
        String string = (String)object2;
        Object object3 = SettingKt.access$get(settingInfo, "isSupported");
        ScriptObjectMirror isSupportedCallback = object3 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object3 : null;
        Object object4 = SettingKt.access$get(settingInfo, "onChange");
        ScriptObjectMirror onChangeCallback = object4 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object4 : null;
        Value<String> value = SettingKt.access$get(settingInfo, "onChanged");
        ScriptObjectMirror onChangedCallback = value instanceof ScriptObjectMirror ? (ScriptObjectMirror)((Object)value) : null;
        value = INSTANCE.text(name, string, () -> Setting.text$lambda$9(isSupportedCallback)).onChange((arg_0, arg_1) -> Setting.text$lambda$10(onChangeCallback, arg_0, arg_1)).onChanged(arg_0 -> Setting.text$lambda$11(onChangedCallback, arg_0));
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.TextValue");
        return (TextValue)value;
    }

    @JvmStatic
    @NotNull
    public static final BlockValue block(@NotNull JSObject settingInfo) {
        Intrinsics.checkNotNullParameter(settingInfo, "settingInfo");
        Object object = SettingKt.access$get(settingInfo, "name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        Object object2 = SettingKt.access$get(settingInfo, "default");
        Intrinsics.checkNotNull(object2);
        int n = SettingKt.access$toInt(object2);
        Object object3 = SettingKt.access$get(settingInfo, "isSupported");
        ScriptObjectMirror isSupportedCallback = object3 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object3 : null;
        Object object4 = SettingKt.access$get(settingInfo, "onChange");
        ScriptObjectMirror onChangeCallback = object4 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object4 : null;
        Value<Integer> value = SettingKt.access$get(settingInfo, "onChanged");
        ScriptObjectMirror onChangedCallback = value instanceof ScriptObjectMirror ? (ScriptObjectMirror)((Object)value) : null;
        value = INSTANCE.block(name, n, () -> Setting.block$lambda$12(isSupportedCallback)).onChange((arg_0, arg_1) -> Setting.block$lambda$13(onChangeCallback, arg_0, arg_1)).onChanged(arg_0 -> Setting.block$lambda$14(onChangedCallback, arg_0));
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.BlockValue");
        return (BlockValue)value;
    }

    @JvmStatic
    @NotNull
    public static final ListValue list(@NotNull JSObject settingInfo) {
        Intrinsics.checkNotNullParameter(settingInfo, "settingInfo");
        Object object = SettingKt.access$get(settingInfo, "name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        Object object2 = ScriptUtils.convert(SettingKt.access$get(settingInfo, "values"), String[].class);
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
        String[] values2 = (String[])object2;
        Object object3 = SettingKt.access$get(settingInfo, "default");
        Intrinsics.checkNotNull(object3, "null cannot be cast to non-null type kotlin.String");
        String string = (String)object3;
        Object object4 = SettingKt.access$get(settingInfo, "isSupported");
        ScriptObjectMirror isSupportedCallback = object4 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object4 : null;
        Object object5 = SettingKt.access$get(settingInfo, "onChange");
        ScriptObjectMirror onChangeCallback = object5 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object5 : null;
        Value<String> value = SettingKt.access$get(settingInfo, "onChanged");
        ScriptObjectMirror onChangedCallback = value instanceof ScriptObjectMirror ? (ScriptObjectMirror)((Object)value) : null;
        value = INSTANCE.choices(name, values2, string, () -> Setting.list$lambda$15(isSupportedCallback)).onChange((arg_0, arg_1) -> Setting.list$lambda$16(onChangeCallback, arg_0, arg_1)).onChanged(arg_0 -> Setting.list$lambda$17(onChangedCallback, arg_0));
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.ListValue");
        return (ListValue)value;
    }

    @JvmStatic
    @NotNull
    public static final FontValue font(@NotNull JSObject settingInfo) {
        Intrinsics.checkNotNullParameter(settingInfo, "settingInfo");
        Object object = SettingKt.access$get(settingInfo, "name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        Object object2 = SettingKt.access$get(settingInfo, "default");
        FontRenderer fontRenderer = object2 instanceof FontRenderer ? (FontRenderer)object2 : null;
        if (fontRenderer == null) {
            fontRenderer = Fonts.INSTANCE.getMinecraftFont();
        }
        FontRenderer fontRenderer2 = fontRenderer;
        object2 = SettingKt.access$get(settingInfo, "isSupported");
        ScriptObjectMirror isSupportedCallback = object2 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object2 : null;
        Object object3 = SettingKt.access$get(settingInfo, "onChange");
        ScriptObjectMirror onChangeCallback = object3 instanceof ScriptObjectMirror ? (ScriptObjectMirror)object3 : null;
        Value<FontRenderer> value = SettingKt.access$get(settingInfo, "onChanged");
        ScriptObjectMirror onChangedCallback = value instanceof ScriptObjectMirror ? (ScriptObjectMirror)((Object)value) : null;
        value = INSTANCE.font(name, fontRenderer2, () -> Setting.font$lambda$18(isSupportedCallback)).onChange((arg_0, arg_1) -> Setting.font$lambda$19(onChangeCallback, arg_0, arg_1)).onChanged(arg_0 -> Setting.font$lambda$20(onChangedCallback, arg_0));
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type net.ccbluex.avocado.config.FontValue");
        return (FontValue)value;
    }

    private static final boolean boolean$lambda$0(ScriptObjectMirror $isSupportedCallback) {
        ScriptObjectMirror scriptObjectMirror = $isSupportedCallback;
        Object object = scriptObjectMirror != null ? scriptObjectMirror.call(null, new Object[0]) : null;
        Boolean bl = object instanceof Boolean ? (Boolean)object : null;
        return bl != null ? bl : true;
    }

    private static final boolean boolean$lambda$1(ScriptObjectMirror $onChangeCallback, boolean old, boolean bl) {
        Object object;
        ScriptObjectMirror scriptObjectMirror = $onChangeCallback;
        if (scriptObjectMirror != null) {
            Object[] objectArray = new Object[]{old, bl};
            object = scriptObjectMirror.call(null, objectArray);
        } else {
            object = null;
        }
        Object object2 = object;
        Boolean bl2 = object2 instanceof Boolean ? (Boolean)object2 : null;
        return bl2 != null ? bl2 : bl;
    }

    private static final Unit boolean$lambda$2(ScriptObjectMirror $onChangedCallback, boolean bl) {
        block0: {
            ScriptObjectMirror scriptObjectMirror = $onChangedCallback;
            if (scriptObjectMirror == null) break block0;
            Object[] objectArray = new Object[]{bl};
            scriptObjectMirror.call(null, objectArray);
        }
        return Unit.INSTANCE;
    }

    private static final boolean integer$lambda$3(ScriptObjectMirror $isSupportedCallback) {
        ScriptObjectMirror scriptObjectMirror = $isSupportedCallback;
        Object object = scriptObjectMirror != null ? scriptObjectMirror.call(null, new Object[0]) : null;
        Boolean bl = object instanceof Boolean ? (Boolean)object : null;
        return bl != null ? bl : true;
    }

    private static final int integer$lambda$4(ScriptObjectMirror $onChangeCallback, int old, int n) {
        Object[] objectArray;
        Object object = $onChangeCallback;
        return object != null && (object = ((ScriptObjectMirror)object).call(null, objectArray = new Object[]{old, n})) != null ? SettingKt.access$toInt(object) : n;
    }

    private static final Unit integer$lambda$5(ScriptObjectMirror $onChangedCallback, int n) {
        block0: {
            ScriptObjectMirror scriptObjectMirror = $onChangedCallback;
            if (scriptObjectMirror == null) break block0;
            Object[] objectArray = new Object[]{n};
            scriptObjectMirror.call(null, objectArray);
        }
        return Unit.INSTANCE;
    }

    private static final boolean float$lambda$6(ScriptObjectMirror $isSupportedCallback) {
        ScriptObjectMirror scriptObjectMirror = $isSupportedCallback;
        Object object = scriptObjectMirror != null ? scriptObjectMirror.call(null, new Object[0]) : null;
        Boolean bl = object instanceof Boolean ? (Boolean)object : null;
        return bl != null ? bl : true;
    }

    private static final float float$lambda$7(ScriptObjectMirror $onChangeCallback, float old, float f) {
        Object[] objectArray;
        Object object = $onChangeCallback;
        return object != null && (object = ((ScriptObjectMirror)object).call(null, objectArray = new Object[]{Float.valueOf(old), Float.valueOf(f)})) != null ? SettingKt.access$toFloat(object) : f;
    }

    private static final Unit float$lambda$8(ScriptObjectMirror $onChangedCallback, float f) {
        block0: {
            ScriptObjectMirror scriptObjectMirror = $onChangedCallback;
            if (scriptObjectMirror == null) break block0;
            Object[] objectArray = new Object[]{Float.valueOf(f)};
            scriptObjectMirror.call(null, objectArray);
        }
        return Unit.INSTANCE;
    }

    private static final boolean text$lambda$9(ScriptObjectMirror $isSupportedCallback) {
        ScriptObjectMirror scriptObjectMirror = $isSupportedCallback;
        Object object = scriptObjectMirror != null ? scriptObjectMirror.call(null, new Object[0]) : null;
        Boolean bl = object instanceof Boolean ? (Boolean)object : null;
        return bl != null ? bl : true;
    }

    private static final String text$lambda$10(ScriptObjectMirror $onChangeCallback, String old, String string) {
        String string2;
        Object object;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(string, "new");
        ScriptObjectMirror scriptObjectMirror = $onChangeCallback;
        if (scriptObjectMirror != null) {
            Object[] objectArray = new Object[]{old, string};
            v1 = scriptObjectMirror.call(null, objectArray);
        } else {
            v1 = object = null;
        }
        if ((string2 = object instanceof String ? (String)object : null) == null) {
            string2 = string;
        }
        return string2;
    }

    private static final Unit text$lambda$11(ScriptObjectMirror $onChangedCallback, String string) {
        block0: {
            Intrinsics.checkNotNullParameter(string, "new");
            ScriptObjectMirror scriptObjectMirror = $onChangedCallback;
            if (scriptObjectMirror == null) break block0;
            Object[] objectArray = new Object[]{string};
            scriptObjectMirror.call(null, objectArray);
        }
        return Unit.INSTANCE;
    }

    private static final boolean block$lambda$12(ScriptObjectMirror $isSupportedCallback) {
        ScriptObjectMirror scriptObjectMirror = $isSupportedCallback;
        Object object = scriptObjectMirror != null ? scriptObjectMirror.call(null, new Object[0]) : null;
        Boolean bl = object instanceof Boolean ? (Boolean)object : null;
        return bl != null ? bl : true;
    }

    private static final int block$lambda$13(ScriptObjectMirror $onChangeCallback, int old, int n) {
        Object[] objectArray;
        Object object = $onChangeCallback;
        return object != null && (object = ((ScriptObjectMirror)object).call(null, objectArray = new Object[]{old, n})) != null ? SettingKt.access$toInt(object) : n;
    }

    private static final Unit block$lambda$14(ScriptObjectMirror $onChangedCallback, int n) {
        block0: {
            ScriptObjectMirror scriptObjectMirror = $onChangedCallback;
            if (scriptObjectMirror == null) break block0;
            Object[] objectArray = new Object[]{n};
            scriptObjectMirror.call(null, objectArray);
        }
        return Unit.INSTANCE;
    }

    private static final boolean list$lambda$15(ScriptObjectMirror $isSupportedCallback) {
        ScriptObjectMirror scriptObjectMirror = $isSupportedCallback;
        Object object = scriptObjectMirror != null ? scriptObjectMirror.call(null, new Object[0]) : null;
        Boolean bl = object instanceof Boolean ? (Boolean)object : null;
        return bl != null ? bl : true;
    }

    private static final String list$lambda$16(ScriptObjectMirror $onChangeCallback, String old, String string) {
        String string2;
        Object object;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(string, "new");
        ScriptObjectMirror scriptObjectMirror = $onChangeCallback;
        if (scriptObjectMirror != null) {
            Object[] objectArray = new Object[]{old, string};
            v1 = scriptObjectMirror.call(null, objectArray);
        } else {
            v1 = object = null;
        }
        if ((string2 = object instanceof String ? (String)object : null) == null) {
            string2 = string;
        }
        return string2;
    }

    private static final Unit list$lambda$17(ScriptObjectMirror $onChangedCallback, String string) {
        block0: {
            Intrinsics.checkNotNullParameter(string, "new");
            ScriptObjectMirror scriptObjectMirror = $onChangedCallback;
            if (scriptObjectMirror == null) break block0;
            Object[] objectArray = new Object[]{string};
            scriptObjectMirror.call(null, objectArray);
        }
        return Unit.INSTANCE;
    }

    private static final boolean font$lambda$18(ScriptObjectMirror $isSupportedCallback) {
        ScriptObjectMirror scriptObjectMirror = $isSupportedCallback;
        Object object = scriptObjectMirror != null ? scriptObjectMirror.call(null, new Object[0]) : null;
        Boolean bl = object instanceof Boolean ? (Boolean)object : null;
        return bl != null ? bl : true;
    }

    private static final FontRenderer font$lambda$19(ScriptObjectMirror $onChangeCallback, FontRenderer old, FontRenderer fontRenderer) {
        FontRenderer fontRenderer2;
        Object object;
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(fontRenderer, "new");
        ScriptObjectMirror scriptObjectMirror = $onChangeCallback;
        if (scriptObjectMirror != null) {
            Object[] objectArray = new Object[]{old, fontRenderer};
            v1 = scriptObjectMirror.call(null, objectArray);
        } else {
            v1 = object = null;
        }
        if ((fontRenderer2 = object instanceof FontRenderer ? (FontRenderer)object : null) == null) {
            fontRenderer2 = fontRenderer;
        }
        return fontRenderer2;
    }

    private static final Unit font$lambda$20(ScriptObjectMirror $onChangedCallback, FontRenderer fontRenderer) {
        block0: {
            Intrinsics.checkNotNullParameter(fontRenderer, "new");
            ScriptObjectMirror scriptObjectMirror = $onChangedCallback;
            if (scriptObjectMirror == null) break block0;
            Object[] objectArray = new Object[]{fontRenderer};
            scriptObjectMirror.call(null, objectArray);
        }
        return Unit.INSTANCE;
    }
}

