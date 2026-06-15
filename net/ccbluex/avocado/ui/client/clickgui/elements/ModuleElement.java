/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.clickgui.elements;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.features.module.Module;
import net.ccbluex.avocado.features.module.modules.render.ClickGUI;
import net.ccbluex.avocado.ui.client.clickgui.elements.ButtonElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J'\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\b\u0010,\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0002\u0010-J \u0010.\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001aH\u0016J\u0006\u0010/\u001a\u000200R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u00020\t8VX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001c\"\u0004\b\"\u0010\u001eR\u001a\u0010#\u001a\u00020\u001aX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010\u001eR$\u0010&\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001a@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001e\u00a8\u00061"}, d2={"Lnet/ccbluex/avocado/ui/client/clickgui/elements/ModuleElement;", "Lnet/ccbluex/avocado/ui/client/clickgui/elements/ButtonElement;", "module", "Lnet/ccbluex/avocado/features/module/Module;", "<init>", "(Lnet/ccbluex/avocado/features/module/Module;)V", "getModule", "()Lnet/ccbluex/avocado/features/module/Module;", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "hoverText", "getHoverText", "setHoverText", "(Ljava/lang/String;)V", "showSettings", "", "getShowSettings", "()Z", "setShowSettings", "(Z)V", "disableFiltering", "getDisableFiltering", "setDisableFiltering", "supposedWidth", "", "getSupposedWidth", "()I", "setSupposedWidth", "(I)V", "value", "settingsWidth", "getSettingsWidth", "setSettingsWidth", "settingsHeight", "getSettingsHeight", "setSettingsHeight", "slowlyFade", "getSlowlyFade", "setSlowlyFade", "drawScreenAndClick", "mouseX", "mouseY", "mouseButton", "(IILjava/lang/Integer;)Z", "mouseClicked", "adjustWidth", "", "Avocado"})
public final class ModuleElement
extends ButtonElement {
    @NotNull
    private final Module module;
    @NotNull
    private String hoverText;
    private boolean showSettings;
    private boolean disableFiltering;
    private int supposedWidth;
    private int settingsWidth;
    private int settingsHeight;
    private int slowlyFade;

    public ModuleElement(@NotNull Module module) {
        Intrinsics.checkNotNullParameter(module, "module");
        super(module.getName(), null, ModuleElement::_init_$lambda$0, 2, null);
        this.module = module;
        this.hoverText = "";
    }

    @NotNull
    public final Module getModule() {
        return this.module;
    }

    @Override
    @NotNull
    public String getDisplayName() {
        return this.module.getName(ClickGUI.INSTANCE.getSpacedModules());
    }

    @Override
    @NotNull
    public String getHoverText() {
        return this.module.getDescription();
    }

    @Override
    public void setHoverText(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.hoverText = string;
    }

    public final boolean getShowSettings() {
        return this.showSettings;
    }

    public final void setShowSettings(boolean bl) {
        this.showSettings = bl;
    }

    public final boolean getDisableFiltering() {
        return this.disableFiltering;
    }

    public final void setDisableFiltering(boolean bl) {
        this.disableFiltering = bl;
    }

    public final int getSupposedWidth() {
        return this.supposedWidth;
    }

    public final void setSupposedWidth(int n) {
        this.supposedWidth = n;
    }

    public final int getSettingsWidth() {
        return this.settingsWidth;
    }

    public final void setSettingsWidth(int value) {
        if (value > this.settingsWidth || this.disableFiltering) {
            this.disableFiltering = false;
            this.settingsWidth = value;
        }
        if (value > this.supposedWidth) {
            this.supposedWidth = value;
        }
    }

    public final int getSettingsHeight() {
        return this.settingsHeight;
    }

    public final void setSettingsHeight(int n) {
        this.settingsHeight = n;
    }

    public final int getSlowlyFade() {
        return this.slowlyFade;
    }

    public final void setSlowlyFade(int value) {
        this.slowlyFade = RangesKt.coerceIn(value, 0, 255);
    }

    @Override
    public boolean drawScreenAndClick(int mouseX, int mouseY, @Nullable Integer mouseButton) {
        this.supposedWidth = 0;
        return Avocado.INSTANCE.getClickGui().getStyle().drawModuleElementAndClick(mouseX, mouseY, this, mouseButton);
    }

    @Override
    public boolean mouseClicked(int mouseX, int mouseY, int mouseButton) {
        if (!this.isHovered(mouseX, mouseY)) {
            return false;
        }
        switch (mouseButton) {
            case 0: {
                this.module.toggle();
                Avocado.INSTANCE.getClickGui().getStyle().clickSound();
                break;
            }
            case 1: {
                if (!(!((Collection)this.module.getValues()).isEmpty())) break;
                this.showSettings = !this.showSettings;
                Avocado.INSTANCE.getClickGui().getStyle().showSettingsSound();
            }
        }
        return true;
    }

    public final void adjustWidth() {
        if (this.settingsWidth - this.supposedWidth > 16) {
            this.disableFiltering = true;
            this.setSettingsWidth(this.supposedWidth);
        }
    }

    private static final Unit _init_$lambda$0() {
        return Unit.INSTANCE;
    }
}

