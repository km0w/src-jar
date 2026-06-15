/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocadoinstruction;

import com.formdev.flatlaf.themes.FlatMacLightLaf;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.Charset;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.event.HyperlinkEvent;
import kotlin.Metadata;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u00a8\u0006\u0002"}, d2={"main", "", "Avocado"})
public final class AvocadoInstructionKt {
    /*
     * WARNING - void declaration
     */
    public static final void main() {
        void $this$main_u24lambda_u242_u24lambda_u240;
        JEditorPane jEditorPane;
        FlatMacLightLaf.setup();
        JFrame frame = new JFrame("Avocado | Installation");
        frame.setDefaultCloseOperation(3);
        frame.setLayout(new BorderLayout());
        frame.setResizable(false);
        frame.setAlwaysOnTop(true);
        JEditorPane $this$main_u24lambda_u242 = jEditorPane = new JEditorPane();
        boolean bl = false;
        $this$main_u24lambda_u242.setContentType("text/html");
        Class<Avocado> clazz = Avocado.class;
        JEditorPane jEditorPane2 = $this$main_u24lambda_u242;
        boolean bl2 = false;
        InputStream inputStream2 = $this$main_u24lambda_u242_u24lambda_u240.getResourceAsStream("/instructions.html");
        Intrinsics.checkNotNull(inputStream2);
        InputStream inputStream3 = inputStream2;
        Charset charset = Charsets.UTF_8;
        Reader reader = new InputStreamReader(inputStream3, charset);
        int n = 8192;
        String string = TextStreamsKt.readText(reader instanceof BufferedReader ? (BufferedReader)reader : new BufferedReader(reader, n));
        URL uRL = $this$main_u24lambda_u242_u24lambda_u240.getClassLoader().getResource("assets");
        Intrinsics.checkNotNull(uRL);
        String string2 = uRL.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        jEditorPane2.setText(StringsKt.replace$default(string, "{assets}", string2, false, 4, null));
        $this$main_u24lambda_u242.setEditable(false);
        $this$main_u24lambda_u242.addHyperlinkListener(AvocadoInstructionKt::main$lambda$2$lambda$1);
        JEditorPane editorPane = jEditorPane;
        frame.add((Component)editorPane, "Center");
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public static /* synthetic */ void main(String[] args2) {
        AvocadoInstructionKt.main();
    }

    private static final void main$lambda$2$lambda$1(HyperlinkEvent event2) {
        if (Intrinsics.areEqual(event2.getEventType(), HyperlinkEvent.EventType.ACTIVATED)) {
            Desktop.getDesktop().browse(event2.getURL().toURI());
        }
    }
}

