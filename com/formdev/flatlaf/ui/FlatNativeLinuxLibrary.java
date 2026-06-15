/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.ui;

import com.formdev.flatlaf.ui.FlatNativeLibrary;
import com.formdev.flatlaf.util.SystemInfo;
import java.awt.GraphicsConfiguration;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.Window;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import javax.swing.JDialog;
import javax.swing.JFrame;

class FlatNativeLinuxLibrary {
    private static int API_VERSION_LINUX = 3001;
    static final int MOVE = 8;
    private static Boolean isXWindowSystem;

    FlatNativeLinuxLibrary() {
    }

    static boolean isLoaded() {
        return SystemInfo.isLinux && FlatNativeLibrary.isLoaded(API_VERSION_LINUX);
    }

    private static boolean isXWindowSystem() {
        if (isXWindowSystem == null) {
            isXWindowSystem = Toolkit.getDefaultToolkit().getClass().getName().endsWith(".XToolkit");
        }
        return isXWindowSystem;
    }

    static boolean isWMUtilsSupported(Window window) {
        return FlatNativeLinuxLibrary.hasCustomDecoration(window) && FlatNativeLinuxLibrary.isXWindowSystem() && FlatNativeLinuxLibrary.isLoaded();
    }

    static boolean moveOrResizeWindow(Window window, MouseEvent e2, int direction) {
        Point pt = FlatNativeLinuxLibrary.scale(window, e2.getLocationOnScreen());
        return FlatNativeLinuxLibrary.xMoveOrResizeWindow(window, pt.x, pt.y, direction);
    }

    static boolean showWindowMenu(Window window, MouseEvent e2) {
        Point pt = FlatNativeLinuxLibrary.scale(window, e2.getLocationOnScreen());
        return FlatNativeLinuxLibrary.xShowWindowMenu(window, pt.x, pt.y);
    }

    private static Point scale(Window window, Point pt) {
        GraphicsConfiguration gc = window.getGraphicsConfiguration();
        if (gc == null) {
            return pt;
        }
        AffineTransform transform2 = gc.getDefaultTransform();
        int x = (int)Math.round((double)pt.x * transform2.getScaleX());
        int y = (int)Math.round((double)pt.y * transform2.getScaleY());
        return new Point(x, y);
    }

    private static native boolean xMoveOrResizeWindow(Window var0, int var1, int var2, int var3);

    private static native boolean xShowWindowMenu(Window var0, int var1, int var2);

    private static boolean hasCustomDecoration(Window window) {
        return window instanceof JFrame && JFrame.isDefaultLookAndFeelDecorated() && ((JFrame)window).isUndecorated() || window instanceof JDialog && JDialog.isDefaultLookAndFeelDecorated() && ((JDialog)window).isUndecorated();
    }
}

