/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents
 *  xyz.wagyourtail.jvmdg.j16.RecordComponents$Value
 */
package com.viaversion.viabackwards.api;

import ViaBackwards.xyz.wagyourtail.jvmdg.j16.stub.java_base.J_L_Record;
import java.util.Arrays;
import java.util.Objects;
import xyz.wagyourtail.jvmdg.j16.RecordComponents;

@RecordComponents(value={@RecordComponents.Value(name="pageNavigationTitle", type=String.class), @RecordComponents.Value(name="pageNavigationNext", type=String.class), @RecordComponents.Value(name="pageNavigationPrevious", type=String.class), @RecordComponents.Value(name="increaseValue", type=String.class), @RecordComponents.Value(name="decreaseValue", type=String.class), @RecordComponents.Value(name="valueRange", type=String.class), @RecordComponents.Value(name="nextOption", type=String.class), @RecordComponents.Value(name="previousOption", type=String.class), @RecordComponents.Value(name="currentValue", type=String.class), @RecordComponents.Value(name="editValue", type=String.class), @RecordComponents.Value(name="setText", type=String.class), @RecordComponents.Value(name="close", type=String.class), @RecordComponents.Value(name="toggleValue", type=String.class)})
public final class DialogStyleConfig
extends J_L_Record {
    private final String pageNavigationTitle;
    private final String pageNavigationNext;
    private final String pageNavigationPrevious;
    private final String increaseValue;
    private final String decreaseValue;
    private final String valueRange;
    private final String nextOption;
    private final String previousOption;
    private final String currentValue;
    private final String editValue;
    private final String setText;
    private final String close;
    private final String toggleValue;

    public DialogStyleConfig(String pageNavigationTitle, String pageNavigationNext, String pageNavigationPrevious, String increaseValue, String decreaseValue, String valueRange, String nextOption, String previousOption, String currentValue, String editValue, String setText, String close, String toggleValue) {
        this.pageNavigationTitle = pageNavigationTitle;
        this.pageNavigationNext = pageNavigationNext;
        this.pageNavigationPrevious = pageNavigationPrevious;
        this.increaseValue = increaseValue;
        this.decreaseValue = decreaseValue;
        this.valueRange = valueRange;
        this.nextOption = nextOption;
        this.previousOption = previousOption;
        this.currentValue = currentValue;
        this.editValue = editValue;
        this.setText = setText;
        this.close = close;
        this.toggleValue = toggleValue;
    }

    @Override
    public final String toString() {
        return DialogStyleConfig.jvmdowngrader$toString$toString(this);
    }

    @Override
    public final int hashCode() {
        return DialogStyleConfig.jvmdowngrader$hashCode$hashCode(this);
    }

    @Override
    public final boolean equals(Object o) {
        return DialogStyleConfig.jvmdowngrader$equals$equals(this, o);
    }

    public String pageNavigationTitle() {
        return this.pageNavigationTitle;
    }

    public String pageNavigationNext() {
        return this.pageNavigationNext;
    }

    public String pageNavigationPrevious() {
        return this.pageNavigationPrevious;
    }

    public String increaseValue() {
        return this.increaseValue;
    }

    public String decreaseValue() {
        return this.decreaseValue;
    }

    public String valueRange() {
        return this.valueRange;
    }

    public String nextOption() {
        return this.nextOption;
    }

    public String previousOption() {
        return this.previousOption;
    }

    public String currentValue() {
        return this.currentValue;
    }

    public String editValue() {
        return this.editValue;
    }

    public String setText() {
        return this.setText;
    }

    public String close() {
        return this.close;
    }

    public String toggleValue() {
        return this.toggleValue;
    }

    private static /* synthetic */ String jvmdowngrader$toString$toString(DialogStyleConfig dialogStyleConfig) {
        DialogStyleConfig dialogStyleConfig2 = dialogStyleConfig;
        return "DialogStyleConfig[" + "pageNavigationTitle=" + dialogStyleConfig.pageNavigationTitle + ", " + "pageNavigationNext=" + dialogStyleConfig.pageNavigationNext + ", " + "pageNavigationPrevious=" + dialogStyleConfig.pageNavigationPrevious + ", " + "increaseValue=" + dialogStyleConfig.increaseValue + ", " + "decreaseValue=" + dialogStyleConfig.decreaseValue + ", " + "valueRange=" + dialogStyleConfig.valueRange + ", " + "nextOption=" + dialogStyleConfig.nextOption + ", " + "previousOption=" + dialogStyleConfig.previousOption + ", " + "currentValue=" + dialogStyleConfig.currentValue + ", " + "editValue=" + dialogStyleConfig.editValue + ", " + "setText=" + dialogStyleConfig.setText + ", " + "close=" + dialogStyleConfig.close + ", " + "toggleValue=" + dialogStyleConfig.toggleValue + "]";
    }

    private static /* synthetic */ int jvmdowngrader$hashCode$hashCode(DialogStyleConfig dialogStyleConfig) {
        Object[] objectArray = new Object[]{dialogStyleConfig.pageNavigationTitle, dialogStyleConfig.pageNavigationNext, dialogStyleConfig.pageNavigationPrevious, dialogStyleConfig.increaseValue, dialogStyleConfig.decreaseValue, dialogStyleConfig.valueRange, dialogStyleConfig.nextOption, dialogStyleConfig.previousOption, dialogStyleConfig.currentValue, dialogStyleConfig.editValue, dialogStyleConfig.setText, dialogStyleConfig.close, dialogStyleConfig.toggleValue};
        return Arrays.hashCode(objectArray);
    }

    private static /* synthetic */ boolean jvmdowngrader$equals$equals(DialogStyleConfig dialogStyleConfig, Object object) {
        if (dialogStyleConfig == object) {
            return true;
        }
        if (object != null && object instanceof DialogStyleConfig) {
            DialogStyleConfig dialogStyleConfig2 = (DialogStyleConfig)object;
            if (Objects.equals(dialogStyleConfig.pageNavigationTitle, dialogStyleConfig2.pageNavigationTitle) && Objects.equals(dialogStyleConfig.pageNavigationNext, dialogStyleConfig2.pageNavigationNext) && Objects.equals(dialogStyleConfig.pageNavigationPrevious, dialogStyleConfig2.pageNavigationPrevious) && Objects.equals(dialogStyleConfig.increaseValue, dialogStyleConfig2.increaseValue) && Objects.equals(dialogStyleConfig.decreaseValue, dialogStyleConfig2.decreaseValue) && Objects.equals(dialogStyleConfig.valueRange, dialogStyleConfig2.valueRange) && Objects.equals(dialogStyleConfig.nextOption, dialogStyleConfig2.nextOption) && Objects.equals(dialogStyleConfig.previousOption, dialogStyleConfig2.previousOption) && Objects.equals(dialogStyleConfig.currentValue, dialogStyleConfig2.currentValue) && Objects.equals(dialogStyleConfig.editValue, dialogStyleConfig2.editValue) && Objects.equals(dialogStyleConfig.setText, dialogStyleConfig2.setText) && Objects.equals(dialogStyleConfig.close, dialogStyleConfig2.close) && Objects.equals(dialogStyleConfig.toggleValue, dialogStyleConfig2.toggleValue)) {
                return true;
            }
        }
        return false;
    }
}

