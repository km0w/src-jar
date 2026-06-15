/*
 * Decompiled with CFR 0.152.
 */
package org.apache.log4j.lf5;

import org.apache.log4j.lf5.LogLevel;
import org.apache.log4j.lf5.LogRecord;
import org.apache.log4j.spi.ThrowableInformation;

public class Log4JLogRecord
extends LogRecord {
    public boolean isSevereLevel() {
        boolean isSevere = false;
        if (LogLevel.ERROR.equals(this.getLevel()) || LogLevel.FATAL.equals(this.getLevel())) {
            isSevere = true;
        }
        return isSevere;
    }

    public void setThrownStackTrace(ThrowableInformation throwableInfo) {
        String[] stackTraceArray = throwableInfo.getThrowableStrRep();
        StringBuffer stackTrace = new StringBuffer();
        for (int i2 = 0; i2 < stackTraceArray.length; ++i2) {
            String nextLine = stackTraceArray[i2] + "\n";
            stackTrace.append(nextLine);
        }
        this._thrownStackTrace = stackTrace.toString();
    }
}

