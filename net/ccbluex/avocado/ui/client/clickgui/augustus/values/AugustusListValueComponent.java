/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.augustus.values;

import java.awt.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.config.ListValue;
import net.ccbluex.avocado.config.Value;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AbstractAugustusValueComponent;
import net.ccbluex.avocado.ui.client.clickgui.augustus.values.AugustusUtilsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J8\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0016JH\u0010\u000f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J@\u0010\u0013\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\tH\u0016\u00a8\u0006\u0015"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AugustusListValueComponent;", "Lnet/ccbluex/avocado/ui/client/clickgui/augustus/values/AbstractAugustusValueComponent;", "Lnet/ccbluex/avocado/config/ListValue;", "value", "<init>", "(Lnet/ccbluex/avocado/config/ListValue;)V", "drawValue", "", "mouseX", "", "mouseY", "x", "y", "x2", "y2", "mouseClickMove", "clickedMouseButton", "timeSinceLastClick", "", "mouseClicked", "mouseButton", "Avocado"})
public final class AugustusListValueComponent
extends AbstractAugustusValueComponent<ListValue> {
    public AugustusListValueComponent(@NotNull ListValue value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super((Value)value);
    }

    @Override
    public float drawValue(int mouseX, int mouseY, float x, float y, float x2, float y2) {
        float listValueStartX = x + (float)this.getValueNameStringWidth();
        float totalListValueY = 0.0f;
        String[] stringArray = ((ListValue)this.getValue()).getValues();
        int n = stringArray.length;
        for (int j = 0; j < n; ++j) {
            Color stringColor;
            int index = j;
            String element = stringArray[j];
            int stringWidth = this.getFont().getStringWidth(element);
            Color color = stringColor = StringsKt.equals(element, (String)((ListValue)this.getValue()).get(), true) ? new Color(252, 186, 3) : new Color(200, 200, 200);
            if (listValueStartX + (float)stringWidth > x2 - (float)8) {
                listValueStartX = x + (float)this.getValueNameStringWidth();
                totalListValueY += (float)(this.getFont().getFontHeight() + 5);
            }
            this.getFont().drawString(element, listValueStartX, y + totalListValueY, stringColor.getRGB());
            listValueStartX += (float)stringWidth;
            if (index == ((ListValue)this.getValue()).getValues().length - 1) continue;
            this.getFont().drawString(", ", listValueStartX, y + totalListValueY, new Color(200, 200, 200).getRGB());
            listValueStartX += (float)this.getFont().getStringWidth(", ");
        }
        return totalListValueY + (float)this.getFont().getFontHeight() + (float)5;
    }

    @Override
    public float mouseClickMove(int mouseX, int mouseY, float x, float y, float x2, float y2, int clickedMouseButton, long timeSinceLastClick) {
        float listValueStartX = x + (float)this.getValueNameStringWidth();
        float totalListValueY = 0.0f;
        String[] stringArray = ((ListValue)this.getValue()).getValues();
        int n = stringArray.length;
        for (int j = 0; j < n; ++j) {
            int index = j;
            String element = stringArray[j];
            int stringWidth = this.getFont().getStringWidth(element);
            if (listValueStartX + (float)stringWidth > x2 - (float)8) {
                listValueStartX = x + (float)this.getValueNameStringWidth();
                totalListValueY += (float)(this.getFont().getFontHeight() + 5);
            }
            listValueStartX += (float)stringWidth;
            if (index == ((ListValue)this.getValue()).getValues().length - 1) continue;
            listValueStartX += (float)this.getFont().getStringWidth(", ");
        }
        return totalListValueY + (float)this.getFont().getFontHeight() + 5.0f;
    }

    @Override
    public float mouseClicked(int mouseX, int mouseY, float x, float y, float x2, float y2, int mouseButton) {
        float listValueStartX = x + (float)this.getValueNameStringWidth();
        float totalListValueY = 0.0f;
        String[] stringArray = ((ListValue)this.getValue()).getValues();
        int n = stringArray.length;
        for (int j = 0; j < n; ++j) {
            int index = j;
            String element = stringArray[j];
            int stringWidth = this.getFont().getStringWidth(element);
            if (listValueStartX + (float)stringWidth > x2 - (float)8) {
                listValueStartX = x + (float)this.getValueNameStringWidth();
                totalListValueY += (float)(this.getFont().getFontHeight() + 5);
            }
            if (AugustusUtilsKt.isHover(mouseX, mouseY, listValueStartX - (float)2, y + totalListValueY - (float)4, listValueStartX + (float)stringWidth + (float)2, y + totalListValueY + (float)this.getFont().getFontHeight()) && mouseButton == 0) {
                Value.set$default(this.getValue(), element, false, 2, null);
                return 0.0f;
            }
            listValueStartX += (float)stringWidth;
            if (index == ((ListValue)this.getValue()).getValues().length - 1) continue;
            listValueStartX += (float)this.getFont().getStringWidth(", ");
        }
        return totalListValueY + (float)this.getFont().getFontHeight() + 5.0f;
    }
}

