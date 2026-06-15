/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.provider;

import java.io.StringReader;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.provider.AnnotationBasedArgumentsProvider;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvParserFactory;
import org.junit.jupiter.params.provider.CsvParsingException;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.CsvParser;
import org.junit.platform.commons.PreconditionViolationException;
import org.junit.platform.commons.util.CollectionUtils;
import org.junit.platform.commons.util.Preconditions;
import org.junit.platform.commons.util.UnrecoverableExceptions;

class CsvArgumentsProvider
extends AnnotationBasedArgumentsProvider<CsvSource> {
    private static final String LINE_SEPARATOR = "\n";
    private Set<String> nullValues;
    private CsvParser csvParser;

    CsvArgumentsProvider() {
    }

    @Override
    protected Stream<? extends Arguments> provideArguments(ExtensionContext context, CsvSource csvSource) {
        this.nullValues = CollectionUtils.toSet(csvSource.nullValues());
        this.csvParser = CsvParserFactory.createParserFor(csvSource);
        boolean textBlockDeclared = !csvSource.textBlock().isEmpty();
        Preconditions.condition(csvSource.value().length > 0 ^ textBlockDeclared, () -> "@CsvSource must be declared with either `value` or `textBlock` but not both");
        return textBlockDeclared ? this.parseTextBlock(csvSource) : this.parseValueArray(csvSource);
    }

    private Stream<Arguments> parseTextBlock(CsvSource csvSource) {
        String textBlock = csvSource.textBlock();
        boolean useHeadersInDisplayName = csvSource.useHeadersInDisplayName();
        ArrayList<Arguments> argumentsList = new ArrayList<Arguments>();
        try {
            List<String[]> csvRecords = this.csvParser.parseAll(new StringReader(textBlock));
            String[] headers2 = useHeadersInDisplayName ? CsvArgumentsProvider.getHeaders(this.csvParser) : null;
            AtomicInteger index = new AtomicInteger(0);
            for (Object[] objectArray : csvRecords) {
                index.incrementAndGet();
                Preconditions.notNull(objectArray, () -> "Record at index " + index + " contains invalid CSV: \"\"\"\n" + textBlock + "\n\"\"\"");
                argumentsList.add(CsvArgumentsProvider.processCsvRecord(objectArray, this.nullValues, useHeadersInDisplayName, headers2));
            }
        }
        catch (Throwable throwable) {
            throw CsvArgumentsProvider.handleCsvException(throwable, csvSource);
        }
        return argumentsList.stream();
    }

    private Stream<Arguments> parseValueArray(CsvSource csvSource) {
        boolean useHeadersInDisplayName = csvSource.useHeadersInDisplayName();
        ArrayList<Arguments> argumentsList = new ArrayList<Arguments>();
        try {
            String[] headers2 = null;
            AtomicInteger index = new AtomicInteger(0);
            for (String input : csvSource.value()) {
                index.incrementAndGet();
                Object[] csvRecord = this.csvParser.parseLine(input + LINE_SEPARATOR);
                if (useHeadersInDisplayName && headers2 == null) {
                    headers2 = CsvArgumentsProvider.getHeaders(this.csvParser);
                    continue;
                }
                Preconditions.notNull(csvRecord, () -> "Record at index " + index + " contains invalid CSV: \"" + input + "\"");
                argumentsList.add(CsvArgumentsProvider.processCsvRecord(csvRecord, this.nullValues, useHeadersInDisplayName, headers2));
            }
        }
        catch (Throwable throwable) {
            throw CsvArgumentsProvider.handleCsvException(throwable, csvSource);
        }
        return argumentsList.stream();
    }

    static String[] getHeaders(CsvParser csvParser) {
        return (String[])Arrays.stream(csvParser.getContext().parsedHeaders()).map(String::trim).toArray(String[]::new);
    }

    static Arguments processCsvRecord(Object[] csvRecord, Set<String> nullValues, boolean useHeadersInDisplayName, String[] headers2) {
        if (nullValues.isEmpty() && !useHeadersInDisplayName) {
            return Arguments.of(csvRecord);
        }
        Preconditions.condition(!useHeadersInDisplayName || csvRecord.length <= headers2.length, () -> String.format("The number of columns (%d) exceeds the number of supplied headers (%d) in CSV record: %s", csvRecord.length, headers2.length, Arrays.toString(csvRecord)));
        Object[] arguments = new Object[csvRecord.length];
        for (int i2 = 0; i2 < csvRecord.length; ++i2) {
            Named<Object> column = csvRecord[i2];
            if (nullValues.contains(column)) {
                column = null;
            }
            if (useHeadersInDisplayName) {
                column = Named.of(headers2[i2] + " = " + column, column);
            }
            arguments[i2] = column;
        }
        return Arguments.of(arguments);
    }

    static RuntimeException handleCsvException(Throwable throwable, Annotation annotation) {
        UnrecoverableExceptions.rethrowIfUnrecoverable(throwable);
        if (throwable instanceof PreconditionViolationException) {
            throw (PreconditionViolationException)throwable;
        }
        throw new CsvParsingException("Failed to parse CSV input configured via " + annotation, throwable);
    }
}

