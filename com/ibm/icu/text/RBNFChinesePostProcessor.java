/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.text;

import com.ibm.icu.text.NFRuleSet;
import com.ibm.icu.text.RBNFPostProcessor;
import com.ibm.icu.text.RuleBasedNumberFormat;

final class RBNFChinesePostProcessor
implements RBNFPostProcessor {
    private boolean longForm;
    private int format;
    private static final String[] rulesetNames = new String[]{"%traditional", "%simplified", "%accounting", "%time"};

    RBNFChinesePostProcessor() {
    }

    public void init(RuleBasedNumberFormat formatter, String rules) {
    }

    public void process(StringBuffer buf, NFRuleSet ruleSet) {
        int n;
        int i2;
        String name = ruleSet.getName();
        for (i2 = 0; i2 < rulesetNames.length; ++i2) {
            if (!rulesetNames[i2].equals(name)) continue;
            this.format = i2;
            this.longForm = i2 == 1 || i2 == 3;
            break;
        }
        if (this.longForm) {
            i2 = buf.indexOf("*");
            while (i2 != -1) {
                buf.delete(i2, i2 + 1);
                i2 = buf.indexOf("*", i2);
            }
            return;
        }
        String DIAN = "\u9ede";
        String[][] markers = new String[][]{{"\u842c", "\u5104", "\u5146", "\u3007"}, {"\u4e07", "\u4ebf", "\u5146", "\u3007"}, {"\u842c", "\u5104", "\u5146", "\u96f6"}};
        String[] m = markers[this.format];
        for (int i3 = 0; i3 < m.length - 1; ++i3) {
            n = buf.indexOf(m[i3]);
            if (n == -1) continue;
            buf.insert(n + m[i3].length(), '|');
        }
        int x = buf.indexOf("\u9ede");
        if (x == -1) {
            x = buf.length();
        }
        int s = 0;
        n = -1;
        String ling = markers[this.format][3];
        block14: while (x >= 0) {
            int m2 = buf.lastIndexOf("|", x);
            int nn = buf.lastIndexOf(ling, x);
            int ns = 0;
            if (nn > m2) {
                ns = nn > 0 && buf.charAt(nn - 1) != '*' ? 2 : 1;
            }
            x = m2 - 1;
            switch (s * 3 + ns) {
                case 0: {
                    s = ns;
                    n = -1;
                    continue block14;
                }
                case 1: {
                    s = ns;
                    n = nn;
                    continue block14;
                }
                case 2: {
                    s = ns;
                    n = -1;
                    continue block14;
                }
                case 3: {
                    s = ns;
                    n = -1;
                    continue block14;
                }
                case 4: {
                    buf.delete(nn - 1, nn + ling.length());
                    s = 0;
                    n = -1;
                    continue block14;
                }
                case 5: {
                    buf.delete(n - 1, n + ling.length());
                    s = ns;
                    n = -1;
                    continue block14;
                }
                case 6: {
                    s = ns;
                    n = -1;
                    continue block14;
                }
                case 7: {
                    buf.delete(nn - 1, nn + ling.length());
                    s = 0;
                    n = -1;
                    continue block14;
                }
                case 8: {
                    s = ns;
                    n = -1;
                    continue block14;
                }
            }
            throw new IllegalStateException();
        }
        int i4 = buf.length();
        while (--i4 >= 0) {
            char c2 = buf.charAt(i4);
            if (c2 != '*' && c2 != '|') continue;
            buf.delete(i4, i4 + 1);
        }
    }
}

