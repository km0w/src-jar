/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.provider;

import java.lang.annotation.Annotation;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvFormat;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvParser;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvParserSettings;
import org.junit.platform.commons.util.Preconditions;

class CsvParserFactory {
    private static final String DEFAULT_DELIMITER = ",";
    private static final String LINE_SEPARATOR = "\n";
    private static final char EMPTY_CHAR = '\u0000';
    private static final boolean COMMENT_PROCESSING_FOR_CSV_FILE_SOURCE = true;

    CsvParserFactory() {
    }

    static CsvParser createParserFor(CsvSource annotation) {
        String delimiter = CsvParserFactory.selectDelimiter(annotation, annotation.delimiter(), annotation.delimiterString());
        boolean commentProcessingEnabled = !annotation.textBlock().isEmpty();
        return CsvParserFactory.createParser(delimiter, LINE_SEPARATOR, annotation.quoteCharacter(), annotation.emptyValue(), annotation.maxCharsPerColumn(), commentProcessingEnabled, annotation.useHeadersInDisplayName(), annotation.ignoreLeadingAndTrailingWhitespace());
    }

    static CsvParser createParserFor(CsvFileSource annotation) {
        String delimiter = CsvParserFactory.selectDelimiter(annotation, annotation.delimiter(), annotation.delimiterString());
        return CsvParserFactory.createParser(delimiter, annotation.lineSeparator(), annotation.quoteCharacter(), annotation.emptyValue(), annotation.maxCharsPerColumn(), true, annotation.useHeadersInDisplayName(), annotation.ignoreLeadingAndTrailingWhitespace());
    }

    private static String selectDelimiter(Annotation annotation, char delimiter, String delimiterString) {
        Preconditions.condition(delimiter == '\u0000' || delimiterString.isEmpty(), () -> "The delimiter and delimiterString attributes cannot be set simultaneously in " + annotation);
        if (delimiter != '\u0000') {
            return String.valueOf(delimiter);
        }
        if (!delimiterString.isEmpty()) {
            return delimiterString;
        }
        return DEFAULT_DELIMITER;
    }

    private static CsvParser createParser(String delimiter, String lineSeparator, char quote, String emptyValue, int maxCharsPerColumn, boolean commentProcessingEnabled, boolean headerExtractionEnabled, boolean ignoreLeadingAndTrailingWhitespace) {
        return new CsvParser(CsvParserFactory.createParserSettings(delimiter, lineSeparator, quote, emptyValue, maxCharsPerColumn, commentProcessingEnabled, headerExtractionEnabled, ignoreLeadingAndTrailingWhitespace));
    }

    private static CsvParserSettings createParserSettings(String delimiter, String lineSeparator, char quote, String emptyValue, int maxCharsPerColumn, boolean commentProcessingEnabled, boolean headerExtractionEnabled, boolean ignoreLeadingAndTrailingWhitespace) {
        CsvParserSettings settings2 = new CsvParserSettings();
        settings2.setHeaderExtractionEnabled(headerExtractionEnabled);
        ((CsvFormat)settings2.getFormat()).setDelimiter(delimiter);
        ((CsvFormat)settings2.getFormat()).setLineSeparator(lineSeparator);
        ((CsvFormat)settings2.getFormat()).setQuote(quote);
        ((CsvFormat)settings2.getFormat()).setQuoteEscape(quote);
        settings2.setEmptyValue(emptyValue);
        settings2.setCommentProcessingEnabled(commentProcessingEnabled);
        settings2.setAutoConfigurationEnabled(false);
        settings2.setIgnoreLeadingWhitespaces(ignoreLeadingAndTrailingWhitespace);
        settings2.setIgnoreTrailingWhitespaces(ignoreLeadingAndTrailingWhitespace);
        Preconditions.condition(maxCharsPerColumn > 0, () -> "maxCharsPerColumn must be a positive number: " + maxCharsPerColumn);
        settings2.setMaxCharsPerColumn(maxCharsPerColumn);
        return settings2;
    }
}

