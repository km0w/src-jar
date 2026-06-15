/*
 * Decompiled with CFR 0.152.
 */
package com.formdev.flatlaf.ui;

import com.formdev.flatlaf.ui.FlatStylingSupport;
import com.formdev.flatlaf.ui.FlatTitlePane;
import com.formdev.flatlaf.ui.FlatUIUtils;
import com.formdev.flatlaf.util.HiDPIUtils;
import com.formdev.flatlaf.util.LoggingFacade;
import com.formdev.flatlaf.util.UIScale;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.FocusTraversalPolicy;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.event.ContainerEvent;
import java.awt.event.ContainerListener;
import java.beans.PropertyChangeListener;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Map;
import javax.swing.AbstractButton;
import javax.swing.ButtonGroup;
import javax.swing.ButtonModel;
import javax.swing.DefaultButtonModel;
import javax.swing.InputMap;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JToolBar;
import javax.swing.LayoutFocusTraversalPolicy;
import javax.swing.RootPaneContainer;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.plaf.ComponentUI;
import javax.swing.plaf.basic.BasicToolBarUI;

public class FlatToolBarUI
extends BasicToolBarUI
implements FlatStylingSupport.StyleableUI,
FlatTitlePane.TitleBarCaptionHitTest {
    @FlatStylingSupport.Styleable
    protected boolean focusableButtons;
    @FlatStylingSupport.Styleable
    protected boolean arrowKeysOnlyNavigation;
    @FlatStylingSupport.Styleable
    protected int hoverButtonGroupArc;
    @FlatStylingSupport.Styleable
    protected Color hoverButtonGroupBackground;
    @FlatStylingSupport.Styleable
    protected Insets borderMargins;
    @FlatStylingSupport.Styleable
    protected Color gripColor;
    @FlatStylingSupport.Styleable
    protected Integer separatorWidth;
    @FlatStylingSupport.Styleable
    protected Color separatorColor;
    private FocusTraversalPolicy focusTraversalPolicy;
    private Boolean oldFloatable;
    private Map<String, Object> oldStyleValues;

    public static ComponentUI createUI(JComponent c2) {
        return new FlatToolBarUI();
    }

    @Override
    public void installUI(JComponent c2) {
        super.installUI(c2);
        this.installFocusTraversalPolicy();
        this.installStyle();
        if (!this.focusableButtons) {
            this.setButtonsFocusable(false);
        }
    }

    @Override
    public void uninstallUI(JComponent c2) {
        super.uninstallUI(c2);
        if (!this.focusableButtons) {
            this.setButtonsFocusable(true);
        }
        this.uninstallFocusTraversalPolicy();
        this.oldStyleValues = null;
    }

    @Override
    protected void installDefaults() {
        super.installDefaults();
        this.focusableButtons = UIManager.getBoolean("ToolBar.focusableButtons");
        this.arrowKeysOnlyNavigation = UIManager.getBoolean("ToolBar.arrowKeysOnlyNavigation");
        this.hoverButtonGroupArc = UIManager.getInt("ToolBar.hoverButtonGroupArc");
        this.hoverButtonGroupBackground = UIManager.getColor("ToolBar.hoverButtonGroupBackground");
        if (!UIManager.getBoolean("ToolBar.floatable")) {
            this.oldFloatable = this.toolBar.isFloatable();
            this.toolBar.setFloatable(false);
        } else {
            this.oldFloatable = null;
        }
    }

    @Override
    protected void uninstallDefaults() {
        super.uninstallDefaults();
        this.hoverButtonGroupBackground = null;
        if (this.oldFloatable != null) {
            this.toolBar.setFloatable(this.oldFloatable);
            this.oldFloatable = null;
        }
    }

    @Override
    protected RootPaneContainer createFloatingWindow(JToolBar toolbar) {
        RootPaneContainer floatingWindow = super.createFloatingWindow(toolbar);
        floatingWindow.getRootPane().putClientProperty("Window.style", "small");
        return floatingWindow;
    }

    @Override
    protected ContainerListener createToolBarContListener() {
        return new BasicToolBarUI.ToolBarContListener(){

            @Override
            public void componentAdded(ContainerEvent e2) {
                super.componentAdded(e2);
                if (!FlatToolBarUI.this.focusableButtons) {
                    FlatToolBarUI.this.setButtonFocusable(e2.getChild(), false);
                }
            }

            @Override
            public void componentRemoved(ContainerEvent e2) {
                super.componentRemoved(e2);
                if (!FlatToolBarUI.this.focusableButtons) {
                    FlatToolBarUI.this.setButtonFocusable(e2.getChild(), true);
                }
            }
        };
    }

    @Override
    protected PropertyChangeListener createPropertyListener() {
        return FlatStylingSupport.createPropertyChangeListener(this.toolBar, this::installStyle, super.createPropertyListener());
    }

    protected void installStyle() {
        try {
            this.applyStyle(FlatStylingSupport.getResolvedStyle(this.toolBar, "ToolBar"));
        }
        catch (RuntimeException ex) {
            LoggingFacade.INSTANCE.logSevere(null, ex);
        }
    }

    protected void applyStyle(Object style) {
        boolean oldFocusableButtons = this.focusableButtons;
        boolean oldArrowKeysOnlyNavigation = this.arrowKeysOnlyNavigation;
        this.oldStyleValues = FlatStylingSupport.parseAndApply(this.oldStyleValues, style, this::applyStyleProperty);
        if (this.focusableButtons != oldFocusableButtons) {
            this.setButtonsFocusable(this.focusableButtons);
        }
        if (this.arrowKeysOnlyNavigation != oldArrowKeysOnlyNavigation || this.focusableButtons != oldFocusableButtons) {
            if (this.arrowKeysOnlyNavigation) {
                this.installFocusTraversalPolicy();
            } else {
                this.uninstallFocusTraversalPolicy();
            }
        }
    }

    protected Object applyStyleProperty(String key, Object value) {
        return FlatStylingSupport.applyToAnnotatedObjectOrComponent(this, this.toolBar, key, value);
    }

    @Override
    public Map<String, Class<?>> getStyleableInfos(JComponent c2) {
        return FlatStylingSupport.getAnnotatedStyleableInfos(this);
    }

    @Override
    public Object getStyleableValue(JComponent c2, String key) {
        return FlatStylingSupport.getAnnotatedStyleableValue(this, key);
    }

    protected void setButtonsFocusable(boolean focusable) {
        for (Component c2 : this.toolBar.getComponents()) {
            this.setButtonFocusable(c2, focusable);
        }
    }

    private void setButtonFocusable(Component c2, boolean focusable) {
        if (c2 instanceof AbstractButton && focusable != c2.isFocusable()) {
            c2.setFocusable(focusable);
        }
    }

    protected void installFocusTraversalPolicy() {
        if (!this.arrowKeysOnlyNavigation || !this.focusableButtons || this.toolBar.getFocusTraversalPolicy() != null) {
            return;
        }
        this.focusTraversalPolicy = this.createFocusTraversalPolicy();
        if (this.focusTraversalPolicy != null) {
            this.toolBar.setFocusTraversalPolicy(this.focusTraversalPolicy);
            this.toolBar.setFocusTraversalPolicyProvider(true);
        }
    }

    protected void uninstallFocusTraversalPolicy() {
        if (this.focusTraversalPolicy != null && this.toolBar.getFocusTraversalPolicy() == this.focusTraversalPolicy) {
            this.toolBar.setFocusTraversalPolicy(null);
            this.toolBar.setFocusTraversalPolicyProvider(false);
        }
        this.focusTraversalPolicy = null;
    }

    protected FocusTraversalPolicy createFocusTraversalPolicy() {
        return new FlatToolBarFocusTraversalPolicy();
    }

    @Override
    protected void navigateFocusedComp(int direction) {
        block9: {
            Component c2;
            int add;
            int count2 = this.toolBar.getComponentCount();
            if (this.focusedCompIndex < 0 || this.focusedCompIndex >= count2) {
                return;
            }
            switch (direction) {
                case 3: 
                case 5: {
                    add = 1;
                    break;
                }
                case 1: 
                case 7: {
                    add = -1;
                    break;
                }
                default: {
                    return;
                }
            }
            int i2 = this.focusedCompIndex;
            do {
                if ((i2 += add) < 0) {
                    i2 = count2 - 1;
                } else if (i2 >= count2) {
                    i2 = 0;
                }
                if (i2 == this.focusedCompIndex) break block9;
            } while (!FlatToolBarUI.canBeFocusOwner(c2 = this.toolBar.getComponentAtIndex(i2)));
            c2.requestFocus();
            return;
        }
    }

    private static boolean canBeFocusOwner(Component c2) {
        if (!(c2 != null && c2.isEnabled() && c2.isVisible() && c2.isDisplayable() && c2.isFocusable())) {
            return false;
        }
        if (c2 instanceof JComboBox) {
            JComboBox comboBox = (JComboBox)c2;
            return comboBox.getUI().isFocusTraversable(comboBox);
        }
        if (c2 instanceof JComponent) {
            InputMap inputMap;
            for (inputMap = ((JComponent)c2).getInputMap(0); inputMap != null && inputMap.size() == 0; inputMap = inputMap.getParent()) {
            }
            if (inputMap == null) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected void setBorderToRollover(Component c2) {
    }

    @Override
    protected void setBorderToNonRollover(Component c2) {
    }

    @Override
    protected void setBorderToNormal(Component c2) {
    }

    @Override
    protected void installRolloverBorders(JComponent c2) {
    }

    @Override
    protected void installNonRolloverBorders(JComponent c2) {
    }

    @Override
    protected void installNormalBorders(JComponent c2) {
    }

    @Override
    protected Border createRolloverBorder() {
        return null;
    }

    @Override
    protected Border createNonRolloverBorder() {
        return null;
    }

    @Override
    public void setOrientation(int orientation) {
        Insets margin;
        Insets newMargin;
        if (orientation != this.toolBar.getOrientation() && !(newMargin = new Insets(margin.left, margin.top, margin.right, margin.bottom)).equals(margin = this.toolBar.getMargin())) {
            this.toolBar.setMargin(newMargin);
        }
        super.setOrientation(orientation);
    }

    @Override
    public void paint(Graphics g, JComponent c2) {
        super.paint(g, c2);
        this.paintButtonGroup(g);
    }

    protected void paintButtonGroup(Graphics g) {
        Component b2;
        if (this.hoverButtonGroupBackground == null) {
            return;
        }
        ButtonGroup group = null;
        Component[] componentArray = this.toolBar.getComponents();
        int n = componentArray.length;
        for (int j = 0; !(j >= n || (b2 = componentArray[j]) instanceof AbstractButton && ((AbstractButton)b2).getModel().isRollover() && (group = this.getButtonGroup((AbstractButton)b2)) != null); ++j) {
        }
        if (group == null) {
            return;
        }
        ArrayList<Rectangle> rects = new ArrayList<Rectangle>();
        Enumeration<AbstractButton> e2 = group.getElements();
        while (e2.hasMoreElements()) {
            AbstractButton gb = e2.nextElement();
            if (gb.getParent() != this.toolBar) continue;
            rects.add(gb.getBounds());
        }
        boolean horizontal = this.toolBar.getOrientation() == 0;
        rects.sort((r1, r2) -> horizontal ? r1.x - r2.x : r1.y - r2.y);
        Object[] oldRenderingHints = FlatUIUtils.setRenderingHints(g);
        g.setColor(FlatUIUtils.deriveColor(this.hoverButtonGroupBackground, this.toolBar.getBackground()));
        int maxSepWidth = UIScale.scale(10);
        Rectangle gr = null;
        for (Rectangle r : rects) {
            if (gr == null) {
                gr = r;
                continue;
            }
            if (horizontal ? gr.x + gr.width + maxSepWidth >= r.x : gr.y + gr.height + maxSepWidth >= r.y) {
                gr = gr.union(r);
                continue;
            }
            FlatUIUtils.paintComponentBackground((Graphics2D)g, gr.x, gr.y, gr.width, gr.height, 0.0f, UIScale.scale(this.hoverButtonGroupArc));
            gr = r;
        }
        if (gr != null) {
            FlatUIUtils.paintComponentBackground((Graphics2D)g, gr.x, gr.y, gr.width, gr.height, 0.0f, UIScale.scale(this.hoverButtonGroupArc));
        }
        FlatUIUtils.resetRenderingHints(g, oldRenderingHints);
    }

    protected void repaintButtonGroup(AbstractButton b2) {
        if (this.hoverButtonGroupBackground == null) {
            return;
        }
        ButtonGroup group = this.getButtonGroup(b2);
        if (group == null) {
            return;
        }
        Rectangle gr = null;
        Enumeration<AbstractButton> e2 = group.getElements();
        while (e2.hasMoreElements()) {
            AbstractButton gb = e2.nextElement();
            Container parent = gb.getParent();
            if (parent != this.toolBar) continue;
            gr = gr != null ? gr.union(gb.getBounds()) : gb.getBounds();
        }
        if (gr != null) {
            HiDPIUtils.repaint(this.toolBar, gr);
        }
    }

    private ButtonGroup getButtonGroup(AbstractButton b2) {
        ButtonModel model = b2.getModel();
        return model instanceof DefaultButtonModel ? ((DefaultButtonModel)model).getGroup() : null;
    }

    @Override
    public Boolean isTitleBarCaptionAt(int x, int y) {
        return null;
    }

    protected class FlatToolBarFocusTraversalPolicy
    extends LayoutFocusTraversalPolicy {
        protected FlatToolBarFocusTraversalPolicy() {
        }

        @Override
        public Component getComponentAfter(Container aContainer, Component aComponent) {
            if (!(aComponent instanceof AbstractButton)) {
                return super.getComponentAfter(aContainer, aComponent);
            }
            Component c2 = aComponent;
            while ((c2 = super.getComponentAfter(aContainer, c2)) != null) {
                if (c2 instanceof AbstractButton) continue;
                return c2;
            }
            return null;
        }

        @Override
        public Component getComponentBefore(Container aContainer, Component aComponent) {
            if (!(aComponent instanceof AbstractButton)) {
                return super.getComponentBefore(aContainer, aComponent);
            }
            Component c2 = aComponent;
            while ((c2 = super.getComponentBefore(aContainer, c2)) != null) {
                if (c2 instanceof AbstractButton) continue;
                return c2;
            }
            return null;
        }

        @Override
        public Component getFirstComponent(Container aContainer) {
            return this.getRecentComponent(aContainer, true);
        }

        @Override
        public Component getLastComponent(Container aContainer) {
            return this.getRecentComponent(aContainer, false);
        }

        private Component getRecentComponent(Container aContainer, boolean first2) {
            Component c2;
            if (FlatToolBarUI.this.focusedCompIndex >= 0 && FlatToolBarUI.this.focusedCompIndex < FlatToolBarUI.this.toolBar.getComponentCount() && this.accept(c2 = FlatToolBarUI.this.toolBar.getComponent(FlatToolBarUI.this.focusedCompIndex))) {
                return c2;
            }
            return first2 ? super.getFirstComponent(aContainer) : super.getLastComponent(aContainer);
        }
    }
}

