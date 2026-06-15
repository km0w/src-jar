/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viaversion.api.platform;

import ViaVersion.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.scheduler.Task;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="task", type=Task.class)})
public final class ViaPlatformTask
extends J_L_Record
implements PlatformTask<Task> {
    private final Task task;

    public ViaPlatformTask(Task task) {
        this.task = task;
    }

    @Override
    public void cancel() {
        this.task.cancel();
    }

    @Override
    public final String toString() {
        return ViaPlatformTask.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return ViaPlatformTask.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return ViaPlatformTask.jvmdowngrader$equals$equals(this, o);
    }

    public Task task() {
        return this.task;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(ViaPlatformTask viaPlatformTask) {
        ViaPlatformTask viaPlatformTask2 = viaPlatformTask;
        return "ViaPlatformTask[" + "task=" + viaPlatformTask.task + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(ViaPlatformTask viaPlatformTask) {
        Object[] objectArray = new Object[]{viaPlatformTask.task};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(ViaPlatformTask viaPlatformTask, Object object) {
        if (viaPlatformTask == object) {
            return true;
        }
        if (object != null && object instanceof ViaPlatformTask) {
            ViaPlatformTask viaPlatformTask2 = (ViaPlatformTask)object;
            if (Objects.equals(viaPlatformTask.task, viaPlatformTask2.task)) {
                return true;
            }
        }
        return false;
    }
}

