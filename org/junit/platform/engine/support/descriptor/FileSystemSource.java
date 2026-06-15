/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.descriptor;

import java.io.File;
import org.apiguardian.api.API;
import org.junit.platform.engine.support.descriptor.UriSource;

@API(status=API.Status.STABLE, since="1.0")
public interface FileSystemSource
extends UriSource {
    public File getFile();
}

