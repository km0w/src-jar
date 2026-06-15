/*
 * Decompiled with CFR 0.152.
 */
package net.ccbluex.avocado.utils.io;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={2, 0, 0}, k=2, xi=48, d1={"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006\u001a\u0018\u0010\b\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00060\t2\u0006\u0010\n\u001a\u00020\u0006\u00a8\u0006\u000b"}, d2={"entrySequence", "Lkotlin/sequences/Sequence;", "Ljava/util/zip/ZipEntry;", "Ljava/util/zip/ZipInputStream;", "extractZipTo", "", "Ljava/io/File;", "outputFolder", "zipFilesTo", "", "outputZipFile", "Avocado"})
@SourceDebugExtension(value={"SMAP\nZipExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipExtensions.kt\nnet/ccbluex/avocado/utils/io/ZipExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,51:1\n1#2:52\n1317#3,2:53\n1863#4,2:55\n*S KotlinDebug\n*F\n+ 1 ZipExtensions.kt\nnet/ccbluex/avocado/utils/io/ZipExtensionsKt\n*L\n19#1:53,2\n38#1:55,2\n*E\n"})
public final class ZipExtensionsKt {
    private static final Sequence<ZipEntry> entrySequence(ZipInputStream $this$entrySequence) {
        return SequencesKt.generateSequence(() -> ZipExtensionsKt.entrySequence$lambda$0($this$entrySequence));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final void extractZipTo(@NotNull File $this$extractZipTo, @NotNull File outputFolder) {
        Intrinsics.checkNotNullParameter($this$extractZipTo, "<this>");
        Intrinsics.checkNotNullParameter(outputFolder, "outputFolder");
        if (!$this$extractZipTo.isFile()) {
            boolean $i$a$-require-ZipExtensionsKt$extractZipTo$32 = false;
            String $i$a$-require-ZipExtensionsKt$extractZipTo$32 = "You can only extract from a file.";
            throw new IllegalArgumentException($i$a$-require-ZipExtensionsKt$extractZipTo$32.toString());
        }
        if (!outputFolder.isDirectory()) {
            boolean $i$a$-require-ZipExtensionsKt$extractZipTo$42 = false;
            String $i$a$-require-ZipExtensionsKt$extractZipTo$42 = "You can only extract zip to a directory.";
            throw new IllegalArgumentException($i$a$-require-ZipExtensionsKt$extractZipTo$42.toString());
        }
        Object object = outputFolder;
        File $this$extractZipTo_u24lambda_u243 = object;
        boolean bl = false;
        if (!$this$extractZipTo_u24lambda_u243.exists()) {
            $this$extractZipTo_u24lambda_u243.mkdirs();
        }
        object = new FileInputStream($this$extractZipTo);
        int n = 8192;
        object = new ZipInputStream(object instanceof BufferedInputStream ? (BufferedInputStream)object : new BufferedInputStream((InputStream)object, n));
        Throwable throwable = null;
        try {
            ZipInputStream zis = (ZipInputStream)object;
            boolean bl2 = false;
            Sequence<ZipEntry> $this$forEach$iv = ZipExtensionsKt.entrySequence(zis);
            boolean $i$f$forEach = false;
            Iterator<ZipEntry> iterator2 = $this$forEach$iv.iterator();
            while (iterator2.hasNext()) {
                ZipEntry element$iv;
                ZipEntry entry = element$iv = iterator2.next();
                boolean bl3 = false;
                File newFile = new File(outputFolder, entry.getName());
                String string = newFile.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(string, "getCanonicalPath(...)");
                String string2 = outputFolder.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(string2, "getCanonicalPath(...)");
                if (!StringsKt.startsWith$default(string, string2, false, 2, null)) {
                    throw new SecurityException("Illegal Zip Entry\uff1a" + entry.getName());
                }
                if (entry.isDirectory()) {
                    newFile.mkdirs();
                    continue;
                }
                newFile.getParentFile().mkdirs();
                Closeable closeable = new FileOutputStream(newFile);
                Throwable throwable2 = null;
                try {
                    FileOutputStream it = (FileOutputStream)closeable;
                    boolean bl4 = false;
                    ByteStreamsKt.copyTo$default(zis, it, 0, 2, null);
                    Unit unit = Unit.INSTANCE;
                }
                catch (Throwable throwable3) {
                    throwable2 = throwable3;
                    throw throwable3;
                }
                finally {
                    CloseableKt.closeFinally(closeable, throwable2);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable4) {
            throwable = throwable4;
            throw throwable4;
        }
        finally {
            CloseableKt.closeFinally((Closeable)object, throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static final void zipFilesTo(@NotNull Collection<? extends File> $this$zipFilesTo, @NotNull File outputZipFile) {
        Intrinsics.checkNotNullParameter($this$zipFilesTo, "<this>");
        Intrinsics.checkNotNullParameter(outputZipFile, "outputZipFile");
        Closeable closeable = new FileOutputStream(outputZipFile);
        int n = 8192;
        closeable = new ZipOutputStream(closeable instanceof BufferedOutputStream ? (BufferedOutputStream)closeable : new BufferedOutputStream((OutputStream)closeable, n));
        Throwable throwable = null;
        try {
            ZipOutputStream zipOut = (ZipOutputStream)closeable;
            boolean bl = false;
            Iterable $this$forEach$iv = $this$zipFilesTo;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                File file = (File)element$iv;
                boolean bl2 = false;
                if (!file.exists()) continue;
                ZipEntry zipEntry = new ZipEntry(file.getName());
                zipOut.putNextEntry(zipEntry);
                Closeable closeable2 = new FileInputStream(file);
                Throwable throwable2 = null;
                try {
                    FileInputStream input = (FileInputStream)closeable2;
                    boolean bl3 = false;
                    long l = ByteStreamsKt.copyTo$default(input, zipOut, 0, 2, null);
                }
                catch (Throwable throwable3) {
                    throwable2 = throwable3;
                    throw throwable3;
                }
                finally {
                    CloseableKt.closeFinally(closeable2, throwable2);
                }
                zipOut.closeEntry();
            }
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable4) {
            throwable = throwable4;
            throw throwable4;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
    }

    private static final ZipEntry entrySequence$lambda$0(ZipInputStream $this_entrySequence) {
        return $this_entrySequence.getNextEntry();
    }
}

