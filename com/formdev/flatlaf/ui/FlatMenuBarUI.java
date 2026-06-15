/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.ui;

import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.ui.FlatRootPaneUI;
import com.formdev.flatlaf.ui.FlatStylingSupport;
import com.formdev.flatlaf.ui.FlatTitlePane;
import com.formdev.flatlaf.ui.FlatUIAction;
import com.formdev.flatlaf.ui.FlatUIUtils;
import com.formdev.flatlaf.util.LoggingFacade;
import com.formdev.flatlaf.util.SystemInfo;
import com.formdev.flatlaf.util.UIScale;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.beans.PropertyChangeListener;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.swing.ActionMap;
import javax.swing.JComponent;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JRootPane;
import javax.swing.LookAndFeel;
import javax.swing.MenuElement;
import javax.swing.MenuSelectionManager;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.UIResource;
import javax.swing.plaf.basic.BasicMenuBarUI;
import javax.swing.plaf.basic.DefaultMenuLayout;

public class FlatMenuBarUI
extends BasicMenuBarUI
implements FlatStylingSupport.StyleableUI {
    @FlatStylingSupport.Styleable
    protected Insets itemMargins;
    @FlatStylingSupport.Styleable
    protected Insets selectionInsets;
    @FlatStylingSupport.Styleable
    protected Insets selectionEmbeddedInsets;
    @FlatStylingSupport.Styleable
    protected int selectionArc = -1;
    @FlatStylingSupport.Styleable
    protected Color hoverBackground;
    @FlatStylingSupport.Styleable
    protected Color selectionBackground;
    @FlatStylingSupport.Styleable
    protected Color selectionForeground;
    @FlatStylingSupport.Styleable
    protected Color underlineSelectionBackground;
    @FlatStylingSupport.Styleable
    protected Color underlineSelectionColor;
    @FlatStylingSupport.Styleable
    protected int underlineSelectionHeight = -1;
    private PropertyChangeListener propertyChangeListener;
    private Map<String, Object> oldStyleValues;
    private AtomicBoolean borderShared;

    public static ComponentUI createUI(JComponent c2) {
        return new FlatMenuBarUI();
    }

    @Override
    public void installUI(JComponent c2) {
        super.installUI(c2);
        this.installStyle();
    }

    @Override
    protected void installDefaults() {
        super.installDefaults();
        LookAndFeel.installProperty(this.menuBar, "opaque", false);
        LayoutManager layout = this.menuBar.getLayout();
        if (layout == null || layout instanceof UIResource) {
            this.menuBar.setLayout(new FlatMenuBarLayout(this.menuBar));
        }
    }

    @Override
    protected void uninstallDefaults() {
        super.uninstallDefaults();
        this.oldStyleValues = null;
        this.borderShared = null;
    }

    @Override
    protected void installListeners() {
        super.installListeners();
        this.propertyChangeListener = FlatStylingSupport.createPropertyChangeListener(this.menuBar, this::installStyle, null);
        this.menuBar.addPropertyChangeListener(this.propertyChangeListener);
    }

    @Override
    protected void uninstallListeners() {
        super.uninstallListeners();
        this.menuBar.removePropertyChangeListener(this.propertyChangeListener);
        this.propertyChangeListener = null;
    }

    @Override
    protected void installKeyboardActions() {
        super.installKeyboardActions();
        ActionMap map2 = SwingUtilities.getUIActionMap(this.menuBar);
        if (map2 != null && !(map2.get("takeFocus") instanceof TakeFocusAction)) {
            map2.put("takeFocus", new TakeFocusAction("takeFocus"));
        }
    }

    protected void installStyle() {
        try {
            this.applyStyle(FlatStylingSupport.getResolvedStyle(this.menuBar, "MenuBar"));
        }
        catch (RuntimeException ex) {
            LoggingFacade.INSTANCE.logSevere(null, ex);
        }
    }

    protected void applyStyle(Object style) {
        this.oldStyleValues = FlatStylingSupport.parseAndApply(this.oldStyleValues, style, this::applyStyleProperty);
    }

    protected Object applyStyleProperty(String key, Object value) {
        if (this.borderShared == null) {
            this.borderShared = new AtomicBoolean(true);
        }
        return FlatStylingSupport.applyToAnnotatedObjectOrBorder(this, key, value, this.menuBar, this.borderShared);
    }

    @Override
    public Map<String, Class<?>> getStyleableInfos(JComponent c2) {
        return FlatStylingSupport.getAnnotatedStyleableInfos(this, this.menuBar.getBorder());
    }

    @Override
    public Object getStyleableValue(JComponent c2, String key) {
        return FlatStylingSupport.getAnnotatedStyleableValue(this, this.menuBar.getBorder(), key);
    }

    @Override
    public void update(Graphics g, JComponent c2) {
        Color background = this.getBackground(c2);
        if (background != null) {
            g.setColor(background);
            g.fillRect(0, 0, c2.getWidth(), c2.getHeight());
        }
        this.paint(g, c2);
    }

    protected Color getBackground(JComponent c2) {
        Color background = c2.getBackground();
        if (c2.isOpaque()) {
            return background;
        }
        if (!(background instanceof UIResource)) {
            return null;
        }
        JRootPane rootPane = SwingUtilities.getRootPane(c2);
        if (rootPane == null || !(rootPane.getParent() instanceof Window) || rootPane.getJMenuBar() != c2) {
            return background;
        }
        if (FlatMenuBarUI.useUnifiedBackground(c2)) {
            background = FlatUIUtils.getParentBackground(c2);
        }
        if (FlatUIUtils.isFullScreen(rootPane)) {
            return background;
        }
        return FlatRootPaneUI.isMenuBarEmbedded(rootPane) ? null : background;
    }

    static boolean useUnifiedBackground(Component c2) {
        JRootPane rootPane;
        return UIManager.getBoolean("TitlePane.unifiedBackground") && (rootPane = SwingUtilities.getRootPane(c2)) != null && rootPane.getParent() instanceof Window && rootPane.getJMenuBar() == c2 && rootPane.getWindowDecorationStyle() != 0;
    }

    private static class TakeFocusAction
    extends FlatUIAction {
        TakeFocusAction(String name) {
            super(name);
        }

        @Override
        public void actionPerformed(ActionEvent e2) {
            JMenuBar menuBar = (JMenuBar)e2.getSource();
            JMenu menu = menuBar.getMenu(0);
            if (menu != null) {
                MenuElement[] menuElementArray;
                MenuSelectionManager menuSelectionManager = MenuSelectionManager.defaultManager();
                if (SystemInfo.isWindows) {
                    MenuElement[] menuElementArray2 = new MenuElement[2];
                    menuElementArray2[0] = menuBar;
                    menuElementArray = menuElementArray2;
                    menuElementArray2[1] = menu;
                } else {
                    MenuElement[] menuElementArray3 = new MenuElement[3];
                    menuElementArray3[0] = menuBar;
                    menuElementArray3[1] = menu;
                    menuElementArray = menuElementArray3;
                    menuElementArray3[2] = menu.getPopupMenu();
                }
                menuSelectionManager.setSelectedPath(menuElementArray);
                FlatLaf.showMnemonics(menuBar);
            }
        }
    }

    protected static class FlatMenuBarLayout
    extends DefaultMenuLayout {
        public FlatMenuBarLayout(Container target) {
            super(target, 2);
        }

        @Override
        public void layoutContainer(Container target) {
            block14: {
                int offset;
                super.layoutContainer(target);
                JRootPane rootPane = SwingUtilities.getRootPane(target);
                if (rootPane == null || rootPane.getJMenuBar() != target) {
                    return;
                }
                FlatTitlePane titlePane = FlatRootPaneUI.getTitlePane(rootPane);
                if (titlePane == null || !titlePane.isMenuBarEmbedded()) {
                    return;
                }
                Component horizontalGlue = titlePane.findHorizontalGlue((JMenuBar)target);
                int minTitleWidth = UIScale.scale(titlePane.titleMinimumWidth);
                if (horizontalGlue == null || horizontalGlue.getWidth() >= minTitleWidth) break block14;
                int glueIndex = -1;
                Component[] components = target.getComponents();
                for (int i2 = components.length - 1; i2 >= 0; --i2) {
                    if (components[i2] != horizontalGlue) continue;
                    glueIndex = i2;
                    break;
                }
                if (glueIndex < 0) {
                    return;
                }
                if (target.getComponentOrientation().isLeftToRight()) {
                    Component c2;
                    int i3;
                    offset = minTitleWidth - horizontalGlue.getWidth();
                    horizontalGlue.setSize(minTitleWidth, horizontalGlue.getHeight());
                    int minGlueX = target.getWidth() - target.getInsets().right - minTitleWidth;
                    if (minGlueX < horizontalGlue.getX()) {
                        offset -= horizontalGlue.getX() - minGlueX;
                        horizontalGlue.setLocation(minGlueX, horizontalGlue.getY());
                        for (i3 = glueIndex - 1; i3 >= 0; --i3) {
                            c2 = components[i3];
                            if (c2.getX() <= minGlueX) {
                                c2.setSize(minGlueX - c2.getX(), c2.getHeight());
                                break;
                            }
                            c2.setBounds(minGlueX, c2.getY(), 0, c2.getHeight());
                        }
                    }
                    for (i3 = glueIndex + 1; i3 < components.length; ++i3) {
                        c2 = components[i3];
                        c2.setLocation(c2.getX() + offset, c2.getY());
                    }
                } else {
                    offset = minTitleWidth - horizontalGlue.getWidth();
                    horizontalGlue.setBounds(horizontalGlue.getX() - offset, horizontalGlue.getY(), minTitleWidth, horizontalGlue.getHeight());
                    int minGlueX = target.getInsets().left;
                    if (minGlueX > horizontalGlue.getX()) {
                        offset -= horizontalGlue.getX() - minGlueX;
                        horizontalGlue.setLocation(minGlueX, horizontalGlue.getY());
                        int x = horizontalGlue.getX() + horizontalGlue.getWidth();
                        for (int i4 = glueIndex - 1; i4 >= 0; --i4) {
                            Component c3 = components[i4];
                            if (c3.getX() + c3.getWidth() >= x) {
                                c3.setBounds(x, c3.getY(), c3.getWidth() - (x - c3.getX()), c3.getHeight());
                                break;
                            }
                            c3.setBounds(x, c3.getY(), 0, c3.getHeight());
                        }
                    }
                    for (int i5 = glueIndex + 1; i5 < components.length; ++i5) {
                        Component c4 = components[i5];
                        c4.setLocation(c4.getX() - offset, c4.getY());
                    }
                }
            }
        }
    }
}

