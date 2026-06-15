/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.text;

import com.ibm.icu.text.Normalizer;
import com.ibm.icu.text.Normalizer2;
import com.ibm.icu.text.UnicodeSet;
import java.io.IOException;

public class FilteredNormalizer2
extends Normalizer2 {
    private Normalizer2 norm2;
    private UnicodeSet set;

    public FilteredNormalizer2(Normalizer2 n2, UnicodeSet filterSet) {
        this.norm2 = n2;
        this.set = filterSet;
    }

    public StringBuilder normalize(CharSequence src, StringBuilder dest) {
        if (dest == src) {
            throw new IllegalArgumentException();
        }
        dest.setLength(0);
        this.normalize(src, dest, UnicodeSet.SpanCondition.SIMPLE);
        return dest;
    }

    public Appendable normalize(CharSequence src, Appendable dest) {
        if (dest == src) {
            throw new IllegalArgumentException();
        }
        return this.normalize(src, dest, UnicodeSet.SpanCondition.SIMPLE);
    }

    public StringBuilder normalizeSecondAndAppend(StringBuilder first2, CharSequence second2) {
        return this.normalizeSecondAndAppend(first2, second2, true);
    }

    public StringBuilder append(StringBuilder first2, CharSequence second2) {
        return this.normalizeSecondAndAppend(first2, second2, false);
    }

    public String getDecomposition(int c2) {
        return this.set.contains(c2) ? this.norm2.getDecomposition(c2) : null;
    }

    public String getRawDecomposition(int c2) {
        return this.set.contains(c2) ? this.norm2.getRawDecomposition(c2) : null;
    }

    public int composePair(int a2, int b2) {
        return this.set.contains(a2) && this.set.contains(b2) ? this.norm2.composePair(a2, b2) : -1;
    }

    public int getCombiningClass(int c2) {
        return this.set.contains(c2) ? this.norm2.getCombiningClass(c2) : 0;
    }

    public boolean isNormalized(CharSequence s) {
        UnicodeSet.SpanCondition spanCondition = UnicodeSet.SpanCondition.SIMPLE;
        int prevSpanLimit = 0;
        while (prevSpanLimit < s.length()) {
            int spanLimit = this.set.span(s, prevSpanLimit, spanCondition);
            if (spanCondition == UnicodeSet.SpanCondition.NOT_CONTAINED) {
                spanCondition = UnicodeSet.SpanCondition.SIMPLE;
            } else {
                if (!this.norm2.isNormalized(s.subSequence(prevSpanLimit, spanLimit))) {
                    return false;
                }
                spanCondition = UnicodeSet.SpanCondition.NOT_CONTAINED;
            }
            prevSpanLimit = spanLimit;
        }
        return true;
    }

    public Normalizer.QuickCheckResult quickCheck(CharSequence s) {
        Normalizer.QuickCheckResult result2 = Normalizer.YES;
        UnicodeSet.SpanCondition spanCondition = UnicodeSet.SpanCondition.SIMPLE;
        int prevSpanLimit = 0;
        while (prevSpanLimit < s.length()) {
            int spanLimit = this.set.span(s, prevSpanLimit, spanCondition);
            if (spanCondition == UnicodeSet.SpanCondition.NOT_CONTAINED) {
                spanCondition = UnicodeSet.SpanCondition.SIMPLE;
            } else {
                Normalizer.QuickCheckResult qcResult = this.norm2.quickCheck(s.subSequence(prevSpanLimit, spanLimit));
                if (qcResult == Normalizer.NO) {
                    return qcResult;
                }
                if (qcResult == Normalizer.MAYBE) {
                    result2 = qcResult;
                }
                spanCondition = UnicodeSet.SpanCondition.NOT_CONTAINED;
            }
            prevSpanLimit = spanLimit;
        }
        return result2;
    }

    public int spanQuickCheckYes(CharSequence s) {
        UnicodeSet.SpanCondition spanCondition = UnicodeSet.SpanCondition.SIMPLE;
        int prevSpanLimit = 0;
        while (prevSpanLimit < s.length()) {
            int spanLimit = this.set.span(s, prevSpanLimit, spanCondition);
            if (spanCondition == UnicodeSet.SpanCondition.NOT_CONTAINED) {
                spanCondition = UnicodeSet.SpanCondition.SIMPLE;
            } else {
                int yesLimit = prevSpanLimit + this.norm2.spanQuickCheckYes(s.subSequence(prevSpanLimit, spanLimit));
                if (yesLimit < spanLimit) {
                    return yesLimit;
                }
                spanCondition = UnicodeSet.SpanCondition.NOT_CONTAINED;
            }
            prevSpanLimit = spanLimit;
        }
        return s.length();
    }

    public boolean hasBoundaryBefore(int c2) {
        return !this.set.contains(c2) || this.norm2.hasBoundaryBefore(c2);
    }

    public boolean hasBoundaryAfter(int c2) {
        return !this.set.contains(c2) || this.norm2.hasBoundaryAfter(c2);
    }

    public boolean isInert(int c2) {
        return !this.set.contains(c2) || this.norm2.isInert(c2);
    }

    private Appendable normalize(CharSequence src, Appendable dest, UnicodeSet.SpanCondition spanCondition) {
        StringBuilder tempDest = new StringBuilder();
        try {
            int prevSpanLimit = 0;
            while (prevSpanLimit < src.length()) {
                int spanLimit = this.set.span(src, prevSpanLimit, spanCondition);
                int spanLength = spanLimit - prevSpanLimit;
                if (spanCondition == UnicodeSet.SpanCondition.NOT_CONTAINED) {
                    if (spanLength != 0) {
                        dest.append(src, prevSpanLimit, spanLimit);
                    }
                    spanCondition = UnicodeSet.SpanCondition.SIMPLE;
                } else {
                    if (spanLength != 0) {
                        dest.append(this.norm2.normalize(src.subSequence(prevSpanLimit, spanLimit), tempDest));
                    }
                    spanCondition = UnicodeSet.SpanCondition.NOT_CONTAINED;
                }
                prevSpanLimit = spanLimit;
            }
        }
        catch (IOException e2) {
            throw new RuntimeException(e2);
        }
        return dest;
    }

    private StringBuilder normalizeSecondAndAppend(StringBuilder first2, CharSequence second2, boolean doNormalize) {
        if (first2 == second2) {
            throw new IllegalArgumentException();
        }
        if (first2.length() == 0) {
            if (doNormalize) {
                return this.normalize(second2, first2);
            }
            return first2.append(second2);
        }
        int prefixLimit = this.set.span(second2, 0, UnicodeSet.SpanCondition.SIMPLE);
        if (prefixLimit != 0) {
            CharSequence prefix = second2.subSequence(0, prefixLimit);
            int suffixStart = this.set.spanBack(first2, Integer.MAX_VALUE, UnicodeSet.SpanCondition.SIMPLE);
            if (suffixStart == 0) {
                if (doNormalize) {
                    this.norm2.normalizeSecondAndAppend(first2, prefix);
                } else {
                    this.norm2.append(first2, prefix);
                }
            } else {
                StringBuilder middle = new StringBuilder(first2.subSequence(suffixStart, first2.length()));
                if (doNormalize) {
                    this.norm2.normalizeSecondAndAppend(middle, prefix);
                } else {
                    this.norm2.append(middle, prefix);
                }
                first2.delete(suffixStart, Integer.MAX_VALUE).append((CharSequence)middle);
            }
        }
        if (prefixLimit < second2.length()) {
            CharSequence rest = second2.subSequence(prefixLimit, second2.length());
            if (doNormalize) {
                this.normalize(rest, first2, UnicodeSet.SpanCondition.NOT_CONTAINED);
            } else {
                first2.append(rest);
            }
        }
        return first2;
    }
}

