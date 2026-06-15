/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.util.filetypedetector;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.util.filetypedetector.ByteTrie;
import org.apache.pdfbox.util.filetypedetector.FileType;

public final class FileTypeDetector {
    private static final ByteTrie<FileType> root = new ByteTrie();

    private FileTypeDetector() {
    }

    public static FileType detectFileType(BufferedInputStream inputStream2) throws IOException {
        if (!inputStream2.markSupported()) {
            throw new IOException("Stream must support mark/reset");
        }
        int maxByteCount = root.getMaxDepth();
        inputStream2.mark(maxByteCount);
        byte[] bytes = new byte[maxByteCount];
        int bytesRead = inputStream2.read(bytes);
        if (bytesRead == -1) {
            throw new IOException("Stream ended before file's magic number could be determined.");
        }
        inputStream2.reset();
        return root.find(bytes);
    }

    public static FileType detectFileType(byte[] fileBytes) {
        return root.find(fileBytes);
    }

    static {
        root.setDefaultValue(FileType.UNKNOWN);
        root.addPath(FileType.JPEG, new byte[][]{{-1, -40}});
        root.addPath(FileType.TIFF, "II".getBytes(StandardCharsets.ISO_8859_1), {42, 0});
        root.addPath(FileType.TIFF, "MM".getBytes(StandardCharsets.ISO_8859_1), {0, 42});
        root.addPath(FileType.PSD, new byte[][]{"8BPS".getBytes(StandardCharsets.ISO_8859_1)});
        root.addPath(FileType.PNG, new byte[][]{{-119, 80, 78, 71, 13, 10, 26, 10, 0, 0, 0, 13, 73, 72, 68, 82}});
        root.addPath(FileType.BMP, new byte[][]{"BM".getBytes(StandardCharsets.ISO_8859_1)});
        root.addPath(FileType.GIF, new byte[][]{"GIF87a".getBytes(StandardCharsets.ISO_8859_1)});
        root.addPath(FileType.GIF, new byte[][]{"GIF89a".getBytes(StandardCharsets.ISO_8859_1)});
        root.addPath(FileType.ICO, new byte[][]{{0, 0, 1, 0}});
        root.addPath(FileType.PCX, new byte[][]{{10, 0, 1}});
        root.addPath(FileType.PCX, new byte[][]{{10, 2, 1}});
        root.addPath(FileType.PCX, new byte[][]{{10, 3, 1}});
        root.addPath(FileType.PCX, new byte[][]{{10, 5, 1}});
        root.addPath(FileType.RIFF, new byte[][]{"RIFF".getBytes(StandardCharsets.ISO_8859_1)});
        root.addPath(FileType.CRW, "II".getBytes(StandardCharsets.ISO_8859_1), {26, 0, 0, 0}, "HEAPCCDR".getBytes(StandardCharsets.ISO_8859_1));
        root.addPath(FileType.CR2, "II".getBytes(StandardCharsets.ISO_8859_1), {42, 0, 16, 0, 0, 0, 67, 82});
        root.addPath(FileType.NEF, "MM".getBytes(StandardCharsets.ISO_8859_1), {0, 42, 0, 0, 0, -128, 0});
        root.addPath(FileType.ORF, "IIRO".getBytes(StandardCharsets.ISO_8859_1), {8, 0});
        root.addPath(FileType.ORF, "IIRS".getBytes(StandardCharsets.ISO_8859_1), {8, 0});
        root.addPath(FileType.RAF, new byte[][]{"FUJIFILMCCD-RAW".getBytes(StandardCharsets.ISO_8859_1)});
        root.addPath(FileType.RW2, "II".getBytes(StandardCharsets.ISO_8859_1), {85, 0});
    }
}

