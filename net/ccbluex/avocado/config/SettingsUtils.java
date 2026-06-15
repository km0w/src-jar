/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.config;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.file.FileManager;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J \u0010\r\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011\u00a8\u0006\u0014"}, d2={"Lnet/ccbluex/avocado/config/SettingsUtils;", "", "<init>", "()V", "applyScript", "", "script", "", "setToggle", "module", "Lnet/ccbluex/avocado/features/module/Module;", "value", "setBind", "setValue", "valueName", "generateScript", "values", "", "binds", "states", "Avocado"})
@SourceDebugExtension(value={"SMAP\nSettingsUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingsUtils.kt\nnet/ccbluex/avocado/config/SettingsUtils\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,73:1\n1317#2:74\n1318#2:77\n37#3,2:75\n*S KotlinDebug\n*F\n+ 1 SettingsUtils.kt\nnet/ccbluex/avocado/config/SettingsUtils\n*L\n10#1:74\n10#1:77\n15#1:75,2\n*E\n"})
public final class SettingsUtils {
    @NotNull
    public static final SettingsUtils INSTANCE = new SettingsUtils();

    private SettingsUtils() {
    }

    public final void applyScript(@NotNull String script) {
        Intrinsics.checkNotNullParameter(script, "script");
        Sequence<String> $this$forEach$iv = StringsKt.lineSequence(script);
        boolean $i$f$forEach = false;
        Iterator<String> iterator2 = $this$forEach$iv.iterator();
        while (iterator2.hasNext()) {
            Module module;
            String element$iv;
            String s = element$iv = iterator2.next();
            boolean bl = false;
            if (((CharSequence)s).length() == 0 || StringsKt.startsWith$default(s, "#", false, 2, null)) continue;
            String[] stringArray = new String[]{" "};
            Collection $this$toTypedArray$iv = StringsKt.split$default((CharSequence)s, stringArray, false, 0, 6, null);
            boolean $i$f$toTypedArray = false;
            Collection thisCollection$iv = $this$toTypedArray$iv;
            String[] args2 = thisCollection$iv.toArray(new String[0]);
            if (args2.length < 3) continue;
            String moduleName = args2[0];
            String valueName = args2[1];
            String value = args2[2];
            if (Avocado.INSTANCE.getModuleManager().get(moduleName) == null) continue;
            String string = valueName;
            if (Intrinsics.areEqual(string, "toggle")) {
                INSTANCE.setToggle(module, value);
                continue;
            }
            if (Intrinsics.areEqual(string, "bind")) {
                INSTANCE.setBind(module, value);
                continue;
            }
            INSTANCE.setValue(module, valueName, value);
        }
        FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getValuesConfig(), false, 2, null);
    }

    private final void setToggle(Module module, String value) {
        module.setState(Boolean.parseBoolean(value));
    }

    private final void setBind(Module module, String value) {
        module.setKeyBind(Keyboard.getKeyIndex(value));
    }

    private final void setValue(Module module, String valueName, String value) {
        Value<?> value2;
        Value<?> value3 = value2 = module.get(valueName);
        if (value3 == null) {
            return;
        }
        Value<?> moduleValue = value3;
        try {
            moduleValue.fromText(value);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @NotNull
    public final String generateScript(boolean values2, boolean binds, boolean states) {
        StringBuilder stringBuilder;
        StringBuilder $this$generateScript_u24lambda_u241 = stringBuilder = new StringBuilder();
        boolean bl = false;
        for (Module module : Avocado.INSTANCE.getModuleManager()) {
            if (values2) {
                for (Value<?> value : module.getValues()) {
                    String valueString = module.getName() + " " + value.getName() + " " + value.toText();
                    if (!(!StringsKt.isBlank(valueString))) continue;
                    StringBuilder stringBuilder2 = $this$generateScript_u24lambda_u241.append(valueString);
                    Intrinsics.checkNotNullExpressionValue(stringBuilder2, "append(...)");
                    Intrinsics.checkNotNullExpressionValue(stringBuilder2.append('\n'), "append(...)");
                }
            }
            if (states) {
                StringBuilder stringBuilder3 = $this$generateScript_u24lambda_u241.append(module.getName() + " toggle " + module.getState());
                Intrinsics.checkNotNullExpressionValue(stringBuilder3, "append(...)");
                Intrinsics.checkNotNullExpressionValue(stringBuilder3.append('\n'), "append(...)");
            }
            if (!binds) continue;
            StringBuilder stringBuilder4 = $this$generateScript_u24lambda_u241.append(module.getName() + " bind " + Keyboard.getKeyName(module.getKeyBind()));
            Intrinsics.checkNotNullExpressionValue(stringBuilder4, "append(...)");
            Intrinsics.checkNotNullExpressionValue(stringBuilder4.append('\n'), "append(...)");
        }
        String string = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ((Object)StringsKt.trimEnd((CharSequence)string)).toString();
    }
}

