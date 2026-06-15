/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.platform.engine.support.hierarchical;

import org.apiguardian.api.API;
import org.junit.platform.commons.util.UnrecoverableExceptions;
import org.junit.platform.engine.TestExecutionResult;
import org.opentest4j.TestAbortedException;

@Deprecated
@API(status=API.Status.DEPRECATED, since="1.2")
public class SingleTestExecutor {
    public TestExecutionResult executeSafely(Executable executable) {
        try {
            executable.execute();
            return TestExecutionResult.successful();
        }
        catch (TestAbortedException e2) {
            return TestExecutionResult.aborted(e2);
        }
        catch (Throwable t) {
            UnrecoverableExceptions.rethrowIfUnrecoverable(t);
            return TestExecutionResult.failed(t);
        }
    }

    @FunctionalInterface
    public static interface Executable {
        public void execute() throws TestAbortedException, Throwable;
    }
}

