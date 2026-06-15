/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.script.api;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.ScriptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.avocado.features.command.Command;
import net.ccbluex.avocado.utils.client.ClientUtils;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003J\u001b\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0016\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R*\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003`\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/avocado/script/api/ScriptCommand;", "Lnet/ccbluex/avocado/features/command/Command;", "commandObject", "Ljdk/nashorn/api/scripting/JSObject;", "<init>", "(Ljdk/nashorn/api/scripting/JSObject;)V", "events", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "on", "", "eventName", "handler", "execute", "args", "", "([Ljava/lang/String;)V", "Avocado"})
public final class ScriptCommand
extends Command {
    @NotNull
    private final JSObject commandObject;
    @NotNull
    private final HashMap<String, JSObject> events;

    public ScriptCommand(@NotNull JSObject commandObject) {
        Intrinsics.checkNotNullParameter(commandObject, "commandObject");
        Object object = commandObject.getMember("name");
        Intrinsics.checkNotNull(object, "null cannot be cast to non-null type kotlin.String");
        String string = (String)object;
        Object object2 = ScriptUtils.convert(commandObject.getMember("aliases"), String[].class);
        Intrinsics.checkNotNull(object2, "null cannot be cast to non-null type kotlin.Array<out kotlin.String>");
        String[] stringArray = (String[])object2;
        super(string, Arrays.copyOf(stringArray, stringArray.length));
        this.commandObject = commandObject;
        this.events = new HashMap();
    }

    public final void on(@NotNull String eventName, @NotNull JSObject handler2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(handler2, "handler");
        ((Map)this.events).put(eventName, handler2);
    }

    @Override
    public void execute(@NotNull String[] args2) {
        Intrinsics.checkNotNullParameter(args2, "args");
        try {
            JSObject jSObject = this.events.get("execute");
            if (jSObject != null) {
                Object[] objectArray = new Object[]{args2};
                jSObject.call(this.commandObject, objectArray);
            }
        }
        catch (Throwable throwable) {
            ClientUtils.INSTANCE.getLOGGER().error("[ScriptAPI] Exception in command '" + this.getCommand() + "'!", throwable);
        }
    }
}

