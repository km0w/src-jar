/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.intermediate.filters;

import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.commands.Command;
import de.erichseifert.vectorgraphics2d.intermediate.commands.Group;
import de.erichseifert.vectorgraphics2d.intermediate.filters.StreamingFilter;
import java.util.Collections;
import java.util.List;

public abstract class GroupingFilter
extends StreamingFilter {
    private Group a;

    public GroupingFilter(CommandSequence commandSequence) {
        super(commandSequence);
    }

    @Override
    public boolean hasNext() {
        return this.a != null || super.hasNext();
    }

    @Override
    public Command<?> next() {
        if (this.a == null) {
            return super.next();
        }
        Group group = this.a;
        this.a = null;
        return group;
    }

    @Override
    protected List<Command<?>> filter(Command<?> command2) {
        boolean bl = this.isGrouped(command2);
        if (bl) {
            if (this.a == null) {
                this.a = new Group();
            }
            this.a.add(command2);
            return null;
        }
        return Collections.singletonList(command2);
    }

    protected abstract boolean isGrouped(Command<?> var1);
}

