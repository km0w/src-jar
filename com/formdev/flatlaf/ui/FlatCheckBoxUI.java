/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.ui;

import com.formdev.flatlaf.ui.FlatRadioButtonUI;
import com.formdev.flatlaf.ui.FlatUIUtils;
import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;

public class FlatCheckBoxUI
extends FlatRadioButtonUI {
    public static ComponentUI createUI(JComponent c2) {
        return FlatUIUtils.canUseSharedUI(c2) && !FlatUIUtils.needsLightAWTPeer(c2) ? FlatUIUtils.createSharedUI(FlatCheckBoxUI.class, () -> new FlatCheckBoxUI(true)) : new FlatCheckBoxUI(false);
    }

    protected FlatCheckBoxUI(boolean shared) {
        super(shared);
    }

    @Override
    public String getPropertyPrefix() {
        return "CheckBox.";
    }

    @Override
    String getStyleType() {
        return "CheckBox";
    }
}

