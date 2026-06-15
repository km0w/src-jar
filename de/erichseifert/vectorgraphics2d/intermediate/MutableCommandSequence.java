/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.intermediate;

import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.commands.Command;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class MutableCommandSequence
implements CommandSequence {
    private final List<Command<?>> a = new LinkedList();

    public void add(Command<?> command2) {
        this.a.add(command2);
    }

    @Override
    public Iterator<Command<?>> iterator() {
        return this.a.iterator();
    }
}

