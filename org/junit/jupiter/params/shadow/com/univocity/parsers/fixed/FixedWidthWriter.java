/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.fixed;

import java.io.File;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.charset.Charset;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.AbstractWriter;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.TextWritingException;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.FieldAlignment;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.FixedWidthFormat;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.FixedWidthWriterSettings;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.Lookup;

public class FixedWidthWriter
extends AbstractWriter<FixedWidthWriterSettings> {
    private int[] fieldLengths;
    private FieldAlignment[] fieldAlignments;
    private char[] fieldPaddings;
    private char padding;
    private char defaultPadding;
    private int length;
    private FieldAlignment alignment;
    private Lookup[] lookaheadFormats;
    private Lookup[] lookbehindFormats;
    private char[] lookupChars;
    private Lookup lookbehindFormat;
    private int[] rootLengths;
    private FieldAlignment[] rootAlignments;
    private boolean[] ignore;
    private boolean[] rootIgnore;
    private int ignoreCount;
    private char[] rootPaddings;
    private boolean defaultHeaderPadding;
    private FieldAlignment defaultHeaderAlignment;

    public FixedWidthWriter(FixedWidthWriterSettings settings2) {
        this((Writer)null, settings2);
    }

    public FixedWidthWriter(Writer writer, FixedWidthWriterSettings settings2) {
        super(writer, settings2);
    }

    public FixedWidthWriter(File file, FixedWidthWriterSettings settings2) {
        super(file, settings2);
    }

    public FixedWidthWriter(File file, String encoding, FixedWidthWriterSettings settings2) {
        super(file, encoding, settings2);
    }

    public FixedWidthWriter(File file, Charset encoding, FixedWidthWriterSettings settings2) {
        super(file, encoding, settings2);
    }

    public FixedWidthWriter(OutputStream output, FixedWidthWriterSettings settings2) {
        super(output, settings2);
    }

    public FixedWidthWriter(OutputStream output, String encoding, FixedWidthWriterSettings settings2) {
        super(output, encoding, settings2);
    }

    public FixedWidthWriter(OutputStream output, Charset encoding, FixedWidthWriterSettings settings2) {
        super(output, encoding, settings2);
    }

    @Override
    protected final void initialize(FixedWidthWriterSettings settings2) {
        FixedWidthFormat format = (FixedWidthFormat)settings2.getFormat();
        this.defaultPadding = this.padding = format.getPadding();
        this.fieldLengths = settings2.getAllLengths();
        this.fieldAlignments = settings2.getFieldAlignments();
        this.fieldPaddings = settings2.getFieldPaddings();
        this.ignore = settings2.getFieldsToIgnore();
        if (this.ignore != null) {
            for (int i2 = 0; i2 < this.ignore.length; ++i2) {
                if (!this.ignore[i2]) continue;
                ++this.ignoreCount;
            }
        }
        this.lookaheadFormats = settings2.getLookaheadFormats();
        this.lookbehindFormats = settings2.getLookbehindFormats();
        this.defaultHeaderPadding = settings2.getUseDefaultPaddingForHeaders();
        this.defaultHeaderAlignment = settings2.getDefaultAlignmentForHeaders();
        super.enableNewlineAfterRecord(settings2.getWriteLineSeparatorAfterRecord());
        if (this.lookaheadFormats != null || this.lookbehindFormats != null) {
            this.lookupChars = new char[Lookup.calculateMaxLookupLength(this.lookaheadFormats, this.lookbehindFormats)];
            this.rootLengths = this.fieldLengths;
            this.rootAlignments = this.fieldAlignments;
            this.rootPaddings = this.fieldPaddings;
            this.rootIgnore = this.ignore;
        } else {
            this.lookupChars = null;
            this.rootLengths = null;
            this.rootAlignments = null;
            this.rootPaddings = null;
            this.rootIgnore = null;
        }
    }

    @Override
    protected void processRow(Object[] row) {
        int i2;
        if (row.length > 0 && this.lookaheadFormats != null || this.lookbehindFormats != null) {
            int i3;
            int len;
            int dstBegin = 0;
            for (i3 = 0; i3 < row.length && dstBegin < this.lookupChars.length; dstBegin += len, ++i3) {
                String value = String.valueOf(row[i3]);
                len = value.length();
                if (dstBegin + len > this.lookupChars.length) {
                    len = this.lookupChars.length - dstBegin;
                }
                value.getChars(0, len, this.lookupChars, dstBegin);
            }
            for (i3 = this.lookupChars.length - 1; i3 > dstBegin; --i3) {
                this.lookupChars[i3] = '\u0000';
            }
            boolean matched = false;
            if (this.lookaheadFormats != null) {
                for (i2 = 0; i2 < this.lookaheadFormats.length; ++i2) {
                    if (!this.lookaheadFormats[i2].matches(this.lookupChars)) continue;
                    this.fieldLengths = this.lookaheadFormats[i2].lengths;
                    this.fieldAlignments = this.lookaheadFormats[i2].alignments;
                    this.fieldPaddings = this.lookaheadFormats[i2].paddings;
                    this.ignore = this.lookaheadFormats[i2].ignore;
                    matched = true;
                    break;
                }
                if (this.lookbehindFormats != null && matched) {
                    this.lookbehindFormat = null;
                    for (i2 = 0; i2 < this.lookbehindFormats.length; ++i2) {
                        if (!this.lookbehindFormats[i2].matches(this.lookupChars)) continue;
                        this.lookbehindFormat = this.lookbehindFormats[i2];
                        break;
                    }
                }
            } else {
                for (i2 = 0; i2 < this.lookbehindFormats.length; ++i2) {
                    if (!this.lookbehindFormats[i2].matches(this.lookupChars)) continue;
                    this.lookbehindFormat = this.lookbehindFormats[i2];
                    matched = true;
                    this.fieldLengths = this.rootLengths;
                    this.fieldAlignments = this.rootAlignments;
                    this.fieldPaddings = this.rootPaddings;
                    this.ignore = this.rootIgnore;
                    break;
                }
            }
            if (!matched) {
                if (this.lookbehindFormat == null) {
                    if (this.rootLengths == null) {
                        throw new TextWritingException("Cannot write with the given configuration. No default field lengths defined and no lookahead/lookbehind value match '" + new String(this.lookupChars) + '\'', this.getRecordCount(), row);
                    }
                    this.fieldLengths = this.rootLengths;
                    this.fieldAlignments = this.rootAlignments;
                    this.fieldPaddings = this.rootPaddings;
                    this.ignore = this.rootIgnore;
                } else {
                    this.fieldLengths = this.lookbehindFormat.lengths;
                    this.fieldAlignments = this.lookbehindFormat.alignments;
                    this.fieldPaddings = this.lookbehindFormat.paddings;
                    this.ignore = this.lookbehindFormat.ignore;
                }
            }
        }
        if (this.expandRows) {
            row = this.expand(row, this.fieldLengths.length - this.ignoreCount, null);
        }
        int lastIndex = this.fieldLengths.length < row.length ? this.fieldLengths.length : row.length;
        int off = 0;
        for (i2 = 0; i2 < lastIndex + off; ++i2) {
            this.length = this.fieldLengths[i2];
            if (this.ignore[i2]) {
                ++off;
                this.appender.fill(' ', this.length);
                continue;
            }
            this.alignment = this.fieldAlignments[i2];
            this.padding = this.fieldPaddings[i2];
            if (this.writingHeaders) {
                if (this.defaultHeaderPadding) {
                    this.padding = this.defaultPadding;
                }
                if (this.defaultHeaderAlignment != null) {
                    this.alignment = this.defaultHeaderAlignment;
                }
            }
            String nextElement = this.getStringValue(row[i2 - off]);
            boolean allowTrim = this.allowTrim(i2);
            this.processElement(nextElement, allowTrim);
            this.appendValueToRow();
        }
    }

    private void append(String element, boolean allowTrim) {
        int start = 0;
        if (allowTrim && this.ignoreLeading) {
            start = FixedWidthWriter.skipLeadingWhitespace(this.whitespaceRangeStart, element);
        }
        int padCount = this.alignment.calculatePadding(this.length, element.length() - start);
        this.length -= padCount;
        this.appender.fill(this.padding, padCount);
        if (allowTrim && this.ignoreTrailing) {
            int i2 = start;
            while (i2 < element.length() && this.length > 0) {
                while (i2 < element.length() && this.length-- > 0) {
                    char nextChar = element.charAt(i2);
                    this.appender.appendIgnoringWhitespace(nextChar);
                    ++i2;
                }
                if (this.length == -1 && this.appender.whitespaceCount() > 0) {
                    for (int j = i2; j < element.length(); ++j) {
                        if (element.charAt(j) <= ' ') continue;
                        this.appender.resetWhitespaceCount();
                        break;
                    }
                    if (this.appender.whitespaceCount() > 0) {
                        this.length = 0;
                    }
                }
                this.length += this.appender.whitespaceCount();
                this.appendValueToRow();
            }
        } else {
            for (int i3 = start; i3 < element.length() && this.length-- > 0; ++i3) {
                char nextChar = element.charAt(i3);
                this.appender.append(nextChar);
            }
        }
    }

    private void processElement(String element, boolean allowTrim) {
        if (element != null) {
            this.append(element, allowTrim);
        }
        this.appender.fill(this.padding, this.length);
    }
}

