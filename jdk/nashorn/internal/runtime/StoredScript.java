/*
 * Decompiled with CFR 0.152.
 */
package jdk.nashorn.internal.runtime;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import jdk.nashorn.internal.runtime.CodeInstaller;
import jdk.nashorn.internal.runtime.FunctionInitializer;
import jdk.nashorn.internal.runtime.RecompilableScriptFunctionData;
import jdk.nashorn.internal.runtime.Source;

public final class StoredScript
implements Serializable {
    private final int compilationId;
    private final String mainClassName;
    private final Map<String, byte[]> classBytes;
    private final Object[] constants;
    private final Map<Integer, FunctionInitializer> initializers;
    private static final long serialVersionUID = 2958227232195298340L;

    public StoredScript(int compilationId, String mainClassName, Map<String, byte[]> classBytes, Map<Integer, FunctionInitializer> initializers, Object[] constants) {
        this.compilationId = compilationId;
        this.mainClassName = mainClassName;
        this.classBytes = classBytes;
        this.constants = constants;
        this.initializers = initializers;
    }

    public int getCompilationId() {
        return this.compilationId;
    }

    private Map<String, Class<?>> installClasses(Source source2, CodeInstaller installer) {
        HashMap installedClasses = new HashMap();
        byte[] mainClassBytes = this.classBytes.get(this.mainClassName);
        Class<?> mainClass = installer.install(this.mainClassName, mainClassBytes);
        installedClasses.put(this.mainClassName, mainClass);
        for (Map.Entry<String, byte[]> entry : this.classBytes.entrySet()) {
            String className = entry.getKey();
            if (className.equals(this.mainClassName)) continue;
            installedClasses.put(className, installer.install(className, entry.getValue()));
        }
        installer.initialize(installedClasses.values(), source2, this.constants);
        return installedClasses;
    }

    FunctionInitializer installFunction(RecompilableScriptFunctionData data, CodeInstaller installer) {
        Map<String, Class<?>> installedClasses = this.installClasses(data.getSource(), installer);
        assert (this.initializers != null);
        assert (this.initializers.size() == 1);
        FunctionInitializer initializer = this.initializers.values().iterator().next();
        for (int i2 = 0; i2 < this.constants.length; ++i2) {
            if (!(this.constants[i2] instanceof RecompilableScriptFunctionData)) continue;
            RecompilableScriptFunctionData newData = data.getScriptFunctionData(((RecompilableScriptFunctionData)this.constants[i2]).getFunctionNodeId());
            assert (newData != null);
            newData.initTransients(data.getSource(), installer);
            this.constants[i2] = newData;
        }
        initializer.setCode(installedClasses.get(initializer.getClassName()));
        return initializer;
    }

    Class<?> installScript(Source source2, CodeInstaller installer) {
        Map<String, Class<?>> installedClasses = this.installClasses(source2, installer);
        for (Object constant : this.constants) {
            if (!(constant instanceof RecompilableScriptFunctionData)) continue;
            RecompilableScriptFunctionData data = (RecompilableScriptFunctionData)constant;
            data.initTransients(source2, installer);
            FunctionInitializer initializer = this.initializers.get(data.getFunctionNodeId());
            if (initializer == null) continue;
            initializer.setCode(installedClasses.get(initializer.getClassName()));
            data.initializeCode(initializer);
        }
        return installedClasses.get(this.mainClassName);
    }

    public int hashCode() {
        int hash = this.mainClassName.hashCode();
        hash = 31 * hash + this.classBytes.hashCode();
        hash = 31 * hash + Arrays.hashCode(this.constants);
        return hash;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoredScript)) {
            return false;
        }
        StoredScript cs = (StoredScript)obj;
        return this.mainClassName.equals(cs.mainClassName) && this.classBytes.equals(cs.classBytes) && Arrays.equals(this.constants, cs.constants);
    }
}

