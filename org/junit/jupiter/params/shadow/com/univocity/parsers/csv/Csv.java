/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.csv;

import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvFormat;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvParserSettings;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvWriterSettings;

public class Csv {
    public static CsvParserSettings parseExcel() {
        CsvParserSettings settings2 = new CsvParserSettings();
        ((CsvFormat)settings2.getFormat()).setLineSeparator("\r\n");
        ((CsvFormat)settings2.getFormat()).setComment('\u0000');
        settings2.setParseUnescapedQuotes(false);
        settings2.setSkipEmptyLines(false);
        settings2.trimValues(false);
        return settings2;
    }

    public static CsvParserSettings parseRfc4180() {
        CsvParserSettings settings2 = Csv.parseExcel();
        settings2.setNormalizeLineEndingsWithinQuotes(false);
        return settings2;
    }

    public static CsvWriterSettings writeExcel() {
        CsvWriterSettings settings2 = new CsvWriterSettings();
        ((CsvFormat)settings2.getFormat()).setLineSeparator("\r\n");
        ((CsvFormat)settings2.getFormat()).setComment('\u0000');
        settings2.setEmptyValue(null);
        settings2.setSkipEmptyLines(false);
        settings2.trimValues(false);
        return settings2;
    }

    public static CsvWriterSettings writeRfc4180() {
        CsvWriterSettings settings2 = Csv.writeExcel();
        settings2.setNormalizeLineEndingsWithinQuotes(false);
        settings2.setQuoteEscapingEnabled(true);
        return settings2;
    }
}

