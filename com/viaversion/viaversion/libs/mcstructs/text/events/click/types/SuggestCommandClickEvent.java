/*
 * Decompiled with CFR 0.152.
 */
package com.viaversion.viaversion.libs.mcstructs.text.events.click.types;

import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEvent;
import com.viaversion.viaversion.libs.mcstructs.text.events.click.ClickEventAction;
import lombok.Generated;

public class SuggestCommandClickEvent
extends ClickEvent {
    private String command;

    public SuggestCommandClickEvent(String command2) {
        super(ClickEventAction.SUGGEST_COMMAND);
        this.command = command2;
    }

    public String getCommand() {
        return this.command;
    }

    public void setCommand(String command2) {
        this.command = command2;
    }

    @Override
    public String toString() {
        return ToString.of(this).add("action", this.action).add("command", this.command).toString();
    }

    @Override
    @Generated
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SuggestCommandClickEvent)) {
            return false;
        }
        SuggestCommandClickEvent other = (SuggestCommandClickEvent)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$command = this.getCommand();
        String other$command = other.getCommand();
        return !(this$command == null ? other$command != null : !this$command.equals(other$command));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof SuggestCommandClickEvent;
    }

    @Override
    @Generated
    public int hashCode() {
        int PRIME = 59;
        int result2 = 1;
        String $command = this.getCommand();
        result2 = result2 * 59 + ($command == null ? 43 : $command.hashCode());
        return result2;
    }
}

