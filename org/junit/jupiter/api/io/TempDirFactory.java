/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.io;

import java.io.Closeable;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.AnnotatedElementContext;
import org.junit.jupiter.api.extension.ExtensionContext;

@FunctionalInterface
@API(status=API.Status.EXPERIMENTAL, since="5.10")
public interface TempDirFactory
extends Closeable {
    public Path createTempDirectory(AnnotatedElementContext var1, ExtensionContext var2) throws Exception;

    @Override
    default public void close() throws IOException {
    }

    public static class Standard
    implements TempDirFactory {
        public static final TempDirFactory INSTANCE = new Standard();
        private static final String TEMP_DIR_PREFIX = "junit";

        @Override
        public Path createTempDirectory(AnnotatedElementContext elementContext, ExtensionContext extensionContext) throws IOException {
            return Files.createTempDirectory(TEMP_DIR_PREFIX, new FileAttribute[0]);
        }
    }
}

