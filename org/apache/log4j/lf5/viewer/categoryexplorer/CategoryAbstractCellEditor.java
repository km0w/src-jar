/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j.lf5.viewer.categoryexplorer;

import java.awt.Component;
import java.awt.event.MouseEvent;
import java.util.EventObject;
import javax.swing.JTable;
import javax.swing.JTree;
import javax.swing.event.CellEditorListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.EventListenerList;
import javax.swing.table.TableCellEditor;
import javax.swing.tree.TreeCellEditor;

public class CategoryAbstractCellEditor
implements TableCellEditor,
TreeCellEditor {
    protected EventListenerList _listenerList = new EventListenerList();
    protected Object _value;
    protected ChangeEvent _changeEvent = null;
    protected int _clickCountToStart = 1;

    public Object getCellEditorValue() {
        return this._value;
    }

    public void setCellEditorValue(Object value) {
        this._value = value;
    }

    public void setClickCountToStart(int count2) {
        this._clickCountToStart = count2;
    }

    public int getClickCountToStart() {
        return this._clickCountToStart;
    }

    public boolean isCellEditable(EventObject anEvent) {
        return !(anEvent instanceof MouseEvent) || ((MouseEvent)anEvent).getClickCount() >= this._clickCountToStart;
    }

    public boolean shouldSelectCell(EventObject anEvent) {
        return this.isCellEditable(anEvent) && (anEvent == null || ((MouseEvent)anEvent).getClickCount() >= this._clickCountToStart);
    }

    public boolean stopCellEditing() {
        this.fireEditingStopped();
        return true;
    }

    public void cancelCellEditing() {
        this.fireEditingCanceled();
    }

    public void addCellEditorListener(CellEditorListener l) {
        this._listenerList.add(CellEditorListener.class, l);
    }

    public void removeCellEditorListener(CellEditorListener l) {
        this._listenerList.remove(CellEditorListener.class, l);
    }

    public Component getTreeCellEditorComponent(JTree tree, Object value, boolean isSelected, boolean expanded, boolean leaf, int row) {
        return null;
    }

    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        return null;
    }

    protected void fireEditingStopped() {
        Object[] listeners = this._listenerList.getListenerList();
        for (int i2 = listeners.length - 2; i2 >= 0; i2 -= 2) {
            if (listeners[i2] != (class$javax$swing$event$CellEditorListener == null ? CategoryAbstractCellEditor.class$("javax.swing.event.CellEditorListener") : class$javax$swing$event$CellEditorListener)) continue;
            if (this._changeEvent == null) {
                this._changeEvent = new ChangeEvent(this);
            }
            ((CellEditorListener)listeners[i2 + 1]).editingStopped(this._changeEvent);
        }
    }

    protected void fireEditingCanceled() {
        Object[] listeners = this._listenerList.getListenerList();
        for (int i2 = listeners.length - 2; i2 >= 0; i2 -= 2) {
            if (listeners[i2] != (class$javax$swing$event$CellEditorListener == null ? CategoryAbstractCellEditor.class$("javax.swing.event.CellEditorListener") : class$javax$swing$event$CellEditorListener)) continue;
            if (this._changeEvent == null) {
                this._changeEvent = new ChangeEvent(this);
            }
            ((CellEditorListener)listeners[i2 + 1]).editingCanceled(this._changeEvent);
        }
    }
}

