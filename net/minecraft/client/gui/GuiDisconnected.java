/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import com.mojang.authlib.Agent;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import com.thealtening.AltService;
import com.thealtening.api.TheAltening;
import com.thealtening.api.data.AccountData;
import java.io.IOException;
import java.net.Proxy;
import java.util.List;
import java.util.Random;
import me.liuli.elixir.account.MinecraftAccount;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.SessionUpdateEvent;
import net.ccbluex.avocado.features.special.AutoReconnect;
import net.ccbluex.avocado.features.special.ClientFixes;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.ui.client.GuiMainMenu;
import net.ccbluex.avocado.ui.client.altmanager.GuiAltManager;
import net.ccbluex.avocado.ui.client.altmanager.menus.GuiLoginProgress;
import net.ccbluex.avocado.ui.client.altmanager.menus.altgenerator.GuiTheAltening;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.ServerUtils;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiPageButtonList;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlider;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.Session;

public class GuiDisconnected
extends GuiScreen {
    private final GuiScreen parentScreen;
    private final String reason;
    private final IChatComponent message;
    private List<String> multilineMessage;
    private int messageHeight;
    private GuiButton reconnectButton;
    private GuiButton forgeBypassButton;
    private GuiSlider autoReconnectSlider;
    private int reconnectTimer;

    public GuiDisconnected(GuiScreen screen, String reasonKey, IChatComponent chatComp) {
        this.parentScreen = screen;
        this.reason = I18n.format(reasonKey, new Object[0]);
        this.message = chatComp;
    }

    @Override
    public void initGui() {
        this.buttonList.clear();
        this.multilineMessage = this.fontRendererObj.listFormattedStringToWidth(this.message.getFormattedText(), this.width - 50);
        this.messageHeight = this.multilineMessage.size() * this.fontRendererObj.FONT_HEIGHT;
        this.reconnectTimer = 0;
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT, I18n.format("gui.toMenu", new Object[0])));
        this.reconnectButton = new GuiButton(1, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 22, 98, 20, "Reconnect");
        this.buttonList.add(this.reconnectButton);
        this.drawReconnectSlider();
        this.buttonList.add(new GuiButton(3, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 44, 98, 20, GuiTheAltening.Companion.getApiKey().isEmpty() ? "Random alt" : "New TheAltening alt"));
        this.buttonList.add(new GuiButton(4, this.width / 2 + 2, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 44, 98, 20, "Random username"));
        this.forgeBypassButton = new GuiButton(5, this.width / 2 - 100, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 66, "Bypass AntiForge: " + (ClientFixes.INSTANCE.getFmlFixesEnabled() ? "On" : "Off"));
        this.buttonList.add(this.forgeBypassButton);
        this.updateSliderText();
    }

    private void drawReconnectSlider() {
        this.autoReconnectSlider = new GuiSlider(new GuiPageButtonList.GuiResponder(){

            @Override
            public void onTick(int id, float value) {
                AutoReconnect.INSTANCE.setDelay((int)value);
                GuiDisconnected.this.reconnectTimer = 0;
                GuiDisconnected.this.updateReconnectButton();
                GuiDisconnected.this.updateSliderText();
            }

            @Override
            public void func_175319_a(int id, String value) {
            }

            @Override
            public void func_175321_a(int id, boolean value) {
            }
        }, 2, this.width / 2 + 2, this.height / 2 + this.messageHeight / 2 + this.fontRendererObj.FONT_HEIGHT + 22, 98, 20, "AutoReconnect", 1000.0f, 60000.0f, AutoReconnect.INSTANCE.getDelay(), new GuiSlider.FormatHelper(){

            @Override
            public String getText(int id, String name, float value) {
                return name + ": " + (int)value + " ms";
            }
        });
        this.buttonList.add(this.autoReconnectSlider);
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0: {
                this.mc.displayGuiScreen(this.parentScreen);
                break;
            }
            case 1: {
                ServerUtils.INSTANCE.connectToLastServer();
                break;
            }
            case 3: {
                this.loginRandomAlt();
                break;
            }
            case 4: {
                RandomUtils.INSTANCE.randomAccount();
                ServerUtils.INSTANCE.connectToLastServer();
                break;
            }
            case 5: {
                ClientFixes.INSTANCE.setFmlFixesEnabled(!ClientFixes.INSTANCE.getFmlFixesEnabled());
                this.forgeBypassButton.displayString = "Bypass AntiForge: " + (ClientFixes.INSTANCE.getFmlFixesEnabled() ? "On" : "Off");
                FileManager.INSTANCE.getValuesConfig().saveConfig();
            }
        }
    }

    private void loginRandomAlt() {
        List<MinecraftAccount> accounts;
        if (!GuiTheAltening.Companion.getApiKey().isEmpty()) {
            try {
                TheAltening api = new TheAltening(GuiTheAltening.Companion.getApiKey());
                AccountData account = api.getAccountData();
                GuiAltManager.Companion.getAltService().switchService(AltService.EnumAltService.THEALTENING);
                YggdrasilUserAuthentication auth = new YggdrasilUserAuthentication(new YggdrasilAuthenticationService(Proxy.NO_PROXY, ""), Agent.MINECRAFT);
                auth.setUsername(account.getToken());
                auth.setPassword("Avocado");
                auth.logIn();
                this.mc.session = new Session(auth.getSelectedProfile().getName(), auth.getSelectedProfile().getId().toString(), auth.getAuthenticatedToken(), "microsoft");
                EventManager.INSTANCE.call(SessionUpdateEvent.INSTANCE);
                ServerUtils.INSTANCE.connectToLastServer();
                return;
            }
            catch (Throwable t) {
                ClientUtils.INSTANCE.getLOGGER().error("Failed login Altening", t);
            }
        }
        if ((accounts = FileManager.INSTANCE.getAccountsConfig().getAccounts()).isEmpty()) {
            return;
        }
        MinecraftAccount account = accounts.get(new Random().nextInt(accounts.size()));
        this.mc.displayGuiScreen(new GuiLoginProgress(account, () -> {
            this.mc.addScheduledTask(() -> {
                EventManager.INSTANCE.call(SessionUpdateEvent.INSTANCE);
                ServerUtils.INSTANCE.connectToLastServer();
            });
            return null;
        }, e2 -> {
            this.mc.addScheduledTask(() -> this.mc.displayGuiScreen(new GuiDisconnected(new GuiMultiplayer(new GuiMainMenu()), e2.getMessage(), new ChatComponentText(e2.getMessage()))));
            return null;
        }, () -> null));
    }

    @Override
    public void updateScreen() {
        if (AutoReconnect.INSTANCE.isEnabled()) {
            ++this.reconnectTimer;
            if (this.reconnectTimer > AutoReconnect.INSTANCE.getDelay() / 50) {
                ServerUtils.INSTANCE.connectToLastServer();
            }
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRendererObj, this.reason, this.width / 2, this.height / 2 - this.messageHeight / 2 - this.fontRendererObj.FONT_HEIGHT * 2, 0xAAAAAA);
        int y = this.height / 2 - this.messageHeight / 2;
        for (String line : this.multilineMessage) {
            this.drawCenteredString(this.fontRendererObj, line, this.width / 2, y, 0xFFFFFF);
            y += this.fontRendererObj.FONT_HEIGHT;
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
        if (AutoReconnect.INSTANCE.isEnabled()) {
            this.updateReconnectButton();
        }
    }

    private void updateSliderText() {
        if (this.autoReconnectSlider == null) {
            return;
        }
        this.autoReconnectSlider.displayString = !AutoReconnect.INSTANCE.isEnabled() ? "AutoReconnect: Off" : "AutoReconnect: " + Math.floor((double)AutoReconnect.INSTANCE.getDelay() / 1000.0) + "s";
    }

    private void updateReconnectButton() {
        if (this.reconnectButton == null) {
            return;
        }
        this.reconnectButton.displayString = "Reconnect" + (String)(AutoReconnect.INSTANCE.isEnabled() ? " (" + (AutoReconnect.INSTANCE.getDelay() / 1000 - this.reconnectTimer / 20) + ")" : "");
    }
}

