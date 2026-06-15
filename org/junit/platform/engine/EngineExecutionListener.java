/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine;

import org.apiguardian.api.API;
import org.junit.platform.engine.TestDescriptor;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.reporting.ReportEntry;

@API(status=API.Status.STABLE, since="1.0")
public interface EngineExecutionListener {
    public static final EngineExecutionListener NOOP = new EngineExecutionListener(){};

    default public void dynamicTestRegistered(TestDescriptor testDescriptor) {
    }

    default public void executionSkipped(TestDescriptor testDescriptor, String reason) {
    }

    default public void executionStarted(TestDescriptor testDescriptor) {
    }

    default public void executionFinished(TestDescriptor testDescriptor, TestExecutionResult testExecutionResult) {
    }

    default public void reportingEntryPublished(TestDescriptor testDescriptor, ReportEntry entry) {
    }
}

