/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.engine.descriptor;

import org.junit.jupiter.api.DynamicNode;
import org.junit.jupiter.api.extension.ExecutableInvoker;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.descriptor.DynamicExtensionContext;
import org.junit.jupiter.engine.descriptor.JupiterTestDescriptor;
import org.junit.jupiter.engine.execution.DefaultExecutableInvoker;
import org.junit.jupiter.engine.execution.JupiterEngineExecutionContext;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestSource;
import org.junit.platform.engine.UniqueId;
import org.junit.platform.engine.support.hierarchical.Node;

abstract class DynamicNodeTestDescriptor
extends JupiterTestDescriptor {
    private final int index;

    DynamicNodeTestDescriptor(UniqueId uniqueId, int index, DynamicNode dynamicNode, TestSource testSource, JupiterConfiguration configuration) {
        super(uniqueId, dynamicNode.getDisplayName(), testSource, configuration);
        this.index = index;
    }

    @Override
    public String getLegacyReportingName() {
        return this.getParent().map(TestDescriptor::getLegacyReportingName).orElseGet(this::getDisplayName) + "[" + this.index + "]";
    }

    @Override
    public JupiterEngineExecutionContext prepare(JupiterEngineExecutionContext context) {
        DynamicExtensionContext extensionContext = new DynamicExtensionContext(context.getExtensionContext(), context.getExecutionListener(), this, context.getConfiguration(), (ExecutableInvoker)new DefaultExecutableInvoker(context));
        return context.extend().withExtensionContext(extensionContext).build();
    }

    @Override
    public Node.SkipResult shouldBeSkipped(JupiterEngineExecutionContext context) {
        return Node.SkipResult.doNotSkip();
    }
}

