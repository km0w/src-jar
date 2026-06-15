/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.ui;

import com.formdev.flatlaf.ui.FlatNativeLibrary;
import com.formdev.flatlaf.util.SystemInfo;
import java.awt.Rectangle;
import java.awt.Window;

public class FlatNativeMacLibrary {
    private static int API_VERSION_MACOS = 2001;
    public static final int BUTTONS_SPACING_DEFAULT = 0;
    public static final int BUTTONS_SPACING_MEDIUM = 1;
    public static final int BUTTONS_SPACING_LARGE = 2;

    public static boolean isLoaded() {
        return SystemInfo.isMacOS && FlatNativeLibrary.isLoaded(API_VERSION_MACOS);
    }

    public static native boolean setWindowRoundedBorder(Window var0, float var1, float var2, int var3);

    public static native boolean setWindowButtonsSpacing(Window var0, int var1);

    public static native Rectangle getWindowButtonsBounds(Window var0);

    public static native boolean isWindowFullScreen(Window var0);

    public static native boolean toggleWindowFullScreen(Window var0);
}

