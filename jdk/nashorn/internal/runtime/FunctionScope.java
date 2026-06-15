/*
 * Decompiled with CFR 0.152.
 */
package jdk.nashorn.internal.runtime;

import jdk.nashorn.internal.runtime.PropertyMap;
import jdk.nashorn.internal.runtime.Scope;
import jdk.nashorn.internal.runtime.ScriptObject;

public class FunctionScope
extends Scope {
    public final ScriptObject arguments;

    public FunctionScope(PropertyMap map2, ScriptObject callerScope, ScriptObject arguments) {
        super(callerScope, map2);
        this.arguments = arguments;
    }

    public FunctionScope(PropertyMap map2, ScriptObject callerScope) {
        super(callerScope, map2);
        this.arguments = null;
    }

    public FunctionScope(PropertyMap map2, long[] primitiveSpill, Object[] objectSpill) {
        super(map2, primitiveSpill, objectSpill);
        this.arguments = null;
    }
}

