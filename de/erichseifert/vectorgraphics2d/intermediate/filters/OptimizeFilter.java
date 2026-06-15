/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.intermediate.filters;

import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.commands.AffineTransformCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.Command;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetHintCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.StateCommand;
import de.erichseifert.vectorgraphics2d.intermediate.filters.StreamingFilter;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class OptimizeFilter
extends StreamingFilter {
    private final Queue<Command<?>> a = new LinkedList();

    public OptimizeFilter(CommandSequence commandSequence) {
        super(commandSequence);
    }

    @Override
    public boolean hasNext() {
        return super.hasNext();
    }

    @Override
    public Command<?> next() {
        if (this.a.isEmpty()) {
            return super.next();
        }
        return this.a.poll();
    }

    @Override
    protected List<Command<?>> filter(Command<?> command2) {
        Command<?> command3 = command2;
        if (!(command3 instanceof StateCommand && !(command3 instanceof AffineTransformCommand) && !(command3 instanceof SetHintCommand))) {
            return Collections.singletonList(command2);
        }
        command3 = this.a.iterator();
        Class<?> clazz = command2.getClass();
        while (command3.hasNext()) {
            if (!clazz.equals(((Command)command3.next()).getClass())) continue;
            command3.remove();
        }
        this.a.add(command2);
        return null;
    }
}

