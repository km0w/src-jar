/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.fixed;

import org.junit.jupiter.params.shadow.com.univocity.parsers.common.AbstractParser;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContext;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.ParsingContextWrapper;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.TextParsingException;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.input.EOFException;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.input.LookaheadCharInputReader;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.record.Record;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.FieldAlignment;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.FixedWidthFormat;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.FixedWidthParserSettings;
import org.junit.jupiter.params.shadow.com.univocity.parsers.fixed.Lookup;

public class FixedWidthParser
extends AbstractParser<FixedWidthParserSettings> {
    private int[] lengths;
    private int[] rootLengths;
    private boolean[] ignore;
    private boolean[] rootIgnore;
    private FieldAlignment[] alignments;
    private FieldAlignment[] rootAlignments;
    private char[] paddings;
    private char[] rootPaddings;
    private Boolean[] keepPaddingFlags;
    private Boolean[] rootKeepPaddingFlags;
    private final Lookup[] lookaheadFormats;
    private final Lookup[] lookbehindFormats;
    private Lookup lookupFormat;
    private Lookup lookbehindFormat;
    private int maxLookupLength;
    private final boolean skipToNewLine;
    private final boolean recordEndsOnNewLine;
    private final boolean skipEmptyLines;
    private final boolean keepPadding;
    private boolean useDefaultPadding;
    private final char defaultPadding;
    private char padding;
    private FieldAlignment alignment;
    private final char newLine;
    private int length;
    private boolean initializeLookaheadInput = false;
    private LookaheadCharInputReader lookaheadInput;
    private final char wildcard;

    public FixedWidthParser(FixedWidthParserSettings settings2) {
        super(settings2);
        this.skipToNewLine = settings2.getSkipTrailingCharsUntilNewline();
        this.recordEndsOnNewLine = settings2.getRecordEndsOnNewline();
        this.skipEmptyLines = settings2.getSkipEmptyLines();
        this.lengths = settings2.getAllLengths();
        this.alignments = settings2.getFieldAlignments();
        this.paddings = settings2.getFieldPaddings();
        this.ignore = settings2.getFieldsToIgnore();
        this.keepPaddingFlags = settings2.getKeepPaddingFlags();
        this.keepPadding = settings2.getKeepPadding();
        this.lookaheadFormats = settings2.getLookaheadFormats();
        this.lookbehindFormats = settings2.getLookbehindFormats();
        this.wildcard = ((FixedWidthFormat)settings2.getFormat()).getLookupWildcard();
        if (this.lookaheadFormats != null || this.lookbehindFormats != null) {
            this.initializeLookaheadInput = true;
            this.rootLengths = this.lengths;
            this.rootAlignments = this.alignments;
            this.rootPaddings = this.paddings;
            this.rootIgnore = this.ignore;
            this.rootKeepPaddingFlags = this.keepPaddingFlags;
            this.maxLookupLength = Lookup.calculateMaxLookupLength(this.lookaheadFormats, this.lookbehindFormats);
        }
        FixedWidthFormat format = (FixedWidthFormat)settings2.getFormat();
        this.defaultPadding = this.padding = format.getPadding();
        this.newLine = format.getNormalizedNewline();
        this.useDefaultPadding = settings2.getUseDefaultPaddingForHeaders() && settings2.isHeaderExtractionEnabled();
    }

    @Override
    protected ParsingContext createParsingContext() {
        ParsingContext context = super.createParsingContext();
        if (this.lookaheadFormats != null || this.lookbehindFormats != null) {
            return new ParsingContextWrapper(context){

                @Override
                public String[] headers() {
                    return FixedWidthParser.this.lookupFormat != null ? NormalizedString.toArray(((FixedWidthParser)FixedWidthParser.this).lookupFormat.fieldNames) : super.headers();
                }

                @Override
                public Record toRecord(String[] row) {
                    if (FixedWidthParser.this.lookupFormat != null) {
                        if (((FixedWidthParser)FixedWidthParser.this).lookupFormat.context == null) {
                            FixedWidthParser.this.lookupFormat.initializeLookupContext((ParsingContext)this.context, ((FixedWidthParser)FixedWidthParser.this).lookupFormat.fieldNames);
                        }
                        return ((FixedWidthParser)FixedWidthParser.this).lookupFormat.context.toRecord(row);
                    }
                    return super.toRecord(row);
                }
            };
        }
        return context;
    }

    @Override
    protected void parseRecord() {
        int i2;
        if (this.ch == this.newLine && this.skipEmptyLines) {
            return;
        }
        boolean matched = false;
        if (this.lookaheadFormats != null || this.lookbehindFormats != null) {
            if (this.initializeLookaheadInput) {
                this.initializeLookaheadInput = false;
                this.lookaheadInput = new LookaheadCharInputReader(this.input, this.newLine, this.whitespaceRangeStart);
                this.input = this.lookaheadInput;
            }
            this.lookaheadInput.lookahead(this.maxLookupLength);
            if (this.lookaheadFormats != null) {
                for (i2 = 0; i2 < this.lookaheadFormats.length; ++i2) {
                    if (!this.lookaheadInput.matches(this.ch, this.lookaheadFormats[i2].value, this.wildcard)) continue;
                    this.lengths = this.lookaheadFormats[i2].lengths;
                    this.alignments = this.lookaheadFormats[i2].alignments;
                    this.paddings = this.lookaheadFormats[i2].paddings;
                    this.ignore = this.lookaheadFormats[i2].ignore;
                    this.keepPaddingFlags = this.lookaheadFormats[i2].keepPaddingFlags;
                    this.lookupFormat = this.lookaheadFormats[i2];
                    matched = true;
                    break;
                }
                if (this.lookbehindFormats != null && matched) {
                    this.lookbehindFormat = null;
                    for (i2 = 0; i2 < this.lookbehindFormats.length; ++i2) {
                        if (!this.lookaheadInput.matches(this.ch, this.lookbehindFormats[i2].value, this.wildcard)) continue;
                        this.lookbehindFormat = this.lookbehindFormats[i2];
                        break;
                    }
                }
            } else {
                for (i2 = 0; i2 < this.lookbehindFormats.length; ++i2) {
                    if (!this.lookaheadInput.matches(this.ch, this.lookbehindFormats[i2].value, this.wildcard)) continue;
                    this.lookbehindFormat = this.lookbehindFormats[i2];
                    matched = true;
                    this.lengths = this.rootLengths;
                    this.ignore = this.rootIgnore;
                    this.keepPaddingFlags = this.rootKeepPaddingFlags;
                    break;
                }
            }
            if (!matched) {
                if (this.lookbehindFormat == null) {
                    if (this.rootLengths == null) {
                        throw new TextParsingException(this.context, "Cannot process input with the given configuration. No default field lengths defined and no lookahead/lookbehind value match '" + this.lookaheadInput.getLookahead(this.ch) + '\'');
                    }
                    this.lengths = this.rootLengths;
                    this.alignments = this.rootAlignments;
                    this.paddings = this.rootPaddings;
                    this.ignore = this.rootIgnore;
                    this.keepPaddingFlags = this.rootKeepPaddingFlags;
                    this.lookupFormat = null;
                } else {
                    this.lengths = this.lookbehindFormat.lengths;
                    this.alignments = this.lookbehindFormat.alignments;
                    this.paddings = this.lookbehindFormat.paddings;
                    this.ignore = this.lookbehindFormat.ignore;
                    this.keepPaddingFlags = this.lookbehindFormat.keepPaddingFlags;
                    this.lookupFormat = this.lookbehindFormat;
                }
            }
        }
        for (i2 = 0; i2 < this.lengths.length; ++i2) {
            boolean lastFieldOfRecord;
            boolean ignorePadding = this.keepPaddingFlags[i2] == null ? !this.keepPadding : this.keepPaddingFlags[i2] == false;
            this.length = this.lengths[i2];
            if (this.paddings != null) {
                char c2 = this.padding = this.useDefaultPadding ? this.defaultPadding : this.paddings[i2];
            }
            if (this.alignments != null) {
                this.alignment = this.alignments[i2];
            }
            boolean bl = lastFieldOfRecord = i2 + 1 >= this.lengths.length;
            if (ignorePadding) {
                this.skipPadding(lastFieldOfRecord);
            }
            if (this.ignoreLeadingWhitespace) {
                this.skipWhitespace(lastFieldOfRecord, ignorePadding);
            }
            if (this.recordEndsOnNewLine) {
                this.readValueUntilNewLine(ignorePadding);
                if (this.ch == this.newLine) {
                    this.output.valueParsed();
                    this.useDefaultPadding = false;
                    return;
                }
            } else if (this.length > 0) {
                this.readValue(ignorePadding);
                if (!lastFieldOfRecord) {
                    this.ch = this.input.nextChar();
                }
            }
            if (this.ignore[i2]) {
                this.output.appender.reset();
                continue;
            }
            this.output.valueParsed();
        }
        if (this.skipToNewLine) {
            this.skipToNewLine();
        }
        this.useDefaultPadding = false;
    }

    private void skipToNewLine() {
        try {
            while (this.ch != this.newLine) {
                this.ch = this.input.nextChar();
            }
        }
        catch (EOFException eOFException) {
            // empty catch block
        }
    }

    private void skipPadding(boolean lastFieldOfRecord) {
        while (this.ch == this.padding && this.length-- > 0) {
            if (lastFieldOfRecord && this.length <= 0) continue;
            this.ch = this.input.nextChar();
        }
    }

    private void skipWhitespace(boolean lastFieldOfRecord, boolean ignorePadding) {
        while ((this.ch <= ' ' && this.whitespaceRangeStart < this.ch || this.ch == this.padding) && (ignorePadding || this.ch != this.padding) && this.length-- > 0) {
            if (lastFieldOfRecord && this.length <= 0) continue;
            this.ch = this.input.nextChar();
        }
    }

    private void readValueUntilNewLine(boolean ignorePadding) {
        if (this.ignoreTrailingWhitespace) {
            if (this.alignment == FieldAlignment.RIGHT) {
                while (this.length-- > 0 && this.ch != this.newLine) {
                    this.output.appender.appendIgnoringWhitespace(this.ch);
                    this.ch = this.input.nextChar();
                }
            } else if (ignorePadding) {
                while (this.length-- > 0 && this.ch != this.newLine) {
                    this.output.appender.appendIgnoringWhitespaceAndPadding(this.ch, this.padding);
                    this.ch = this.input.nextChar();
                }
            } else {
                while (this.length-- > 0 && this.ch != this.newLine) {
                    this.output.appender.append(this.ch);
                    this.ch = this.input.nextChar();
                }
            }
        } else if (this.alignment == FieldAlignment.RIGHT) {
            while (this.length-- > 0 && this.ch != this.newLine) {
                this.output.appender.append(this.ch);
                this.ch = this.input.nextChar();
            }
        } else if (ignorePadding) {
            while (this.length-- > 0 && this.ch != this.newLine) {
                this.output.appender.appendIgnoringPadding(this.ch, this.padding);
                this.ch = this.input.nextChar();
            }
        } else {
            while (this.length-- > 0 && this.ch != this.newLine) {
                this.output.appender.append(this.ch);
                this.ch = this.input.nextChar();
            }
        }
    }

    private void readValue(boolean ignorePadding) {
        --this.length;
        if (this.ignoreTrailingWhitespace) {
            if (this.alignment == FieldAlignment.RIGHT) {
                this.output.appender.appendIgnoringWhitespace(this.ch);
                while (this.length-- > 0) {
                    this.ch = this.input.nextChar();
                    this.output.appender.appendIgnoringWhitespace(this.ch);
                }
            } else if (ignorePadding) {
                this.output.appender.appendIgnoringWhitespaceAndPadding(this.ch, this.padding);
                while (this.length-- > 0) {
                    this.ch = this.input.nextChar();
                    this.output.appender.appendIgnoringWhitespaceAndPadding(this.ch, this.padding);
                }
            } else {
                this.output.appender.append(this.ch);
                while (this.length-- > 0) {
                    this.ch = this.input.nextChar();
                    this.output.appender.append(this.ch);
                }
            }
        } else if (this.alignment == FieldAlignment.RIGHT) {
            this.output.appender.append(this.ch);
            while (this.length-- > 0) {
                this.ch = this.input.nextChar();
                this.output.appender.append(this.ch);
            }
        } else if (ignorePadding) {
            this.output.appender.appendIgnoringPadding(this.ch, this.padding);
            while (this.length-- > 0) {
                this.ch = this.input.nextChar();
                this.output.appender.appendIgnoringPadding(this.ch, this.padding);
            }
        } else {
            this.output.appender.append(this.ch);
            while (this.length-- > 0) {
                this.ch = this.input.nextChar();
                this.output.appender.append(this.ch);
            }
        }
    }
}

