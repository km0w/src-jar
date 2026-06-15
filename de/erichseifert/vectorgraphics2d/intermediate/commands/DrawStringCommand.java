/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.intermediate.commands;

import de.erichseifert.vectorgraphics2d.intermediate.commands.Command;

public class DrawStringCommand
extends Command<String> {
    private final double a;
    private final double b;

    public DrawStringCommand(String string, double d2, double d3) {
        super(string);
        this.a = d2;
        this.b = d3;
    }

    public double getX() {
        return this.a;
    }

    public double getY() {
        return this.b;
    }

    @Override
    public String toString() {
        return String.format(null, "%s[value=%s, x=%f, y=%f]", this.getClass().getName(), this.getValue(), this.getX(), this.getY());
    }
}

