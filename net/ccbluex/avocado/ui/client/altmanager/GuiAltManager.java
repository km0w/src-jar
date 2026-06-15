/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.ui.client.altmanager;

import com.thealtening.AltService;
import java.awt.Color;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.filechooser.FileFilter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import me.liuli.elixir.account.CrackedAccount;
import me.liuli.elixir.account.MicrosoftAccount;
import me.liuli.elixir.account.MinecraftAccount;
import me.liuli.elixir.account.MojangAccount;
import net.ccbluex.avocado.event.Event;
import net.ccbluex.avocado.event.EventManager;
import net.ccbluex.avocado.event.SessionUpdateEvent;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.lang.LanguageKt;
import net.ccbluex.avocado.ui.client.altmanager.menus.GuiLoginIntoAccount;
import net.ccbluex.avocado.ui.client.altmanager.menus.GuiSessionLogin;
import net.ccbluex.avocado.ui.client.altmanager.menus.altgenerator.GuiTheAltening;
import net.ccbluex.avocado.ui.font.AWTFontRenderer;
import net.ccbluex.avocado.ui.font.Fonts;
import net.ccbluex.avocado.ui.font.GameFontRenderer;
import net.ccbluex.avocado.utils.client.ClientUtils;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.ccbluex.avocado.utils.io.FileFilters;
import net.ccbluex.avocado.utils.io.MiscUtils;
import net.ccbluex.avocado.utils.kotlin.CollectionExtensionKt;
import net.ccbluex.avocado.utils.kotlin.RandomUtils;
import net.ccbluex.avocado.utils.kotlin.SharedScopes;
import net.ccbluex.avocado.utils.login.UserUtils;
import net.ccbluex.avocado.utils.ui.AbstractScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.Session;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.input.Keyboard;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0002)*B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0017\u001a\u00020\u0018H\u0016J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\rH\u0016J\u0018\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001bH\u0016J\b\u0010%\u001a\u00020\u0018H\u0016J \u0010&\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0016J\b\u0010(\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00060\u0014R\u00020\u0000X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;", "Lnet/ccbluex/avocado/utils/ui/AbstractScreen;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/minecraft/client/gui/GuiScreen;)V", "status", "", "getStatus", "()Ljava/lang/String;", "setStatus", "(Ljava/lang/String;)V", "loginButton", "Lnet/minecraft/client/gui/GuiButton;", "randomAltButton", "randomNameButton", "addButton", "removeButton", "copyButton", "altsList", "Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager$GuiList;", "searchField", "Lnet/minecraft/client/gui/GuiTextField;", "initGui", "", "drawScreen", "mouseX", "", "mouseY", "partialTicks", "", "actionPerformed", "button", "keyTyped", "typedChar", "", "keyCode", "handleMouseInput", "mouseClicked", "mouseButton", "updateScreen", "GuiList", "Companion", "Avocado"})
@SourceDebugExtension(value={"SMAP\nGuiAltManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiAltManager.kt\nnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 AWTFontRenderer.kt\nnet/ccbluex/avocado/ui/font/AWTFontRenderer$Companion\n*L\n1#1,502:1\n360#2,7:503\n47#3,7:510\n*S KotlinDebug\n*F\n+ 1 GuiAltManager.kt\nnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager\n*L\n65#1:503,7\n96#1:510,7\n*E\n"})
public final class GuiAltManager
extends AbstractScreen {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final GuiScreen prevGui;
    @NotNull
    private String status;
    private GuiButton loginButton;
    private GuiButton randomAltButton;
    private GuiButton randomNameButton;
    private GuiButton addButton;
    private GuiButton removeButton;
    private GuiButton copyButton;
    private GuiList altsList;
    private GuiTextField searchField;
    @NotNull
    private static final AltService altService = new AltService();
    @NotNull
    private static final Map<String, Boolean> activeGenerators = new LinkedHashMap();

    public GuiAltManager(@NotNull GuiScreen prevGui) {
        Intrinsics.checkNotNullParameter(prevGui, "prevGui");
        this.prevGui = prevGui;
        this.status = "\u00a77Idle...";
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        this.status = string;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void initGui() {
        int n;
        void $this$initGui_u24lambda_u241;
        GuiList guiList;
        block4: {
            int textFieldWidth = RangesKt.coerceAtLeast(this.width / 8, 70);
            this.searchField = new GuiTextField(2, Fonts.INSTANCE.getFontProductSans45(), this.width - textFieldWidth - 10, 10, textFieldWidth, 20);
            GuiTextField guiTextField = this.searchField;
            if (guiTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchField");
                guiTextField = null;
            }
            guiTextField.setMaxStringLength(Integer.MAX_VALUE);
            GuiList guiList2 = guiList = new GuiList(this);
            GuiAltManager guiAltManager = this;
            boolean bl = false;
            $this$initGui_u24lambda_u241.registerScrollButtons(7, 8);
            List<MinecraftAccount> $this$indexOfFirst$iv = FileManager.INSTANCE.getAccountsConfig().getAccounts();
            boolean $i$f$indexOfFirst = false;
            int index$iv = 0;
            Iterator<MinecraftAccount> iterator2 = $this$indexOfFirst$iv.iterator();
            while (iterator2.hasNext()) {
                MinecraftAccount item$iv;
                MinecraftAccount it = item$iv = iterator2.next();
                boolean bl2 = false;
                if (Intrinsics.areEqual(it.getName(), this.mc.session.getUsername())) {
                    n = index$iv;
                    break block4;
                }
                ++index$iv;
            }
            n = -1;
        }
        int mightBeTheCurrentAccount = n;
        $this$initGui_u24lambda_u241.elementClicked(mightBeTheCurrentAccount, false, 0, 0);
        $this$initGui_u24lambda_u241.scrollBy(mightBeTheCurrentAccount * $this$initGui_u24lambda_u241.getSlotHeight());
        guiAltManager.altsList = guiList;
        int startPositionY = 22;
        this.addButton = this.unaryPlus(new GuiButton(1, this.width - 80, startPositionY + 24, 70, 20, LanguageKt.translationButton("add", new Object[0])));
        this.removeButton = this.unaryPlus(new GuiButton(2, this.width - 80, startPositionY + 48, 70, 20, LanguageKt.translationButton("remove", new Object[0])));
        this.unaryPlus(new GuiButton(13, this.width - 80, startPositionY + 72, 70, 20, LanguageKt.translationButton("moveUp", new Object[0])));
        this.unaryPlus(new GuiButton(14, this.width - 80, startPositionY + 96, 70, 20, LanguageKt.translationButton("moveDown", new Object[0])));
        this.unaryPlus(new GuiButton(7, this.width - 80, startPositionY + 120, 70, 20, LanguageKt.translationButton("import", new Object[0])));
        this.unaryPlus(new GuiButton(12, this.width - 80, startPositionY + 144, 70, 20, LanguageKt.translationButton("export", new Object[0])));
        this.copyButton = this.unaryPlus(new GuiButton(8, this.width - 80, startPositionY + 168, 70, 20, LanguageKt.translationButton("altManager.copy", new Object[0])));
        this.unaryPlus(new GuiButton(0, this.width - 80, this.height - 65, 70, 20, LanguageKt.translationButton("back", new Object[0])));
        this.loginButton = this.unaryPlus(new GuiButton(3, 5, startPositionY + 24, 90, 20, LanguageKt.translationButton("altManager.login", new Object[0])));
        this.randomAltButton = this.unaryPlus(new GuiButton(4, 5, startPositionY + 48, 90, 20, LanguageKt.translationButton("altManager.randomAlt", new Object[0])));
        this.randomNameButton = this.unaryPlus(new GuiButton(5, 5, startPositionY + 72, 90, 20, LanguageKt.translationButton("altManager.randomName", new Object[0])));
        this.unaryPlus(new GuiButton(6, 5, startPositionY + 96, 90, 20, LanguageKt.translationButton("altManager.directLogin", new Object[0])));
        this.unaryPlus(new GuiButton(10, 5, startPositionY + 120, 90, 20, LanguageKt.translationButton("altManager.sessionLogin", new Object[0])));
        if (activeGenerators.getOrDefault("thealtening", true).booleanValue()) {
            this.unaryPlus(new GuiButton(9, 5, startPositionY + 144, 90, 20, LanguageKt.translationButton("altManager.theAltening", new Object[0])));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        AWTFontRenderer.Companion this_$iv = AWTFontRenderer.Companion;
        boolean $i$f$assumeNonVolatile = false;
        this_$iv.setAssumeNonVolatile(true);
        try {
            String string;
            String string2;
            boolean bl = false;
            this.drawBackground(0);
            GuiList guiList = this.altsList;
            if (guiList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("altsList");
                guiList = null;
            }
            guiList.drawScreen(mouseX, mouseY, partialTicks);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString(LanguageKt.translationMenu("altManager", new Object[0]), (float)this.width / 2.0f, 6.0f, 0xFFFFFF);
            GameFontRenderer gameFontRenderer = Fonts.INSTANCE.getFontProductSans40();
            GuiTextField guiTextField = this.searchField;
            if (guiTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchField");
                guiTextField = null;
            }
            String string3 = guiTextField.getText();
            Intrinsics.checkNotNullExpressionValue(string3, "getText(...)");
            if (((CharSequence)string3).length() == 0) {
                string2 = FileManager.INSTANCE.getAccountsConfig().getAccounts().size() + " Alts";
            } else {
                GuiList guiList2 = this.altsList;
                if (guiList2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList2 = null;
                }
                string2 = guiList2.getAccounts().size() + " Search Results";
            }
            gameFontRenderer.drawCenteredString(string2, (float)this.width / 2.0f, 18.0f, 0xFFFFFF);
            Fonts.INSTANCE.getFontProductSans40().drawCenteredString(this.status, (float)this.width / 2.0f, 32.0f, 0xFFFFFF);
            Fonts.INSTANCE.getFontProductSans40().drawStringWithShadow("\u00a77User: \u00a7a" + this.mc.getSession().getUsername(), 6.0f, 6.0f, 0xFFFFFF);
            GameFontRenderer gameFontRenderer2 = Fonts.INSTANCE.getFontProductSans40();
            if (altService.getCurrentService() == AltService.EnumAltService.THEALTENING) {
                string = "TheAltening";
            } else {
                String string4 = this.mc.getSession().getToken();
                Intrinsics.checkNotNullExpressionValue(string4, "getToken(...)");
                string = UserUtils.INSTANCE.isValidTokenOffline(string4) ? "Premium" : "Cracked";
            }
            gameFontRenderer2.drawStringWithShadow("\u00a77Type: \u00a7a" + string, 6.0f, 15.0f, 0xFFFFFF);
            GuiTextField guiTextField2 = this.searchField;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchField");
                guiTextField2 = null;
            }
            guiTextField2.drawTextBox();
            GuiTextField guiTextField3 = this.searchField;
            if (guiTextField3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchField");
                guiTextField3 = null;
            }
            String string5 = guiTextField3.getText();
            Intrinsics.checkNotNullExpressionValue(string5, "getText(...)");
            if (((CharSequence)string5).length() == 0) {
                GuiTextField guiTextField4 = this.searchField;
                if (guiTextField4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchField");
                    guiTextField4 = null;
                }
                if (!guiTextField4.isFocused()) {
                    GameFontRenderer gameFontRenderer3 = Fonts.INSTANCE.getFontProductSans45();
                    String string6 = LanguageKt.translationText("Search", new Object[0]);
                    GuiTextField guiTextField5 = this.searchField;
                    if (guiTextField5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchField");
                        guiTextField5 = null;
                    }
                    gameFontRenderer3.drawStringWithShadow(string6, (float)guiTextField5.xPosition + 4.0f, 17.0f, 0xFFFFFF);
                }
            }
        }
        finally {
            this_$iv.setAssumeNonVolatile(false);
        }
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void actionPerformed(@NotNull GuiButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        if (!button.enabled) {
            return;
        }
        switch (button.id) {
            case 0: {
                this.mc.displayGuiScreen(this.prevGui);
                break;
            }
            case 1: {
                this.mc.displayGuiScreen(new GuiLoginIntoAccount(this, false, 2, null));
                break;
            }
            case 2: {
                v0 = this.altsList;
                if (v0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v0 = null;
                }
                if (v0.getSelectedSlot() == -1) ** GOTO lbl-1000
                v1 = this.altsList;
                if (v1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v1 = null;
                }
                v2 = v1.getSelectedSlot();
                v3 = this.altsList;
                if (v3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v3 = null;
                }
                if (v2 < v3.getSize()) {
                    v4 = FileManager.INSTANCE.getAccountsConfig();
                    v5 = this.altsList;
                    if (v5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("altsList");
                        v5 = null;
                    }
                    v6 = v5.getAccounts();
                    v7 = this.altsList;
                    if (v7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("altsList");
                        v7 = null;
                    }
                    v4.removeAccount(v6.get(v7.getSelectedSlot()));
                    FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getAccountsConfig(), false, 2, null);
                    v8 = "\u00a7aThe account has been removed.";
                } else lbl-1000:
                // 2 sources

                {
                    v8 = "\u00a7cSelect an account.";
                }
                this.status = v8;
                break;
            }
            case 3: {
                v9 = this;
                v10 = this.altsList;
                if (v10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v10 = null;
                }
                v11 = v10.getSelectedAccount();
                if (v11 != null) {
                    var5_2 = v11;
                    var9_6 = v9;
                    $i$a$-let-GuiAltManager$actionPerformed$1 = false;
                    v12 = this.loginButton;
                    if (v12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                        v12 = null;
                    }
                    v12.enabled = false;
                    v13 = this.randomAltButton;
                    if (v13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("randomAltButton");
                        v13 = null;
                    }
                    v13.enabled = false;
                    v14 = this.randomNameButton;
                    if (v14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("randomNameButton");
                        v14 = null;
                    }
                    v14.enabled = false;
                    GuiAltManager.Companion.login((MinecraftAccount)it, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, actionPerformed$lambda$6$lambda$3(net.ccbluex.avocado.ui.client.altmanager.GuiAltManager ), ()Lkotlin/Unit;)((GuiAltManager)this), (Function1<Exception, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, actionPerformed$lambda$6$lambda$4(net.ccbluex.avocado.ui.client.altmanager.GuiAltManager java.lang.Exception ), (Ljava/lang/Exception;)Lkotlin/Unit;)((GuiAltManager)this), (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, actionPerformed$lambda$6$lambda$5(net.ccbluex.avocado.ui.client.altmanager.GuiAltManager ), ()Lkotlin/Unit;)((GuiAltManager)this));
                    v15 = "\u00a7aLogging in...";
                    v9 = var9_6;
                } else {
                    v15 = "\u00a7cSelect an account.";
                }
                v9.status = v15;
                break;
            }
            case 4: {
                v16 = this;
                v17 = this.altsList;
                if (v17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v17 = null;
                }
                v18 = (MinecraftAccount)CollectionsKt.randomOrNull((Collection)v17.getAccounts(), Random.Default);
                if (v18 != null) {
                    it = v18;
                    var9_7 = v16;
                    $i$a$-let-GuiAltManager$actionPerformed$2 = false;
                    v19 = this.loginButton;
                    if (v19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                        v19 = null;
                    }
                    v19.enabled = false;
                    v20 = this.randomAltButton;
                    if (v20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("randomAltButton");
                        v20 = null;
                    }
                    v20.enabled = false;
                    v21 = this.randomNameButton;
                    if (v21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("randomNameButton");
                        v21 = null;
                    }
                    v21.enabled = false;
                    GuiAltManager.Companion.login(it, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, actionPerformed$lambda$10$lambda$7(net.ccbluex.avocado.ui.client.altmanager.GuiAltManager ), ()Lkotlin/Unit;)((GuiAltManager)this), (Function1<Exception, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, actionPerformed$lambda$10$lambda$8(net.ccbluex.avocado.ui.client.altmanager.GuiAltManager java.lang.Exception ), (Ljava/lang/Exception;)Lkotlin/Unit;)((GuiAltManager)this), (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, actionPerformed$lambda$10$lambda$9(net.ccbluex.avocado.ui.client.altmanager.GuiAltManager ), ()Lkotlin/Unit;)((GuiAltManager)this));
                    v22 = "\u00a7aLogging in...";
                    v16 = var9_7;
                } else {
                    v22 = "\u00a7cYou do not have any accounts.";
                }
                v16.status = v22;
                break;
            }
            case 5: {
                this.status = "\u00a7aLogged into \u00a7f\u00a7l" + RandomUtils.randomAccount$default(RandomUtils.INSTANCE, false, 1, null).getName() + "\u00a7a.";
                GuiAltManager.altService.switchService(AltService.EnumAltService.MOJANG);
                break;
            }
            case 6: {
                this.mc.displayGuiScreen(new GuiLoginIntoAccount(this, true));
                break;
            }
            case 7: {
                var4_12 = new FileFilter[]{FileFilters.TEXT};
                v23 = MiscUtils.openFileChooser$default(var4_12, false, 2, null);
                if (v23 == null) {
                    return;
                }
                file = v23;
                FilesKt.forEachLine$default(file, null, (Function1<String, Unit>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, actionPerformed$lambda$11(java.lang.String ), (Ljava/lang/String;)Lkotlin/Unit;)(), 1, null);
                FileManager.saveConfig$default(FileManager.INSTANCE, FileManager.INSTANCE.getAccountsConfig(), false, 2, null);
                this.status = "\u00a7aThe accounts were imported successfully.";
                break;
            }
            case 12: {
                if (FileManager.INSTANCE.getAccountsConfig().getAccounts().isEmpty()) {
                    this.status = "\u00a7cYou do not have any accounts to export.";
                    return;
                }
                file = MiscUtils.saveFileChooser$default(new FileFilter[0], false, 2, null);
                if (file == null || file.isDirectory()) {
                    return;
                }
                try {
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    accounts = CollectionsKt.joinToString$default(FileManager.INSTANCE.getAccountsConfig().getAccounts(), "\n", null, null, 0, null, (Function1<MinecraftAccount, CharSequence>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, actionPerformed$lambda$12(me.liuli.elixir.account.MinecraftAccount ), (Lme/liuli/elixir/account/MinecraftAccount;)Ljava/lang/CharSequence;)(), 30, null);
                    FilesKt.writeText$default(file, accounts, null, 2, null);
                    this.status = "\u00a7aExported successfully!";
                }
                catch (Exception e) {
                    this.status = "\u00a7cUnable to export due to error: " + e.getMessage();
                }
                break;
            }
            case 8: {
                v24 = this.altsList;
                if (v24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v24 = null;
                }
                if ((currentAccount = v24.getSelectedAccount()) == null) {
                    this.status = "\u00a7cSelect an account.";
                    return;
                }
                try {
                    var4_13 = currentAccount;
                    formattedData = var4_13 instanceof MojangAccount != false ? ((MojangAccount)currentAccount).getEmail() + ":" + ((MojangAccount)currentAccount).getPassword() : (var4_13 instanceof MicrosoftAccount != false ? ((MicrosoftAccount)currentAccount).getName() + ":" + ((MicrosoftAccount)currentAccount).getSession().getToken() : currentAccount.getName());
                    MiscUtils.copy(formattedData);
                    this.status = "\u00a7aCopied account into your clipboard.";
                }
                catch (Exception any) {
                    any.printStackTrace();
                }
                break;
            }
            case 9: {
                this.mc.displayGuiScreen(new GuiTheAltening(this));
                break;
            }
            case 10: {
                this.mc.displayGuiScreen(new GuiSessionLogin(this));
                break;
            }
            case 13: {
                v25 = this.altsList;
                if (v25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v25 = null;
                }
                if ((currentAccount = v25.getSelectedAccount()) == null) {
                    this.status = "\u00a7cSelect an account.";
                    return;
                }
                v26 = this.altsList;
                if (v26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v26 = null;
                }
                if ((currentIndex = v26.getAccounts().indexOf(currentAccount)) == 0) {
                    return;
                }
                v27 = this.altsList;
                if (v27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v27 = null;
                }
                prevElement = v27.getAccounts().get(currentIndex - 1);
                prevIndex = FileManager.INSTANCE.getAccountsConfig().getAccounts().indexOf(prevElement);
                currentOriginalIndex = FileManager.INSTANCE.getAccountsConfig().getAccounts().indexOf(currentAccount);
                CollectionExtensionKt.swap(FileManager.INSTANCE.getAccountsConfig().getAccounts(), prevIndex, currentOriginalIndex);
                FileManager.INSTANCE.getAccountsConfig().saveConfig();
                v28 = this.altsList;
                if (v28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v28 = null;
                }
                var7_27 = v28;
                var8_29 = var7_27.getSelectedSlot();
                var7_27.setSelectedSlot(var8_29 + -1);
                break;
            }
            case 14: {
                v29 = this.altsList;
                if (v29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v29 = null;
                }
                if ((currentAccount = v29.getSelectedAccount()) == null) {
                    this.status = "\u00a7cSelect an account.";
                    return;
                }
                v30 = this.altsList;
                if (v30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v30 = null;
                }
                currentIndex = v30.getAccounts().indexOf(currentAccount);
                v31 = this.altsList;
                if (v31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v31 = null;
                }
                if (currentIndex == CollectionsKt.getLastIndex(v31.getAccounts())) {
                    return;
                }
                v32 = this.altsList;
                if (v32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v32 = null;
                }
                nextElement = v32.getAccounts().get(currentIndex + 1);
                nextIndex = FileManager.INSTANCE.getAccountsConfig().getAccounts().indexOf(nextElement);
                currentOriginalIndex = FileManager.INSTANCE.getAccountsConfig().getAccounts().indexOf(currentAccount);
                CollectionExtensionKt.swap(FileManager.INSTANCE.getAccountsConfig().getAccounts(), nextIndex, currentOriginalIndex);
                FileManager.INSTANCE.getAccountsConfig().saveConfig();
                v33 = this.altsList;
                if (v33 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    v33 = null;
                }
                var7_28 = v33;
                var8_30 = var7_28.getSelectedSlot();
                var7_28.setSelectedSlot(var8_30 + 1);
            }
        }
    }

    @Override
    public void keyTyped(char typedChar, int keyCode) {
        GuiTextField guiTextField = this.searchField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchField");
            guiTextField = null;
        }
        if (guiTextField.isFocused()) {
            GuiTextField guiTextField2 = this.searchField;
            if (guiTextField2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchField");
                guiTextField2 = null;
            }
            guiTextField2.textboxKeyTyped(typedChar, keyCode);
        }
        switch (keyCode) {
            case 1: {
                this.mc.displayGuiScreen(this.prevGui);
                break;
            }
            case 200: {
                GuiList guiList = this.altsList;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList = null;
                }
                GuiList guiList2 = guiList;
                guiList2.setSelectedSlot(guiList2.getSelectedSlot() - 1);
                break;
            }
            case 208: {
                GuiList guiList = this.altsList;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList = null;
                }
                GuiList guiList3 = guiList;
                guiList3.setSelectedSlot(guiList3.getSelectedSlot() + 1);
                break;
            }
            case 15: {
                GuiList guiList = this.altsList;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList = null;
                }
                GuiList guiList4 = guiList;
                guiList4.setSelectedSlot(guiList4.getSelectedSlot() + (Keyboard.isKeyDown(42) ? -1 : 1));
                break;
            }
            case 28: {
                GuiList guiList;
                GuiList guiList5 = this.altsList;
                if (guiList5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList5 = null;
                }
                if ((guiList = this.altsList) == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList = null;
                }
                guiList5.elementClicked(guiList.getSelectedSlot(), true, 0, 0);
                break;
            }
            case 209: {
                GuiList guiList = this.altsList;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList = null;
                }
                guiList.scrollBy(this.height - 100);
                break;
            }
            case 201: {
                GuiList guiList = this.altsList;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList = null;
                }
                guiList.scrollBy(-this.height + 100);
                break;
            }
            case 78: {
                GuiButton guiButton = this.addButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("addButton");
                    guiButton = null;
                }
                this.actionPerformed(guiButton);
                break;
            }
            case 12: 
            case 211: {
                GuiButton guiButton = this.removeButton;
                if (guiButton == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("removeButton");
                    guiButton = null;
                }
                this.actionPerformed(guiButton);
                break;
            }
            case 46: {
                if (Keyboard.isKeyDown(29)) {
                    GuiButton guiButton = this.copyButton;
                    if (guiButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("copyButton");
                        guiButton = null;
                    }
                    this.actionPerformed(guiButton);
                    break;
                }
                super.keyTyped(typedChar, keyCode);
                break;
            }
            default: {
                super.keyTyped(typedChar, keyCode);
            }
        }
    }

    @Override
    public void handleMouseInput() {
        super.handleMouseInput();
        GuiList guiList = this.altsList;
        if (guiList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("altsList");
            guiList = null;
        }
        guiList.handleMouseInput();
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
        GuiTextField guiTextField = this.searchField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchField");
            guiTextField = null;
        }
        guiTextField.mouseClicked(mouseX, mouseY, mouseButton);
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    public void updateScreen() {
        GuiTextField guiTextField = this.searchField;
        if (guiTextField == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchField");
            guiTextField = null;
        }
        guiTextField.updateCursorCounter();
    }

    private static final Unit actionPerformed$lambda$6$lambda$3(GuiAltManager this$0) {
        this$0.status = "\u00a7aLogged into \u00a7f\u00a7l" + this$0.mc.session.getUsername() + "\u00a7a.";
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$6$lambda$4(GuiAltManager this$0, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this$0.status = "\u00a7cLogin failed due to '" + exception.getMessage() + "'.";
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$6$lambda$5(GuiAltManager this$0) {
        GuiButton guiButton = this$0.loginButton;
        if (guiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginButton");
            guiButton = null;
        }
        guiButton.enabled = true;
        GuiButton guiButton2 = this$0.randomAltButton;
        if (guiButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("randomAltButton");
            guiButton2 = null;
        }
        guiButton2.enabled = true;
        GuiButton guiButton3 = this$0.randomNameButton;
        if (guiButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("randomNameButton");
            guiButton3 = null;
        }
        guiButton3.enabled = true;
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$10$lambda$7(GuiAltManager this$0) {
        this$0.status = "\u00a7aLogged into \u00a7f\u00a7l" + this$0.mc.session.getUsername() + "\u00a7a.";
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$10$lambda$8(GuiAltManager this$0, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this$0.status = "\u00a7cLogin failed due to '" + exception.getMessage() + "'.";
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$10$lambda$9(GuiAltManager this$0) {
        GuiButton guiButton = this$0.loginButton;
        if (guiButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginButton");
            guiButton = null;
        }
        guiButton.enabled = true;
        GuiButton guiButton2 = this$0.randomAltButton;
        if (guiButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("randomAltButton");
            guiButton2 = null;
        }
        guiButton2.enabled = true;
        GuiButton guiButton3 = this$0.randomNameButton;
        if (guiButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("randomNameButton");
            guiButton3 = null;
        }
        guiButton3.enabled = true;
        return Unit.INSTANCE;
    }

    private static final Unit actionPerformed$lambda$11(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        char[] cArray = new char[]{':'};
        List accountData = StringsKt.split$default((CharSequence)it, cArray, false, 2, 2, null);
        if (accountData.size() > 1) {
            FileManager.INSTANCE.getAccountsConfig().addMojangAccount((String)accountData.get(0), (String)accountData.get(1));
        } else if (((String)accountData.get(0)).length() < 16) {
            FileManager.INSTANCE.getAccountsConfig().addCrackedAccount((String)accountData.get(0));
        }
        return Unit.INSTANCE;
    }

    private static final CharSequence actionPerformed$lambda$12(MinecraftAccount account) {
        Intrinsics.checkNotNullParameter(account, "account");
        MinecraftAccount minecraftAccount = account;
        return minecraftAccount instanceof MojangAccount ? (CharSequence)(((MojangAccount)account).getEmail() + ":" + ((MojangAccount)account).getPassword()) : (minecraftAccount instanceof MicrosoftAccount ? (CharSequence)(((MicrosoftAccount)account).getName() + ":" + ((MicrosoftAccount)account).getSession().getToken()) : (CharSequence)account.getName());
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\f\u001a\u00020\rJB\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u00132\u0016\u0010\u0014\u001a\u0012\u0012\b\u0012\u00060\u0016j\u0002`\u0017\u0012\u0004\u0012\u00020\r0\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager$Companion;", "", "<init>", "()V", "altService", "Lcom/thealtening/AltService;", "getAltService", "()Lcom/thealtening/AltService;", "activeGenerators", "", "", "", "loadActiveGenerators", "", "login", "Lkotlinx/coroutines/Job;", "minecraftAccount", "Lme/liuli/elixir/account/MinecraftAccount;", "success", "Lkotlin/Function0;", "error", "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "done", "Avocado"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AltService getAltService() {
            return altService;
        }

        public final void loadActiveGenerators() {
            try {
                ClientUtils.INSTANCE.getLOGGER().info("invalid");
            }
            catch (Throwable throwable) {
                ClientUtils.INSTANCE.getLOGGER().error("Failed to load enabled generators.", throwable);
            }
        }

        @NotNull
        public final Job login(@NotNull MinecraftAccount minecraftAccount, @NotNull Function0<Unit> success, @NotNull Function1<? super Exception, Unit> error, @NotNull Function0<Unit> done) {
            Intrinsics.checkNotNullParameter(minecraftAccount, "minecraftAccount");
            Intrinsics.checkNotNullParameter(success, "success");
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(done, "done");
            return BuildersKt.launch$default(SharedScopes.IO, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(error, minecraftAccount, success, done, null){
                int label;
                final /* synthetic */ Function1<Exception, Unit> $error;
                final /* synthetic */ MinecraftAccount $minecraftAccount;
                final /* synthetic */ Function0<Unit> $success;
                final /* synthetic */ Function0<Unit> $done;
                {
                    this.$error = $error;
                    this.$minecraftAccount = $minecraftAccount;
                    this.$success = $success;
                    this.$done = $done;
                    super(2, $completion);
                }

                public final Object invokeSuspend(Object object) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure(object);
                            if (GuiAltManager.Companion.getAltService().getCurrentService() != AltService.EnumAltService.MOJANG) {
                                try {
                                    GuiAltManager.Companion.getAltService().switchService(AltService.EnumAltService.MOJANG);
                                }
                                catch (NoSuchFieldException e2) {
                                    this.$error.invoke(e2);
                                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to switch alt service.", (Throwable)e2);
                                }
                                catch (IllegalAccessException e3) {
                                    this.$error.invoke(e3);
                                    ClientUtils.INSTANCE.getLOGGER().error("Something went wrong while trying to switch alt service.", (Throwable)e3);
                                }
                            }
                            try {
                                this.$minecraftAccount.update();
                                MinecraftInstance.mc.session = new Session(this.$minecraftAccount.getSession().getUsername(), this.$minecraftAccount.getSession().getUuid(), this.$minecraftAccount.getSession().getToken(), "microsoft");
                                EventManager.INSTANCE.call((Event)SessionUpdateEvent.INSTANCE);
                                this.$success.invoke();
                            }
                            catch (Exception exception) {
                                this.$error.invoke(exception);
                            }
                            this.$done.invoke();
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)((Object)new /* invalid duplicate definition of identical inner class */);
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }, 3, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\fH\u0014J\b\u0010\u0018\u001a\u00020\fH\u0016J(\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0016J8\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0014J\b\u0010$\u001a\u00020\u001aH\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078F\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR&\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8F@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\b8F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006%"}, d2={"Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager$GuiList;", "Lnet/minecraft/client/gui/GuiSlot;", "prevGui", "Lnet/minecraft/client/gui/GuiScreen;", "<init>", "(Lnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager;Lnet/minecraft/client/gui/GuiScreen;)V", "accounts", "", "Lme/liuli/elixir/account/MinecraftAccount;", "getAccounts", "()Ljava/util/List;", "value", "", "selectedSlot", "getSelectedSlot", "()I", "setSelectedSlot", "(I)V", "selectedAccount", "getSelectedAccount", "()Lme/liuli/elixir/account/MinecraftAccount;", "isSelected", "", "id", "getSize", "elementClicked", "", "clickedElement", "doubleClick", "var3", "var4", "drawSlot", "x", "y", "var5", "var6", "drawBackground", "Avocado"})
    @SourceDebugExtension(value={"SMAP\nGuiAltManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuiAltManager.kt\nnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager$GuiList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,502:1\n774#2:503\n865#2,2:504\n*S KotlinDebug\n*F\n+ 1 GuiAltManager.kt\nnet/ccbluex/avocado/ui/client/altmanager/GuiAltManager$GuiList\n*L\n386#1:503\n386#1:504,2\n*E\n"})
    private final class GuiList
    extends GuiSlot {
        private int selectedSlot;

        public GuiList(GuiScreen prevGui) {
            Intrinsics.checkNotNullParameter(prevGui, "prevGui");
            super(GuiAltManager.this.mc, prevGui.width, prevGui.height, 40, prevGui.height - 40, 30);
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final List<MinecraftAccount> getAccounts() {
            void $this$filterTo$iv$iv;
            String search = null;
            GuiTextField guiTextField = GuiAltManager.this.searchField;
            if (guiTextField == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchField");
                guiTextField = null;
            }
            if ((search = guiTextField.getText()) == null || ((CharSequence)search).length() == 0) {
                return FileManager.INSTANCE.getAccountsConfig().getAccounts();
            }
            String string = search;
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String string2 = string.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(string2, "toLowerCase(...)");
            search = string2;
            Iterable $this$filter$iv = FileManager.INSTANCE.getAccountsConfig().getAccounts();
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                MinecraftAccount it = (MinecraftAccount)element$iv$iv;
                boolean bl = false;
                if (!(StringsKt.contains((CharSequence)it.getName(), search, true) || it instanceof MojangAccount && StringsKt.contains((CharSequence)((MojangAccount)it).getEmail(), search, true))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            return (List)destination$iv$iv;
        }

        public final int getSelectedSlot() {
            return this.selectedSlot >= this.getAccounts().size() ? -1 : this.selectedSlot;
        }

        public final void setSelectedSlot(int value) {
            if (this.getAccounts().isEmpty()) {
                return;
            }
            this.selectedSlot = (value + this.getAccounts().size()) % this.getAccounts().size();
        }

        @Nullable
        public final MinecraftAccount getSelectedAccount() {
            return CollectionsKt.getOrNull(this.getAccounts(), this.getSelectedSlot());
        }

        @Override
        protected boolean isSelected(int id) {
            return this.getSelectedSlot() == id;
        }

        @Override
        public int getSize() {
            return this.getAccounts().size();
        }

        /*
         * WARNING - void declaration
         */
        @Override
        public void elementClicked(int clickedElement, boolean doubleClick, int var3, int var4) {
            this.setSelectedSlot(clickedElement);
            if (doubleClick) {
                String string;
                GuiAltManager guiAltManager = GuiAltManager.this;
                GuiList guiList = GuiAltManager.this.altsList;
                if (guiList == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("altsList");
                    guiList = null;
                }
                MinecraftAccount minecraftAccount = guiList.getSelectedAccount();
                if (minecraftAccount != null) {
                    void it;
                    MinecraftAccount minecraftAccount2 = minecraftAccount;
                    GuiAltManager guiAltManager2 = GuiAltManager.this;
                    MinecraftAccount minecraftAccount3 = minecraftAccount2;
                    GuiAltManager guiAltManager3 = guiAltManager;
                    boolean bl = false;
                    GuiButton guiButton = guiAltManager2.loginButton;
                    if (guiButton == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                        guiButton = null;
                    }
                    guiButton.enabled = false;
                    GuiButton guiButton2 = guiAltManager2.randomAltButton;
                    if (guiButton2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("randomAltButton");
                        guiButton2 = null;
                    }
                    guiButton2.enabled = false;
                    GuiButton guiButton3 = guiAltManager2.randomNameButton;
                    if (guiButton3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("randomNameButton");
                        guiButton3 = null;
                    }
                    guiButton3.enabled = false;
                    Companion.login((MinecraftAccount)it, () -> GuiList.elementClicked$lambda$4$lambda$1(guiAltManager2, this), arg_0 -> GuiList.elementClicked$lambda$4$lambda$2(guiAltManager2, arg_0), () -> GuiList.elementClicked$lambda$4$lambda$3(guiAltManager2));
                    string = "\u00a7aLogging in...";
                    guiAltManager = guiAltManager3;
                } else {
                    string = "\u00a7cSelect an account.";
                }
                guiAltManager.setStatus(string);
            }
        }

        @Override
        protected void drawSlot(int id, int x, int y, int var4, int var5, int var6) {
            MinecraftAccount minecraftAccount = this.getAccounts().get(id);
            String accountName = minecraftAccount instanceof MojangAccount && ((CharSequence)((MojangAccount)minecraftAccount).getName()).length() == 0 ? ((MojangAccount)minecraftAccount).getEmail() : minecraftAccount.getName();
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString(accountName, (float)this.width / 2.0f, (float)y + 2.0f, Color.WHITE.getRGB(), true);
            Fonts.INSTANCE.getFontProductSans45().drawCenteredString(minecraftAccount instanceof CrackedAccount ? "Cracked" : (minecraftAccount instanceof MicrosoftAccount ? "Microsoft" : (minecraftAccount instanceof MojangAccount ? "Mojang" : "Something else")), (float)this.width / 2.0f, (float)y + 15.0f, minecraftAccount instanceof CrackedAccount ? Color.GRAY.getRGB() : new Color(118, 255, 95).getRGB(), true);
        }

        @Override
        protected void drawBackground() {
        }

        private static final Unit elementClicked$lambda$4$lambda$1(GuiAltManager this$0, GuiList this$1) {
            this$0.setStatus("\u00a7aLogged into \u00a7f\u00a7l" + this$1.mc.session.getUsername() + "\u00a7a.");
            return Unit.INSTANCE;
        }

        private static final Unit elementClicked$lambda$4$lambda$2(GuiAltManager this$0, Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this$0.setStatus("\u00a7cLogin failed due to '" + exception.getMessage() + "'.");
            return Unit.INSTANCE;
        }

        private static final Unit elementClicked$lambda$4$lambda$3(GuiAltManager this$0) {
            GuiButton guiButton = this$0.loginButton;
            if (guiButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loginButton");
                guiButton = null;
            }
            guiButton.enabled = true;
            GuiButton guiButton2 = this$0.randomAltButton;
            if (guiButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("randomAltButton");
                guiButton2 = null;
            }
            guiButton2.enabled = true;
            GuiButton guiButton3 = this$0.randomNameButton;
            if (guiButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("randomNameButton");
                guiButton3 = null;
            }
            guiButton3.enabled = true;
            return Unit.INSTANCE;
        }
    }
}

