/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.io.File;
import java.time.LocalDateTime;
import java.util.Iterator;
import javax.swing.AbstractButton;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileFilter;
import javax.swing.text.JTextComponent;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import net.ccbluex.avocado.Avocado;
import net.ccbluex.avocado.file.FileManager;
import net.ccbluex.avocado.utils.client.MinecraftInstance;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.Sys;

@Metadata(mv={2, 0, 0}, k=1, xi=48, d1={"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\f\u0010\b\u001a\u00020\u0005*\u00020\tH\u0003J\b\u0010\n\u001a\u00020\u0007H\u0007J\"\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007J \u0010\u0011\u001a\u00020\u0005*\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0007H\u0007J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0007H\u0007JG\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u000e\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001d2\u001d\u0010\u001e\u001a\u0019\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00100\u001f\u00a2\u0006\u0002\b\"H\u0083\b\u00a2\u0006\u0002\u0010#J-\u0010$\u001a\u0004\u0018\u00010\u00182\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a\"\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\u001dH\u0007\u00a2\u0006\u0002\u0010&J-\u0010'\u001a\u0004\u0018\u00010\u00182\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001a\"\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\u001dH\u0007\u00a2\u0006\u0002\u0010&\u00a8\u0006("}, d2={"Lnet/ccbluex/avocado/utils/io/MiscUtils;", "Lnet/ccbluex/avocado/utils/client/MinecraftInstance;", "<init>", "()V", "copy", "", "content", "", "adjustTextAreaSize", "Ljavax/swing/JTextArea;", "generateCrashInfo", "showMessageDialog", "title", "message", "", "messageType", "", "showErrorPopup", "", "titlePrefix", "extraContent", "showURL", "url", "fileChooserAction", "Ljava/io/File;", "fileFilers", "", "Ljavax/swing/filechooser/FileFilter;", "isAcceptAllFileFilterUsed", "", "action", "Lkotlin/Function2;", "Ljavax/swing/JFileChooser;", "Ljavax/swing/JFrame;", "Lkotlin/ExtensionFunctionType;", "([Ljavax/swing/filechooser/FileFilter;ZLkotlin/jvm/functions/Function2;)Ljava/io/File;", "openFileChooser", "acceptAll", "([Ljavax/swing/filechooser/FileFilter;Z)Ljava/io/File;", "saveFileChooser", "Avocado"})
@SourceDebugExtension(value={"SMAP\nMiscUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MiscUtils.kt\nnet/ccbluex/avocado/utils/io/MiscUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,201:1\n138#1,7:207\n146#1,10:216\n156#1:229\n138#1,7:230\n146#1,10:239\n156#1:252\n1#2:202\n1#2:226\n1#2:249\n13409#3,2:203\n12574#3,2:205\n13409#3,2:214\n12574#3,2:227\n13409#3,2:237\n12574#3,2:250\n*S KotlinDebug\n*F\n+ 1 MiscUtils.kt\nnet/ccbluex/avocado/utils/io/MiscUtils\n*L\n163#1:207,7\n163#1:216,10\n163#1:229\n169#1:230,7\n169#1:239,10\n169#1:252\n163#1:226\n169#1:249\n144#1:203,2\n155#1:205,2\n163#1:214,2\n163#1:227,2\n169#1:237,2\n169#1:250,2\n*E\n"})
public final class MiscUtils
implements MinecraftInstance {
    @NotNull
    public static final MiscUtils INSTANCE = new MiscUtils();

    private MiscUtils() {
    }

    @JvmStatic
    public static final void copy(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringSelection selection = new StringSelection(content);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
    }

    @JvmStatic
    private static final void adjustTextAreaSize(JTextArea $this$adjustTextAreaSize) {
        Comparable comparable;
        FontMetrics fontMetrics = $this$adjustTextAreaSize.getFontMetrics($this$adjustTextAreaSize.getFont());
        String string = $this$adjustTextAreaSize.getText();
        Intrinsics.checkNotNullExpressionValue(string, "getText(...)");
        Sequence<String> lineSequence = StringsKt.lineSequence(string);
        int lines = SequencesKt.count(lineSequence);
        Iterator<String> iterator2 = lineSequence.iterator();
        if (!iterator2.hasNext()) {
            comparable = null;
        } else {
            String it = iterator2.next();
            boolean bl = false;
            Comparable comparable2 = Integer.valueOf(fontMetrics.stringWidth(it));
            while (iterator2.hasNext()) {
                String it2 = iterator2.next();
                $i$a$-maxOfOrNull-MiscUtils$adjustTextAreaSize$maxLineWidth$1 = false;
                Comparable comparable3 = Integer.valueOf(fontMetrics.stringWidth(it2));
                if (comparable2.compareTo(comparable3) >= 0) continue;
                comparable2 = comparable3;
            }
            comparable = comparable2;
        }
        Integer n = (Integer)comparable;
        int maxLineWidth = n != null ? n : 0;
        int columns = maxLineWidth / fontMetrics.charWidth('m');
        $this$adjustTextAreaSize.setRows(lines + 1);
        $this$adjustTextAreaSize.setColumns(columns + 1);
    }

    @JvmStatic
    @NotNull
    public static final String generateCrashInfo() {
        Object base = StringsKt.trimIndent("\n            --- Game crash info ---\n            Client: Avocado " + Avocado.INSTANCE.getClientVersionText() + " (" + Avocado.INSTANCE.getClientCommit() + ")\n            Time: " + LocalDateTime.now() + "\n            OS: " + System.getProperty("os.name") + " (Version: " + System.getProperty("os.version") + ", Arch: " + System.getProperty("os.arch") + ")\n            Java: " + System.getProperty("java.version") + " (Vendor: " + System.getProperty("java.vendor") + ")\n        ");
        if (INSTANCE.getMc().getCurrentServerData() != null) {
            ServerData serverData = INSTANCE.getMc().getCurrentServerData();
            base = (String)base + StringsKt.trimIndent("\n                Server address: " + serverData.serverIP + "\n                Server version: " + serverData.gameVersion + "\n            ");
        }
        return (String)base + "\n";
    }

    @JvmStatic
    public static final void showMessageDialog(@NotNull String title, @NotNull Object message, int messageType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        JOptionPane.showMessageDialog(null, message, title, messageType);
    }

    public static /* synthetic */ void showMessageDialog$default(String string, Object object, int n, int n2, Object object2) {
        if ((n2 & 4) != 0) {
            n = 0;
        }
        MiscUtils.showMessageDialog(string, object, n);
    }

    @JvmStatic
    public static final void showErrorPopup(@NotNull Throwable $this$showErrorPopup, @NotNull String titlePrefix, @NotNull String extraContent) {
        JPanel jPanel;
        Intrinsics.checkNotNullParameter($this$showErrorPopup, "<this>");
        Intrinsics.checkNotNullParameter(titlePrefix, "titlePrefix");
        Intrinsics.checkNotNullParameter(extraContent, "extraContent");
        if (INSTANCE.getMc().isFullScreen()) {
            INSTANCE.getMc().toggleFullscreen();
        }
        String exceptionType = $this$showErrorPopup.getClass().getSimpleName();
        String title = titlePrefix + exceptionType;
        String content = extraContent + "--- Stacktrace ---\n" + ExceptionsKt.stackTraceToString($this$showErrorPopup);
        JTextArea jTextArea = new JTextArea(content);
        JComponent $this$showErrorPopup_u24lambda_u241 = jTextArea;
        boolean bl = false;
        ((JTextComponent)$this$showErrorPopup_u24lambda_u241).setEditable(false);
        ((JTextArea)$this$showErrorPopup_u24lambda_u241).setLineWrap(true);
        ((JTextArea)$this$showErrorPopup_u24lambda_u241).setWrapStyleWord(true);
        ((JTextArea)$this$showErrorPopup_u24lambda_u241).setFont(new Font("Consolas", 0, 12));
        MiscUtils.adjustTextAreaSize((JTextArea)$this$showErrorPopup_u24lambda_u241);
        JTextArea textArea = jTextArea;
        JComponent $this$showErrorPopup_u24lambda_u242 = $this$showErrorPopup_u24lambda_u241 = new JScrollPane(textArea);
        boolean bl2 = false;
        $this$showErrorPopup_u24lambda_u242.setPreferredSize(new Dimension(800, 600));
        JComponent scrollPane = $this$showErrorPopup_u24lambda_u241;
        JComponent $this$showErrorPopup_u24lambda_u244 = $this$showErrorPopup_u24lambda_u242 = new JButton("Copy Text");
        boolean bl3 = false;
        ((AbstractButton)$this$showErrorPopup_u24lambda_u244).addActionListener(arg_0 -> MiscUtils.showErrorPopup$lambda$4$lambda$3(content, arg_0));
        JComponent copyButton = $this$showErrorPopup_u24lambda_u242;
        JComponent $this$showErrorPopup_u24lambda_u246 = $this$showErrorPopup_u24lambda_u244 = new JButton("Open GitHub Issue");
        boolean bl4 = false;
        ((AbstractButton)$this$showErrorPopup_u24lambda_u246).addActionListener(arg_0 -> MiscUtils.showErrorPopup$lambda$6$lambda$5(exceptionType, arg_0));
        JComponent openIssueButton = $this$showErrorPopup_u24lambda_u244;
        JComponent $this$showErrorPopup_u24lambda_u247 = $this$showErrorPopup_u24lambda_u246 = new JPanel();
        boolean bl5 = false;
        $this$showErrorPopup_u24lambda_u247.add(copyButton);
        $this$showErrorPopup_u24lambda_u247.add(openIssueButton);
        JComponent buttonPanel = $this$showErrorPopup_u24lambda_u246;
        JPanel $this$showErrorPopup_u24lambda_u248 = jPanel = new JPanel();
        boolean bl6 = false;
        $this$showErrorPopup_u24lambda_u248.setLayout(new BoxLayout($this$showErrorPopup_u24lambda_u248, 1));
        $this$showErrorPopup_u24lambda_u248.add(scrollPane);
        $this$showErrorPopup_u24lambda_u248.add(buttonPanel);
        JPanel mainPanel = jPanel;
        MiscUtils.showMessageDialog$default(title, mainPanel, 0, 4, null);
    }

    public static /* synthetic */ void showErrorPopup$default(Throwable throwable, String string, String object, int n, Object object2) {
        if ((n & 1) != 0) {
            string = "Exception occurred: ";
        }
        if ((n & 2) != 0) {
            object = LocalDateTime.now() + "\n";
        }
        MiscUtils.showErrorPopup(throwable, string, (String)object);
    }

    @JvmStatic
    public static final void showURL(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Sys.openURL(url);
        }
        catch (Exception e2) {
            MiscUtils.showErrorPopup$default(e2, null, null, 3, null);
        }
    }

    @JvmStatic
    private static final File fileChooserAction(FileFilter[] fileFilers, boolean isAcceptAllFileFilterUsed, Function2<? super JFileChooser, ? super JFrame, Integer> action) {
        File file;
        boolean $i$f$fileChooserAction = false;
        if (INSTANCE.getMc().isFullScreen()) {
            INSTANCE.getMc().toggleFullscreen();
        }
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(FileManager.INSTANCE.getDir());
        fileChooser.setFileSelectionMode(0);
        fileChooser.setAcceptAllFileFilterUsed(isAcceptAllFileFilterUsed || fileFilers.length == 0);
        FileFilter[] $this$forEach$iv = fileFilers;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int j = 0; j < n; ++j) {
            FileFilter element$iv;
            FileFilter p0 = element$iv = $this$forEach$iv[j];
            boolean $i$f$fileChooserAction$stub_for_inlining = false;
            boolean bl = false;
            fileChooser.addChoosableFileFilter(p0);
        }
        JFrame frame = new JFrame();
        frame.setVisible(true);
        frame.toFront();
        frame.setVisible(false);
        int actionResult = ((Number)action.invoke(fileChooser, frame)).intValue();
        frame.dispose();
        if (actionResult == 0) {
            boolean bl;
            File file2;
            block5: {
                File f = file2 = fileChooser.getSelectedFile();
                boolean bl2 = false;
                FileFilter[] $this$any$iv = fileFilers;
                boolean $i$f$any = false;
                int n2 = $this$any$iv.length;
                for (int j = 0; j < n2; ++j) {
                    FileFilter element$iv;
                    FileFilter it = element$iv = $this$any$iv[j];
                    boolean bl3 = false;
                    if (!it.accept(f)) continue;
                    bl = true;
                    break block5;
                }
                bl = false;
            }
            file = bl ? file2 : null;
        } else {
            file = null;
        }
        return file;
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    @Nullable
    public static final File openFileChooser(@NotNull FileFilter[] fileFilers, boolean acceptAll) {
        File file;
        void p1;
        Intrinsics.checkNotNullParameter(fileFilers, "fileFilers");
        boolean $i$f$fileChooserAction = false;
        if (INSTANCE.getMc().isFullScreen()) {
            INSTANCE.getMc().toggleFullscreen();
        }
        JFileChooser fileChooser$iv = new JFileChooser();
        fileChooser$iv.setCurrentDirectory(FileManager.INSTANCE.getDir());
        fileChooser$iv.setFileSelectionMode(0);
        fileChooser$iv.setAcceptAllFileFilterUsed(acceptAll || fileFilers.length == 0);
        FileFilter[] $this$forEach$iv$iv = fileFilers;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv$iv.length;
        for (int j = 0; j < n; ++j) {
            FileFilter element$iv$iv;
            FileFilter p0$iv = element$iv$iv = $this$forEach$iv$iv[j];
            boolean $i$f$fileChooserAction$stub_for_inlining = false;
            boolean bl = false;
            fileChooser$iv.addChoosableFileFilter(p0$iv);
        }
        JFrame frame$iv = new JFrame();
        frame$iv.setVisible(true);
        frame$iv.toFront();
        frame$iv.setVisible(false);
        Component component = frame$iv;
        JFileChooser p0 = fileChooser$iv;
        boolean $i$f$openFileChooser$stub_for_inlining$11 = false;
        boolean bl = false;
        int actionResult$iv = p0.showOpenDialog((Component)p1);
        frame$iv.dispose();
        if (actionResult$iv == 0) {
            boolean bl2;
            File file2;
            block5: {
                File f$iv = file2 = fileChooser$iv.getSelectedFile();
                boolean bl3 = false;
                FileFilter[] $this$any$iv$iv = fileFilers;
                boolean $i$f$any = false;
                int n2 = $this$any$iv$iv.length;
                for (int j = 0; j < n2; ++j) {
                    FileFilter element$iv$iv;
                    FileFilter it$iv = element$iv$iv = $this$any$iv$iv[j];
                    boolean bl4 = false;
                    if (!it$iv.accept(f$iv)) continue;
                    bl2 = true;
                    break block5;
                }
                bl2 = false;
            }
            file = bl2 ? file2 : null;
        } else {
            file = null;
        }
        return file;
    }

    public static /* synthetic */ File openFileChooser$default(FileFilter[] fileFilterArray, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        return MiscUtils.openFileChooser(fileFilterArray, bl);
    }

    /*
     * WARNING - void declaration
     */
    @JvmStatic
    @Nullable
    public static final File saveFileChooser(@NotNull FileFilter[] fileFilers, boolean acceptAll) {
        File file;
        void p1;
        Intrinsics.checkNotNullParameter(fileFilers, "fileFilers");
        boolean $i$f$fileChooserAction = false;
        if (INSTANCE.getMc().isFullScreen()) {
            INSTANCE.getMc().toggleFullscreen();
        }
        JFileChooser fileChooser$iv = new JFileChooser();
        fileChooser$iv.setCurrentDirectory(FileManager.INSTANCE.getDir());
        fileChooser$iv.setFileSelectionMode(0);
        fileChooser$iv.setAcceptAllFileFilterUsed(acceptAll || fileFilers.length == 0);
        FileFilter[] $this$forEach$iv$iv = fileFilers;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv$iv.length;
        for (int j = 0; j < n; ++j) {
            FileFilter element$iv$iv;
            FileFilter p0$iv = element$iv$iv = $this$forEach$iv$iv[j];
            boolean $i$f$fileChooserAction$stub_for_inlining = false;
            boolean bl = false;
            fileChooser$iv.addChoosableFileFilter(p0$iv);
        }
        JFrame frame$iv = new JFrame();
        frame$iv.setVisible(true);
        frame$iv.toFront();
        frame$iv.setVisible(false);
        Component component = frame$iv;
        JFileChooser p0 = fileChooser$iv;
        boolean $i$f$saveFileChooser$stub_for_inlining$12 = false;
        boolean bl = false;
        int actionResult$iv = p0.showSaveDialog((Component)p1);
        frame$iv.dispose();
        if (actionResult$iv == 0) {
            boolean bl2;
            File file2;
            block5: {
                File f$iv = file2 = fileChooser$iv.getSelectedFile();
                boolean bl3 = false;
                FileFilter[] $this$any$iv$iv = fileFilers;
                boolean $i$f$any = false;
                int n2 = $this$any$iv$iv.length;
                for (int j = 0; j < n2; ++j) {
                    FileFilter element$iv$iv;
                    FileFilter it$iv = element$iv$iv = $this$any$iv$iv[j];
                    boolean bl4 = false;
                    if (!it$iv.accept(f$iv)) continue;
                    bl2 = true;
                    break block5;
                }
                bl2 = false;
            }
            file = bl2 ? file2 : null;
        } else {
            file = null;
        }
        return file;
    }

    public static /* synthetic */ File saveFileChooser$default(FileFilter[] fileFilterArray, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = true;
        }
        return MiscUtils.saveFileChooser(fileFilterArray, bl);
    }

    @Override
    @NotNull
    public Minecraft getMc() {
        return MinecraftInstance.DefaultImpls.getMc(this);
    }

    private static final void showErrorPopup$lambda$4$lambda$3(String $content, ActionEvent it) {
        MiscUtils.copy($content);
        JOptionPane.showMessageDialog(null, "Text copied to clipboard!", "Info", 1);
    }

    private static final void showErrorPopup$lambda$6$lambda$5(String $exceptionType, ActionEvent it) {
        MiscUtils.showURL("https://github.com/AvocadoClient/issues/new?template=bug_report.yml&title=%5BBUG%5D+Game+crashed+" + $exceptionType);
    }
}

