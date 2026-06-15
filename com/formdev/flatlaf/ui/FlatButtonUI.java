/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.ui;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.icons.FlatHelpButtonIcon;
import com.formdev.flatlaf.ui.FlatButtonBorder;
import com.formdev.flatlaf.ui.FlatHTML;
import com.formdev.flatlaf.ui.FlatLabelUI;
import com.formdev.flatlaf.ui.FlatStylingSupport;
import com.formdev.flatlaf.ui.FlatToolBarUI;
import com.formdev.flatlaf.ui.FlatUIUtils;
import com.formdev.flatlaf.ui.MigLayoutVisualPadding;
import com.formdev.flatlaf.util.HiDPIUtils;
import com.formdev.flatlaf.util.LoggingFacade;
import com.formdev.flatlaf.util.UIScale;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;
import java.beans.PropertyChangeEvent;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.swing.AbstractButton;
import javax.swing.ButtonModel;
import javax.swing.Icon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.LookAndFeel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.event.ChangeEvent;
import javax.swing.plaf.ButtonUI;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.ToolBarUI;
import javax.swing.plaf.UIResource;
import javax.swing.plaf.basic.BasicButtonListener;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicHTML;
import javax.swing.text.View;

public class FlatButtonUI
extends BasicButtonUI
implements FlatStylingSupport.StyleableUI {
    @FlatStylingSupport.Styleable
    protected int minimumWidth;
    protected int iconTextGap;
    protected Color background;
    protected Color foreground;
    protected Color startBackground;
    protected Color endBackground;
    @FlatStylingSupport.Styleable
    protected Color focusedBackground;
    @FlatStylingSupport.Styleable
    protected Color focusedForeground;
    @FlatStylingSupport.Styleable
    protected Color hoverBackground;
    @FlatStylingSupport.Styleable
    protected Color hoverForeground;
    @FlatStylingSupport.Styleable
    protected Color pressedBackground;
    @FlatStylingSupport.Styleable
    protected Color pressedForeground;
    @FlatStylingSupport.Styleable
    protected Color selectedBackground;
    @FlatStylingSupport.Styleable
    protected Color selectedForeground;
    @FlatStylingSupport.Styleable
    protected Color disabledBackground;
    @FlatStylingSupport.Styleable
    protected Color disabledText;
    @FlatStylingSupport.Styleable
    protected Color disabledSelectedBackground;
    @FlatStylingSupport.Styleable
    protected Color disabledSelectedForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultBackground;
    protected Color defaultEndBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultFocusedBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultFocusedForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultHoverBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultHoverForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultPressedBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultPressedForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected boolean defaultBoldText;
    @FlatStylingSupport.Styleable
    protected boolean paintShadow;
    @FlatStylingSupport.Styleable
    protected int shadowWidth;
    @FlatStylingSupport.Styleable
    protected Color shadowColor;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color defaultShadowColor;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarHoverBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarHoverForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarPressedBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarPressedForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarSelectedBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarSelectedForeground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarDisabledSelectedBackground;
    @FlatStylingSupport.Styleable(dot=true)
    protected Color toolbarDisabledSelectedForeground;
    @FlatStylingSupport.Styleable
    protected String buttonType;
    @FlatStylingSupport.Styleable
    protected boolean squareSize;
    @FlatStylingSupport.Styleable
    protected int minimumHeight;
    private Icon helpButtonIcon;
    private Insets defaultMargin;
    private final boolean shared;
    private boolean helpButtonIconShared = true;
    private boolean defaults_initialized = false;
    private Map<String, Object> oldStyleValues;
    private AtomicBoolean borderShared;
    static final int TYPE_OTHER = -1;
    static final int TYPE_SQUARE = 0;
    static final int TYPE_ROUND_RECT = 1;
    private static Rectangle viewR = new Rectangle();
    private static Rectangle textR = new Rectangle();
    private static Rectangle iconR = new Rectangle();

    public static ComponentUI createUI(JComponent c2) {
        return FlatUIUtils.canUseSharedUI(c2) && !FlatUIUtils.needsLightAWTPeer(c2) ? FlatUIUtils.createSharedUI(FlatButtonUI.class, () -> new FlatButtonUI(true)) : new FlatButtonUI(false);
    }

    protected FlatButtonUI(boolean shared) {
        this.shared = shared;
    }

    @Override
    public void installUI(JComponent c2) {
        if (FlatUIUtils.needsLightAWTPeer(c2)) {
            FlatUIUtils.runWithLightAWTPeerUIDefaults(() -> this.installUIImpl(c2));
        } else {
            this.installUIImpl(c2);
        }
    }

    private void installUIImpl(JComponent c2) {
        super.installUI(c2);
        this.installStyle((AbstractButton)c2);
    }

    @Override
    protected void installDefaults(AbstractButton b2) {
        Color bg;
        super.installDefaults(b2);
        if (!this.defaults_initialized) {
            String prefix = this.getPropertyPrefix();
            this.minimumWidth = UIManager.getInt(prefix + "minimumWidth");
            this.iconTextGap = FlatUIUtils.getUIInt(prefix + "iconTextGap", 4);
            this.background = UIManager.getColor(prefix + "background");
            this.foreground = UIManager.getColor(prefix + "foreground");
            this.startBackground = UIManager.getColor(prefix + "startBackground");
            this.endBackground = UIManager.getColor(prefix + "endBackground");
            this.focusedBackground = UIManager.getColor(prefix + "focusedBackground");
            this.focusedForeground = UIManager.getColor(prefix + "focusedForeground");
            this.hoverBackground = UIManager.getColor(prefix + "hoverBackground");
            this.hoverForeground = UIManager.getColor(prefix + "hoverForeground");
            this.pressedBackground = UIManager.getColor(prefix + "pressedBackground");
            this.pressedForeground = UIManager.getColor(prefix + "pressedForeground");
            this.selectedBackground = UIManager.getColor(prefix + "selectedBackground");
            this.selectedForeground = UIManager.getColor(prefix + "selectedForeground");
            this.disabledBackground = UIManager.getColor(prefix + "disabledBackground");
            this.disabledText = UIManager.getColor(prefix + "disabledText");
            this.disabledSelectedBackground = UIManager.getColor(prefix + "disabledSelectedBackground");
            this.disabledSelectedForeground = UIManager.getColor(prefix + "disabledSelectedForeground");
            this.defaultBackground = FlatUIUtils.getUIColor("Button.default.startBackground", "Button.default.background");
            this.defaultEndBackground = UIManager.getColor("Button.default.endBackground");
            this.defaultForeground = UIManager.getColor("Button.default.foreground");
            this.defaultFocusedBackground = UIManager.getColor("Button.default.focusedBackground");
            this.defaultFocusedForeground = UIManager.getColor("Button.default.focusedForeground");
            this.defaultHoverBackground = UIManager.getColor("Button.default.hoverBackground");
            this.defaultHoverForeground = UIManager.getColor("Button.default.hoverForeground");
            this.defaultPressedBackground = UIManager.getColor("Button.default.pressedBackground");
            this.defaultPressedForeground = UIManager.getColor("Button.default.pressedForeground");
            this.defaultBoldText = UIManager.getBoolean("Button.default.boldText");
            this.paintShadow = UIManager.getBoolean("Button.paintShadow");
            this.shadowWidth = FlatUIUtils.getUIInt("Button.shadowWidth", 2);
            this.shadowColor = UIManager.getColor("Button.shadowColor");
            this.defaultShadowColor = UIManager.getColor("Button.default.shadowColor");
            this.toolbarHoverBackground = UIManager.getColor(prefix + "toolbar.hoverBackground");
            this.toolbarHoverForeground = UIManager.getColor(prefix + "toolbar.hoverForeground");
            this.toolbarPressedBackground = UIManager.getColor(prefix + "toolbar.pressedBackground");
            this.toolbarPressedForeground = UIManager.getColor(prefix + "toolbar.pressedForeground");
            this.toolbarSelectedBackground = UIManager.getColor(prefix + "toolbar.selectedBackground");
            this.toolbarSelectedForeground = UIManager.getColor(prefix + "toolbar.selectedForeground");
            this.toolbarDisabledSelectedBackground = UIManager.getColor(prefix + "toolbar.disabledSelectedBackground");
            this.toolbarDisabledSelectedForeground = UIManager.getColor(prefix + "toolbar.disabledSelectedForeground");
            this.helpButtonIcon = UIManager.getIcon("HelpButton.icon");
            this.defaultMargin = UIManager.getInsets(prefix + "margin");
            this.helpButtonIconShared = true;
            this.defaults_initialized = true;
        }
        if (this.startBackground != null && ((bg = b2.getBackground()) == null || bg instanceof UIResource)) {
            b2.setBackground(this.startBackground);
        }
        LookAndFeel.installProperty(b2, "opaque", false);
        LookAndFeel.installProperty(b2, "iconTextGap", UIScale.scale(this.iconTextGap));
        MigLayoutVisualPadding.install(b2);
    }

    @Override
    protected void uninstallDefaults(AbstractButton b2) {
        super.uninstallDefaults(b2);
        this.oldStyleValues = null;
        this.borderShared = null;
        MigLayoutVisualPadding.uninstall(b2);
        this.defaults_initialized = false;
    }

    @Override
    protected BasicButtonListener createButtonListener(AbstractButton b2) {
        return new FlatButtonListener(b2);
    }

    protected void propertyChange(AbstractButton b2, PropertyChangeEvent e2) {
        switch (e2.getPropertyName()) {
            case "html": {
                FlatHTML.updateRendererCSSFontBaseSize(b2);
                break;
            }
            case "JButton.squareSize": 
            case "JComponent.minimumWidth": 
            case "JComponent.minimumHeight": {
                b2.revalidate();
                break;
            }
            case "JButton.buttonType": {
                b2.revalidate();
                HiDPIUtils.repaint(b2);
                break;
            }
            case "JComponent.outline": {
                HiDPIUtils.repaint(b2);
                break;
            }
            case "FlatLaf.style": 
            case "FlatLaf.styleClass": {
                if (this.shared && FlatStylingSupport.hasStyleProperty(b2)) {
                    b2.updateUI();
                } else {
                    this.installStyle(b2);
                }
                b2.revalidate();
                HiDPIUtils.repaint(b2);
            }
        }
    }

    protected void installStyle(AbstractButton b2) {
        try {
            this.applyStyle(b2, FlatStylingSupport.getResolvedStyle(b2, this.getStyleType()));
        }
        catch (RuntimeException ex) {
            LoggingFacade.INSTANCE.logSevere(null, ex);
        }
    }

    String getStyleType() {
        return "Button";
    }

    protected void applyStyle(AbstractButton b2, Object style) {
        this.oldStyleValues = FlatStylingSupport.parseAndApply(this.oldStyleValues, style, (key, value) -> this.applyStyleProperty(b2, (String)key, value));
    }

    protected Object applyStyleProperty(AbstractButton b2, String key, Object value) {
        if (key.startsWith("help.")) {
            if (!(this.helpButtonIcon instanceof FlatHelpButtonIcon)) {
                return new FlatStylingSupport.UnknownStyleException(key);
            }
            if (this.helpButtonIconShared) {
                this.helpButtonIcon = FlatStylingSupport.cloneIcon(this.helpButtonIcon);
                this.helpButtonIconShared = false;
            }
            key = key.substring("help.".length());
            return ((FlatHelpButtonIcon)this.helpButtonIcon).applyStyleProperty(key, value);
        }
        if ("iconTextGap".equals(key) && value instanceof Integer) {
            value = UIScale.scale((Integer)value);
        }
        if (this.borderShared == null) {
            this.borderShared = new AtomicBoolean(true);
        }
        return FlatStylingSupport.applyToAnnotatedObjectOrBorder(this, key, value, b2, this.borderShared);
    }

    @Override
    public Map<String, Class<?>> getStyleableInfos(JComponent c2) {
        Map<String, Class<?>> infos = FlatStylingSupport.getAnnotatedStyleableInfos(this, c2.getBorder());
        if (this.helpButtonIcon instanceof FlatHelpButtonIcon) {
            FlatStylingSupport.putAllPrefixKey(infos, "help.", ((FlatHelpButtonIcon)this.helpButtonIcon).getStyleableInfos());
        }
        return infos;
    }

    @Override
    public Object getStyleableValue(JComponent c2, String key) {
        if (key.startsWith("help.")) {
            return this.helpButtonIcon instanceof FlatHelpButtonIcon ? ((FlatHelpButtonIcon)this.helpButtonIcon).getStyleableValue(key.substring("help.".length())) : null;
        }
        return FlatStylingSupport.getAnnotatedStyleableValue(this, c2.getBorder(), key);
    }

    static boolean isContentAreaFilled(Component c2) {
        return !(c2 instanceof AbstractButton) || ((AbstractButton)c2).isContentAreaFilled();
    }

    public static boolean isFocusPainted(Component c2) {
        return !(c2 instanceof AbstractButton) || ((AbstractButton)c2).isFocusPainted();
    }

    static boolean isDefaultButton(Component c2) {
        return c2 instanceof JButton && ((JButton)c2).isDefaultButton();
    }

    static boolean isIconOnlyOrSingleCharacterButton(Component c2) {
        if (!(c2 instanceof JButton) && !(c2 instanceof JToggleButton)) {
            return false;
        }
        Icon icon = ((AbstractButton)c2).getIcon();
        String text = ((AbstractButton)c2).getText();
        return icon != null && (text == null || text.isEmpty()) || icon == null && text != null && ("...".equals(text) || text.length() == 1 || text.length() == 2 && Character.isSurrogatePair(text.charAt(0), text.charAt(1)));
    }

    static int getButtonType(Component c2) {
        if (!(c2 instanceof AbstractButton)) {
            return -1;
        }
        String value = FlatButtonUI.getButtonTypeStr((AbstractButton)c2);
        if (value == null) {
            return -1;
        }
        switch (value) {
            case "square": {
                return 0;
            }
            case "roundRect": {
                return 1;
            }
        }
        return -1;
    }

    static boolean isHelpButton(Component c2) {
        return c2 instanceof JButton && "help".equals(FlatButtonUI.getButtonTypeStr((JButton)c2));
    }

    static boolean isToolBarButton(Component c2) {
        return c2.getParent() instanceof JToolBar || c2 instanceof AbstractButton && "toolBarButton".equals(FlatButtonUI.getButtonTypeStr((AbstractButton)c2));
    }

    static boolean isBorderlessButton(Component c2) {
        return c2 instanceof AbstractButton && "borderless".equals(FlatButtonUI.getButtonTypeStr((AbstractButton)c2));
    }

    static String getButtonTypeStr(AbstractButton c2) {
        Object value = c2.getClientProperty("JButton.buttonType");
        if (value instanceof String) {
            return (String)value;
        }
        ButtonUI ui = c2.getUI();
        return ui instanceof FlatButtonUI ? ((FlatButtonUI)ui).buttonType : null;
    }

    @Override
    public void update(Graphics g, JComponent c2) {
        if (c2.isOpaque()) {
            FlatUIUtils.paintParentBackground(g, c2);
        }
        if (FlatButtonUI.isHelpButton(c2)) {
            this.helpButtonIcon.paintIcon(c2, g, 0, 0);
            return;
        }
        if (FlatButtonUI.isContentAreaFilled(c2)) {
            this.paintBackground(g, c2);
        }
        this.paint(g, c2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void paintBackground(Graphics g, JComponent c2) {
        Color background = this.getBackground(c2);
        if (background == null) {
            return;
        }
        Graphics2D g2 = (Graphics2D)g.create();
        try {
            Color endBg;
            Color shadowColor;
            JTextField textField2;
            FlatUIUtils.setRenderingHints(g2);
            boolean def = FlatButtonUI.isDefaultButton(c2);
            boolean isToolBarButton = FlatButtonUI.isToolBarButton(c2);
            float focusWidth = isToolBarButton ? 0.0f : FlatUIUtils.getBorderFocusWidth(c2);
            float arc = FlatUIUtils.getBorderArc(c2);
            float textFieldArc = 0.0f;
            if (isToolBarButton && FlatClientProperties.clientProperty(c2, "FlatLaf.styleClass", "", String.class).contains("inTextField") && (textField2 = (JTextField)SwingUtilities.getAncestorOfClass(JTextField.class, c2)) != null) {
                textFieldArc = FlatUIUtils.getBorderArc(textField2);
            }
            int x = 0;
            int y = 0;
            int width = c2.getWidth();
            int height = c2.getHeight();
            if (isToolBarButton && c2.getBorder() instanceof FlatButtonBorder) {
                Insets spacing = UIScale.scale(((FlatButtonBorder)c2.getBorder()).toolbarSpacingInsets);
                x += spacing.left;
                y += spacing.top;
                width -= spacing.left + spacing.right;
                height -= spacing.top + spacing.bottom;
                textFieldArc -= (float)(spacing.top + spacing.bottom);
            }
            if (arc < textFieldArc) {
                arc = textFieldArc;
            }
            Color color = shadowColor = def ? this.defaultShadowColor : this.shadowColor;
            if (!(!this.paintShadow || shadowColor == null || this.shadowWidth <= 0 || !(focusWidth > 0.0f) || !c2.isEnabled() || isToolBarButton || FlatButtonUI.isBorderlessButton(c2) || FlatButtonUI.isFocusPainted(c2) && FlatUIUtils.isPermanentFocusOwner(c2))) {
                g2.setColor(shadowColor);
                g2.fill(new RoundRectangle2D.Float(focusWidth, focusWidth + UIScale.scale((float)this.shadowWidth), (float)width - focusWidth * 2.0f, (float)height - focusWidth * 2.0f, arc, arc));
            }
            Color startBg = def ? this.defaultBackground : this.startBackground;
            Color color2 = endBg = def ? this.defaultEndBackground : this.endBackground;
            if (background == startBg && endBg != null && !startBg.equals(endBg)) {
                g2.setPaint(new GradientPaint(0.0f, 0.0f, startBg, 0.0f, height, endBg));
            } else {
                g2.setColor(FlatUIUtils.deriveColor(background, this.getBackgroundBase(c2, def)));
            }
            FlatUIUtils.paintComponentBackground(g2, x, y, width, height, focusWidth, arc);
        }
        finally {
            g2.dispose();
        }
    }

    @Override
    public void paint(Graphics g, JComponent c2) {
        g = FlatLabelUI.createGraphicsHTMLTextYCorrection(g, c2);
        AbstractButton b2 = (AbstractButton)c2;
        String clippedText = FlatButtonUI.layout(b2, b2.getFontMetrics(b2.getFont()), b2.getWidth(), b2.getHeight());
        this.clearTextShiftOffset();
        ButtonModel model = b2.getModel();
        if (model.isArmed() && model.isPressed()) {
            this.paintButtonPressed(g, b2);
        }
        if (b2.getIcon() != null) {
            this.paintIcon(g, b2, iconR);
        }
        if (clippedText != null && !clippedText.isEmpty()) {
            View view = (View)b2.getClientProperty("html");
            if (view != null) {
                if (b2.isEnabled()) {
                    FlatHTML.updateRendererCSSForeground(view, this.getForeground(b2));
                }
                view.paint(g, textR);
            } else {
                this.paintText(g, b2, textR, clippedText);
            }
        }
        if (b2.isFocusPainted() && b2.hasFocus()) {
            this.paintFocus(g, b2, viewR, textR, iconR);
        }
    }

    @Override
    protected void paintIcon(Graphics g, JComponent c2, Rectangle iconRect) {
        int xOffset = this.defaultBoldPlainWidthDiff(c2) / 2;
        if (xOffset > 0) {
            boolean ltr = c2.getComponentOrientation().isLeftToRight();
            switch (((AbstractButton)c2).getHorizontalTextPosition()) {
                case 4: {
                    iconRect.x -= xOffset;
                    break;
                }
                case 2: {
                    iconRect.x += xOffset;
                    break;
                }
                case 11: {
                    iconRect.x = iconRect.x - (ltr ? xOffset : -xOffset);
                    break;
                }
                case 10: {
                    iconRect.x = iconRect.x + (ltr ? xOffset : -xOffset);
                }
            }
        }
        super.paintIcon(g, c2, iconRect);
    }

    @Override
    protected void paintText(Graphics g, AbstractButton b2, Rectangle textRect, String text) {
        if (FlatButtonUI.isHelpButton(b2)) {
            return;
        }
        if (this.defaultBoldText && FlatButtonUI.isDefaultButton(b2) && b2.getFont() instanceof UIResource) {
            Font boldFont = g.getFont().deriveFont(1);
            g.setFont(boldFont);
            int boldWidth = b2.getFontMetrics(boldFont).stringWidth(text);
            if (boldWidth > textRect.width) {
                textRect.x -= (boldWidth - textRect.width) / 2;
                textRect.width = boldWidth;
            }
        }
        FlatButtonUI.paintText(g, b2, textRect, text, this.getForeground(b2));
    }

    public static void paintText(Graphics g, AbstractButton b2, Rectangle textRect, String text, Color foreground) {
        FontMetrics fm = b2.getFontMetrics(b2.getFont());
        int mnemonicIndex = FlatLaf.isShowMnemonics() ? b2.getDisplayedMnemonicIndex() : -1;
        g.setColor(foreground);
        FlatUIUtils.drawStringUnderlineCharAt(b2, g, text, mnemonicIndex, textRect.x, textRect.y + fm.getAscent());
    }

    protected Color getBackground(JComponent c2) {
        boolean toolBarButton;
        boolean bl = toolBarButton = FlatButtonUI.isToolBarButton(c2) || FlatButtonUI.isBorderlessButton(c2);
        if (((AbstractButton)c2).isSelected()) {
            return FlatButtonUI.buttonStateColor(c2, toolBarButton ? this.toolbarSelectedBackground : this.selectedBackground, toolBarButton ? (this.toolbarDisabledSelectedBackground != null ? this.toolbarDisabledSelectedBackground : this.toolbarSelectedBackground) : this.disabledSelectedBackground, null, null, toolBarButton ? this.toolbarPressedBackground : this.pressedBackground);
        }
        if (toolBarButton) {
            Color bg = c2.getBackground();
            return FlatButtonUI.buttonStateColor(c2, this.isCustomBackground(bg) ? bg : null, null, null, this.toolbarHoverBackground, this.toolbarPressedBackground);
        }
        boolean def = FlatButtonUI.isDefaultButton(c2);
        return FlatButtonUI.buttonStateColor(c2, this.getBackgroundBase(c2, def), this.disabledBackground, this.isCustomBackground(c2.getBackground()) ? null : (def ? this.defaultFocusedBackground : this.focusedBackground), def ? this.defaultHoverBackground : this.hoverBackground, def ? this.defaultPressedBackground : this.pressedBackground);
    }

    protected Color getBackgroundBase(JComponent c2, boolean def) {
        if (FlatUIUtils.isAWTPeer(c2)) {
            return this.background;
        }
        Color bg = c2.getBackground();
        if (this.isCustomBackground(bg)) {
            return bg;
        }
        return def ? this.defaultBackground : bg;
    }

    protected boolean isCustomBackground(Color bg) {
        return bg != this.background && (this.startBackground == null || bg != this.startBackground);
    }

    public static Color buttonStateColor(Component c2, Color enabledColor, Color disabledColor, Color focusedColor, Color hoverColor, Color pressedColor) {
        if (c2 == null) {
            return enabledColor;
        }
        if (!c2.isEnabled()) {
            return disabledColor;
        }
        if (c2 instanceof AbstractButton) {
            ButtonModel model = ((AbstractButton)c2).getModel();
            if (pressedColor != null && model.isPressed()) {
                return pressedColor;
            }
            if (hoverColor != null && model.isRollover()) {
                return hoverColor;
            }
        }
        if (focusedColor != null && FlatButtonUI.isFocusPainted(c2) && FlatUIUtils.isPermanentFocusOwner(c2)) {
            return focusedColor;
        }
        return enabledColor;
    }

    protected Color getForeground(JComponent c2) {
        boolean toolBarButton;
        Color fg = c2.getForeground();
        boolean bl = toolBarButton = FlatButtonUI.isToolBarButton(c2) || FlatButtonUI.isBorderlessButton(c2);
        if (((AbstractButton)c2).isSelected()) {
            return FlatButtonUI.buttonStateColor(c2, toolBarButton ? (this.toolbarSelectedForeground != null ? this.toolbarSelectedForeground : fg) : (this.isCustomForeground(fg) ? fg : this.selectedForeground), toolBarButton ? (this.toolbarDisabledSelectedForeground != null ? this.toolbarDisabledSelectedForeground : this.disabledText) : (this.disabledSelectedForeground != null ? this.disabledSelectedForeground : this.disabledText), null, null, toolBarButton ? this.toolbarPressedForeground : this.pressedForeground);
        }
        if (toolBarButton) {
            return FlatButtonUI.buttonStateColor(c2, fg, this.disabledText, null, this.toolbarHoverForeground, this.toolbarPressedForeground);
        }
        boolean def = FlatButtonUI.isDefaultButton(c2);
        return FlatButtonUI.buttonStateColor(c2, this.getForegroundBase(c2, def), this.disabledText, this.isCustomForeground(fg) ? null : (def ? this.defaultFocusedForeground : this.focusedForeground), def ? this.defaultHoverForeground : this.hoverForeground, def ? this.defaultPressedForeground : this.pressedForeground);
    }

    protected Color getForegroundBase(JComponent c2, boolean def) {
        Color fg = c2.getForeground();
        if (this.isCustomForeground(fg)) {
            return fg;
        }
        return def ? this.defaultForeground : fg;
    }

    protected boolean isCustomForeground(Color fg) {
        return fg != this.foreground;
    }

    @Override
    public Dimension getPreferredSize(JComponent c2) {
        if (FlatButtonUI.isHelpButton(c2)) {
            return new Dimension(this.helpButtonIcon.getIconWidth(), this.helpButtonIcon.getIconHeight());
        }
        Dimension prefSize = super.getPreferredSize(c2);
        if (prefSize == null) {
            return null;
        }
        prefSize.width += this.defaultBoldPlainWidthDiff(c2);
        boolean isIconOnlyOrSingleCharacter = FlatButtonUI.isIconOnlyOrSingleCharacterButton(c2);
        if (FlatClientProperties.clientPropertyBoolean(c2, "JButton.squareSize", this.squareSize)) {
            prefSize.width = prefSize.height = Math.max(prefSize.width, prefSize.height);
        } else if (isIconOnlyOrSingleCharacter && ((AbstractButton)c2).getIcon() == null) {
            prefSize.width = Math.max(prefSize.width, prefSize.height);
        } else if (!isIconOnlyOrSingleCharacter && !FlatButtonUI.isToolBarButton(c2) && c2.getBorder() instanceof FlatButtonBorder && this.hasDefaultMargins(c2)) {
            int fw = Math.round(FlatUIUtils.getBorderFocusWidth(c2) * 2.0f);
            prefSize.width = Math.max(prefSize.width, UIScale.scale(FlatUIUtils.minimumWidth(c2, this.minimumWidth)) + fw);
            prefSize.height = Math.max(prefSize.height, UIScale.scale(FlatUIUtils.minimumHeight(c2, this.minimumHeight)) + fw);
        }
        return prefSize;
    }

    private int defaultBoldPlainWidthDiff(JComponent c2) {
        if (this.defaultBoldText && FlatButtonUI.isDefaultButton(c2) && c2.getFont() instanceof UIResource) {
            int plainWidth;
            String text = ((AbstractButton)c2).getText();
            if (text == null || text.isEmpty()) {
                return 0;
            }
            Font font = c2.getFont();
            Font boldFont = font.deriveFont(1);
            int boldWidth = c2.getFontMetrics(boldFont).stringWidth(text);
            if (boldWidth > (plainWidth = c2.getFontMetrics(font).stringWidth(text))) {
                return boldWidth - plainWidth;
            }
        }
        return 0;
    }

    private boolean hasDefaultMargins(JComponent c2) {
        Insets margin = ((AbstractButton)c2).getMargin();
        return margin instanceof UIResource && Objects.equals(margin, this.defaultMargin);
    }

    @Override
    public int getBaseline(JComponent c2, int width, int height) {
        return FlatButtonUI.getBaselineImpl(c2, width, height);
    }

    static int getBaselineImpl(JComponent c2, int width, int height) {
        if (width < 0 || height < 0) {
            throw new IllegalArgumentException();
        }
        AbstractButton b2 = (AbstractButton)c2;
        String text = b2.getText();
        if (text == null || text.isEmpty()) {
            return -1;
        }
        FontMetrics fm = b2.getFontMetrics(b2.getFont());
        FlatButtonUI.layout(b2, fm, width, height);
        View view = (View)b2.getClientProperty("html");
        if (view != null) {
            int baseline = BasicHTML.getHTMLBaseline(view, FlatButtonUI.textR.width, FlatButtonUI.textR.height);
            return baseline >= 0 ? FlatButtonUI.textR.y + baseline : baseline;
        }
        return FlatButtonUI.textR.y + fm.getAscent();
    }

    private static String layout(AbstractButton b2, FontMetrics fm, int width, int height) {
        Insets insets = b2.getInsets();
        viewR.setBounds(insets.left, insets.top, width - insets.left - insets.right, height - insets.top - insets.bottom);
        textR.setBounds(0, 0, 0, 0);
        iconR.setBounds(0, 0, 0, 0);
        String text = b2.getText();
        return SwingUtilities.layoutCompoundLabel(b2, fm, text, b2.getIcon(), b2.getVerticalAlignment(), b2.getHorizontalAlignment(), b2.getVerticalTextPosition(), b2.getHorizontalTextPosition(), viewR, iconR, textR, text != null ? b2.getIconTextGap() : 0);
    }

    protected class FlatButtonListener
    extends BasicButtonListener {
        private final AbstractButton b;

        protected FlatButtonListener(AbstractButton b2) {
            super(b2);
            this.b = b2;
        }

        @Override
        public void propertyChange(PropertyChangeEvent e2) {
            super.propertyChange(e2);
            FlatButtonUI.this.propertyChange(this.b, e2);
        }

        @Override
        public void stateChanged(ChangeEvent e2) {
            JToolBar toolBar;
            ToolBarUI ui;
            HiDPIUtils.repaint(this.b);
            AbstractButton b2 = (AbstractButton)e2.getSource();
            Container parent = b2.getParent();
            if (parent instanceof JToolBar && (ui = (toolBar = (JToolBar)parent).getUI()) instanceof FlatToolBarUI) {
                ((FlatToolBarUI)ui).repaintButtonGroup(b2);
            }
        }

        @Override
        public void focusGained(FocusEvent e2) {
            super.focusGained(e2);
            HiDPIUtils.repaint(this.b);
        }

        @Override
        public void focusLost(FocusEvent e2) {
            super.focusLost(e2);
            HiDPIUtils.repaint(this.b);
        }
    }
}

