/*
 * Decompiled with CFR 0.152.
 */
package jdk.internal.dynalink.support;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import jdk.internal.dynalink.linker.MethodHandleTransformer;
import jdk.internal.dynalink.support.Lookup;

public class DefaultInternalObjectFilter
implements MethodHandleTransformer {
    private static final MethodHandle FILTER_VARARGS = new Lookup(MethodHandles.lookup()).findStatic(DefaultInternalObjectFilter.class, "filterVarArgs", MethodType.methodType(Object[].class, MethodHandle.class, Object[].class));
    private final MethodHandle parameterFilter;
    private final MethodHandle returnFilter;
    private final MethodHandle varArgFilter;

    public DefaultInternalObjectFilter(MethodHandle parameterFilter, MethodHandle returnFilter) {
        this.parameterFilter = DefaultInternalObjectFilter.checkHandle(parameterFilter, "parameterFilter");
        this.returnFilter = DefaultInternalObjectFilter.checkHandle(returnFilter, "returnFilter");
        this.varArgFilter = parameterFilter == null ? null : FILTER_VARARGS.bindTo(parameterFilter);
    }

    @Override
    public MethodHandle transform(MethodHandle target) {
        MethodHandle paramsFiltered;
        assert (target != null);
        MethodHandle[] filters = null;
        MethodType type = target.type();
        boolean isVarArg = target.isVarargsCollector();
        int paramCount = type.parameterCount();
        if (this.parameterFilter != null) {
            int firstFilter = -1;
            for (int i2 = 1; i2 < paramCount; ++i2) {
                boolean filterVarArg;
                Class<?> paramType = type.parameterType(i2);
                boolean bl = filterVarArg = isVarArg && i2 == paramCount - 1 && paramType == Object[].class;
                if (!filterVarArg && paramType != Object.class) continue;
                if (filters == null) {
                    firstFilter = i2;
                    filters = new MethodHandle[paramCount - firstFilter];
                }
                filters[i2 - firstFilter] = filterVarArg ? this.varArgFilter : this.parameterFilter;
            }
            paramsFiltered = filters != null ? MethodHandles.filterArguments(target, firstFilter, filters) : target;
        } else {
            paramsFiltered = target;
        }
        MethodHandle returnFiltered = this.returnFilter != null && type.returnType() == Object.class ? MethodHandles.filterReturnValue(paramsFiltered, this.returnFilter) : paramsFiltered;
        return isVarArg && !returnFiltered.isVarargsCollector() ? returnFiltered.asVarargsCollector(type.parameterType(paramCount - 1)) : returnFiltered;
    }

    private static MethodHandle checkHandle(MethodHandle handle2, String handleKind) {
        if (handle2 != null) {
            MethodType objectObjectType = MethodType.methodType(Object.class, Object.class);
            if (!handle2.type().equals((Object)objectObjectType)) {
                throw new IllegalArgumentException("Method type for " + handleKind + " must be " + objectObjectType);
            }
        }
        return handle2;
    }

    private static Object[] filterVarArgs(MethodHandle parameterFilter, Object[] args2) throws Throwable {
        Object[] newArgs = null;
        for (int i2 = 0; i2 < args2.length; ++i2) {
            Object arg = args2[i2];
            Object newArg = parameterFilter.invokeExact(arg);
            if (arg == newArg) continue;
            if (newArgs == null) {
                newArgs = (Object[])args2.clone();
            }
            newArgs[i2] = newArg;
        }
        return newArgs == null ? args2 : newArgs;
    }
}

