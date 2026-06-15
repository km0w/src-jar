/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.extension;

import org.junit.jupiter.api.TestReporter;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.ParameterContext;
import org.junit.jupiter.api.extension.ParameterResolver;

class TestReporterParameterResolver
implements ParameterResolver {
    TestReporterParameterResolver() {
    }

    @Override
    public boolean supportsParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
        return parameterContext.getParameter().getType() == TestReporter.class;
    }

    @Override
    public TestReporter resolveParameter(ParameterContext parameterContext, ExtensionContext extensionContext) {
        return extensionContext::publishReportEntry;
    }
}

