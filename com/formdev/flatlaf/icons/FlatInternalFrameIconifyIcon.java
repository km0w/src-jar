/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.icons;

import com.formdev.flatlaf.icons.FlatInternalFrameAbstractIcon;
import java.awt.Component;
import java.awt.Graphics2D;

public class FlatInternalFrameIconifyIcon
extends FlatInternalFrameAbstractIcon {
    @Override
    protected void paintIcon(Component c2, Graphics2D g) {
        this.paintBackground(c2, g);
        g.setColor(c2.getForeground());
        g.fillRect(this.width / 2 - 4, this.height / 2, 8, 1);
    }
}

