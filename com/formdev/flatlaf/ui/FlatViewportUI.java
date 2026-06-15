/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.ui;

import com.formdev.flatlaf.ui.FlatUIUtils;
import com.formdev.flatlaf.ui.JavaCompatibility2;
import java.awt.Component;
import java.awt.Graphics;
import javax.swing.JComponent;
import javax.swing.JViewport;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicViewportUI;

public class FlatViewportUI
extends BasicViewportUI {
    public static ComponentUI createUI(JComponent c2) {
        return FlatUIUtils.createSharedUI(FlatViewportUI.class, FlatViewportUI::new);
    }

    @Override
    public void paint(Graphics g, JComponent c2) {
        ComponentUI ui;
        super.paint(g, c2);
        Component view = ((JViewport)c2).getView();
        if (view instanceof JComponent && (ui = JavaCompatibility2.getUI((JComponent)view)) instanceof ViewportPainter) {
            ((ViewportPainter)((Object)ui)).paintViewport(g, (JComponent)view, (JViewport)c2);
        }
    }

    public static interface ViewportPainter {
        public void paintViewport(Graphics var1, JComponent var2, JViewport var3);
    }
}

