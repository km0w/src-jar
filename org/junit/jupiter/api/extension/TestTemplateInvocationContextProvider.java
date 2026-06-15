/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.api.extension;

import java.util.stream.Stream;
import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.Extension;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestTemplateInvocationContext;

@API(status=API.Status.STABLE, since="5.0")
public interface TestTemplateInvocationContextProvider
extends Extension {
    public boolean supportsTestTemplate(ExtensionContext var1);

    public Stream<TestTemplateInvocationContext> provideTestTemplateInvocationContexts(ExtensionContext var1);
}

