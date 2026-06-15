/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.remapper.injection.transformers.handlers;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.script.remapper.Remapper;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.Type;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007J\u001c\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007J\u001c\u0010\u000b\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0007\u00a8\u0006\f"}, d2={"Lnet/ccbluex/avocado/script/remapper/injection/transformers/handlers/AbstractJavaLinkerHandler;", "", "<init>", "()V", "addMember", "", "clazz", "Ljava/lang/Class;", "name", "accessibleObject", "Ljava/lang/reflect/AccessibleObject;", "setPropertyGetter", "Avocado"})
public final class AbstractJavaLinkerHandler {
    @NotNull
    public static final AbstractJavaLinkerHandler INSTANCE = new AbstractJavaLinkerHandler();

    private AbstractJavaLinkerHandler() {
    }

    @JvmStatic
    @NotNull
    public static final String addMember(@NotNull Class<?> clazz, @NotNull String name, @NotNull AccessibleObject accessibleObject) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(accessibleObject, "accessibleObject");
        if (!(accessibleObject instanceof Method)) {
            return name;
        }
        Class<?> currentClass = clazz;
        while (!Intrinsics.areEqual(currentClass.getName(), "java.lang.Object")) {
            String string = Type.getMethodDescriptor((Method)accessibleObject);
            Intrinsics.checkNotNullExpressionValue(string, "getMethodDescriptor(...)");
            String remapped = Remapper.INSTANCE.remapMethod(currentClass, name, string);
            if (!Intrinsics.areEqual(remapped, name)) {
                return remapped;
            }
            if (currentClass.getSuperclass() == null) break;
            currentClass = currentClass.getSuperclass();
        }
        return name;
    }

    @JvmStatic
    @NotNull
    public static final String addMember(@NotNull Class<?> clazz, @NotNull String name) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(name, "name");
        Class<?> currentClass = clazz;
        while (!Intrinsics.areEqual(currentClass.getName(), "java.lang.Object")) {
            String remapped = Remapper.INSTANCE.remapField(currentClass, name);
            if (!Intrinsics.areEqual(remapped, name)) {
                return remapped;
            }
            if (currentClass.getSuperclass() == null) break;
            currentClass = currentClass.getSuperclass();
        }
        return name;
    }

    @JvmStatic
    @NotNull
    public static final String setPropertyGetter(@NotNull Class<?> clazz, @NotNull String name) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(name, "name");
        Class<?> currentClass = clazz;
        while (!Intrinsics.areEqual(currentClass.getName(), "java.lang.Object")) {
            String remapped = Remapper.INSTANCE.remapField(currentClass, name);
            if (!Intrinsics.areEqual(remapped, name)) {
                return remapped;
            }
            if (currentClass.getSuperclass() == null) break;
            currentClass = currentClass.getSuperclass();
        }
        return name;
    }
}

