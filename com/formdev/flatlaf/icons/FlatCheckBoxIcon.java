/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.icons;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.icons.FlatAbstractIcon;
import com.formdev.flatlaf.ui.FlatButtonUI;
import com.formdev.flatlaf.ui.FlatStylingSupport;
import com.formdev.flatlaf.ui.FlatUIUtils;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.util.Map;
import javax.swing.AbstractButton;
import javax.swing.JComponent;
import javax.swing.UIManager;

public class FlatCheckBoxIcon
extends FlatAbstractIcon {
    protected final String style = UIManager.getString(this.getPropertyPrefix() + "icon.style");
    @FlatStylingSupport.Styleable
    protected float focusWidth = FlatCheckBoxIcon.getUIFloat("CheckBox.icon.focusWidth", UIManager.getInt("Component.focusWidth"), this.style);
    @FlatStylingSupport.Styleable
    protected Color focusColor = FlatUIUtils.getUIColor("CheckBox.icon.focusColor", UIManager.getColor("Component.focusColor"));
    @FlatStylingSupport.Styleable
    protected float borderWidth = FlatCheckBoxIcon.getUIFloat("CheckBox.icon.borderWidth", FlatUIUtils.getUIFloat("Component.borderWidth", 1.0f), this.style);
    @FlatStylingSupport.Styleable
    protected float selectedBorderWidth = FlatCheckBoxIcon.getUIFloat("CheckBox.icon.selectedBorderWidth", Float.MIN_VALUE, this.style);
    @FlatStylingSupport.Styleable
    protected float disabledSelectedBorderWidth = FlatCheckBoxIcon.getUIFloat("CheckBox.icon.disabledSelectedBorderWidth", Float.MIN_VALUE, this.style);
    @FlatStylingSupport.Styleable
    protected int arc = FlatUIUtils.getUIInt("CheckBox.arc", 2);
    @FlatStylingSupport.Styleable
    protected Color borderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.borderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color background = FlatCheckBoxIcon.getUIColor("CheckBox.icon.background", this.style);
    @FlatStylingSupport.Styleable
    protected Color selectedBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.selectedBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color selectedBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.selectedBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color checkmarkColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.checkmarkColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color disabledBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.disabledBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color disabledBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.disabledBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color disabledSelectedBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.disabledSelectedBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color disabledSelectedBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.disabledSelectedBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color disabledCheckmarkColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.disabledCheckmarkColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color focusedBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.focusedBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color focusedBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.focusedBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color focusedSelectedBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.focusedSelectedBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color focusedSelectedBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.focusedSelectedBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color focusedCheckmarkColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.focusedCheckmarkColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color hoverBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.hoverBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color hoverBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.hoverBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color hoverSelectedBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.hoverSelectedBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color hoverSelectedBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.hoverSelectedBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color hoverCheckmarkColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.hoverCheckmarkColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color pressedBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.pressedBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color pressedBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.pressedBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color pressedSelectedBorderColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.pressedSelectedBorderColor", this.style);
    @FlatStylingSupport.Styleable
    protected Color pressedSelectedBackground = FlatCheckBoxIcon.getUIColor("CheckBox.icon.pressedSelectedBackground", this.style);
    @FlatStylingSupport.Styleable
    protected Color pressedCheckmarkColor = FlatCheckBoxIcon.getUIColor("CheckBox.icon.pressedCheckmarkColor", this.style);
    static final int ICON_SIZE = 15;

    protected String getPropertyPrefix() {
        return "CheckBox.";
    }

    protected static Color getUIColor(String key, String style) {
        Color color;
        if (style != null && (color = UIManager.getColor(FlatCheckBoxIcon.styleKey(key, style))) != null) {
            return color;
        }
        return UIManager.getColor(key);
    }

    protected static float getUIFloat(String key, float defaultValue, String style) {
        float value;
        if (style != null && (value = FlatUIUtils.getUIFloat(FlatCheckBoxIcon.styleKey(key, style), Float.MIN_VALUE)) != Float.MIN_VALUE) {
            return value;
        }
        return FlatUIUtils.getUIFloat(key, defaultValue);
    }

    private static String styleKey(String key, String style) {
        return key.replace(".icon.", ".icon[" + style + "].");
    }

    public FlatCheckBoxIcon() {
        super(15, 15, null);
    }

    public Object applyStyleProperty(String key, Object value) {
        return FlatStylingSupport.applyToAnnotatedObject(this, key, value);
    }

    public Map<String, Class<?>> getStyleableInfos() {
        return FlatStylingSupport.getAnnotatedStyleableInfos(this);
    }

    public Object getStyleableValue(String key) {
        return FlatStylingSupport.getAnnotatedStyleableValue(this, key);
    }

    @Override
    protected void paintIcon(Component c2, Graphics2D g) {
        float bw;
        boolean indeterminate = this.isIndeterminate(c2);
        boolean selected = indeterminate || this.isSelected(c2);
        boolean isFocused = FlatUIUtils.isPermanentFocusOwner(c2);
        float f = selected ? (this.disabledSelectedBorderWidth != Float.MIN_VALUE && !c2.isEnabled() ? this.disabledSelectedBorderWidth : (this.selectedBorderWidth != Float.MIN_VALUE ? this.selectedBorderWidth : this.borderWidth)) : (bw = this.borderWidth);
        if (isFocused && this.focusWidth > 0.0f && FlatButtonUI.isFocusPainted(c2)) {
            g.setColor(this.getFocusColor(c2));
            this.paintFocusBorder(c2, g);
        }
        g.setColor(this.getBorderColor(c2, selected));
        this.paintBorder(c2, g, bw);
        Color bg = FlatUIUtils.deriveColor(this.getBackground(c2, selected), selected ? this.selectedBackground : this.background);
        if (bg.getAlpha() < 255) {
            g.setColor(selected ? this.selectedBackground : this.background);
            this.paintBackground(c2, g, bw);
        }
        g.setColor(bg);
        this.paintBackground(c2, g, bw);
        if (selected) {
            g.setColor(this.getCheckmarkColor(c2));
            if (indeterminate) {
                this.paintIndeterminate(c2, g);
            } else {
                this.paintCheckmark(c2, g);
            }
        }
    }

    protected void paintFocusBorder(Component c2, Graphics2D g) {
        float wh = 14.0f + this.focusWidth * 2.0f;
        float arcwh = (float)this.arc + this.focusWidth * 2.0f;
        g.fill(new RoundRectangle2D.Float(-this.focusWidth + 1.0f, -this.focusWidth, wh, wh, arcwh, arcwh));
    }

    protected void paintBorder(Component c2, Graphics2D g, float borderWidth) {
        if (borderWidth == 0.0f) {
            return;
        }
        int arcwh = this.arc;
        g.fillRoundRect(1, 0, 14, 14, arcwh, arcwh);
    }

    protected void paintBackground(Component c2, Graphics2D g, float borderWidth) {
        float xy = borderWidth;
        float wh = 14.0f - borderWidth * 2.0f;
        float arcwh = (float)this.arc - borderWidth;
        g.fill(new RoundRectangle2D.Float(1.0f + xy, xy, wh, wh, arcwh, arcwh));
    }

    protected void paintCheckmark(Component c2, Graphics2D g) {
        Path2D.Float path = new Path2D.Float(1, 3);
        path.moveTo(4.5f, 7.5f);
        path.lineTo(6.6f, 10.0f);
        path.lineTo(11.25f, 3.5f);
        g.setStroke(new BasicStroke(1.9f, 1, 1));
        g.draw(path);
    }

    protected void paintIndeterminate(Component c2, Graphics2D g) {
        g.fill(new RoundRectangle2D.Float(3.75f, 5.75f, 8.5f, 2.5f, 2.0f, 2.0f));
    }

    protected boolean isIndeterminate(Component c2) {
        return c2 instanceof JComponent && FlatClientProperties.clientPropertyEquals((JComponent)c2, "JButton.selectedState", "indeterminate");
    }

    protected boolean isSelected(Component c2) {
        return c2 instanceof AbstractButton && ((AbstractButton)c2).isSelected();
    }

    public float getFocusWidth() {
        return this.focusWidth;
    }

    protected Color getFocusColor(Component c2) {
        return this.focusColor;
    }

    protected Color getBorderColor(Component c2, boolean selected) {
        return FlatButtonUI.buttonStateColor(c2, selected ? this.selectedBorderColor : this.borderColor, selected && this.disabledSelectedBorderColor != null ? this.disabledSelectedBorderColor : this.disabledBorderColor, selected && this.focusedSelectedBorderColor != null ? this.focusedSelectedBorderColor : this.focusedBorderColor, selected && this.hoverSelectedBorderColor != null ? this.hoverSelectedBorderColor : this.hoverBorderColor, selected && this.pressedSelectedBorderColor != null ? this.pressedSelectedBorderColor : this.pressedBorderColor);
    }

    protected Color getBackground(Component c2, boolean selected) {
        return FlatButtonUI.buttonStateColor(c2, selected ? this.selectedBackground : this.background, selected && this.disabledSelectedBackground != null ? this.disabledSelectedBackground : this.disabledBackground, selected && this.focusedSelectedBackground != null ? this.focusedSelectedBackground : this.focusedBackground, selected && this.hoverSelectedBackground != null ? this.hoverSelectedBackground : this.hoverBackground, selected && this.pressedSelectedBackground != null ? this.pressedSelectedBackground : this.pressedBackground);
    }

    protected Color getCheckmarkColor(Component c2) {
        return FlatButtonUI.buttonStateColor(c2, this.checkmarkColor, this.disabledCheckmarkColor, this.focusedCheckmarkColor, this.hoverCheckmarkColor, this.pressedCheckmarkColor);
    }
}

