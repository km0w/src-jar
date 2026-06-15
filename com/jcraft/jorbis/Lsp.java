/*
 * Decompiled with CFR 0.152.
 */
package com.jcraft.jorbis;

import com.jcraft.jorbis.Lookup;

class Lsp {
    static final float M_PI = (float)Math.PI;

    Lsp() {
    }

    static void lsp_to_curve(float[] curve, int[] map2, int n, int ln, float[] lsp, int m, float amp, float ampoffset) {
        int i2;
        float wdel = (float)Math.PI / (float)ln;
        for (i2 = 0; i2 < m; ++i2) {
            lsp[i2] = Lookup.coslook(lsp[i2]);
        }
        int m2 = m / 2 * 2;
        i2 = 0;
        while (i2 < n) {
            int k = map2[i2];
            float p = 0.70710677f;
            float q = 0.70710677f;
            float w = Lookup.coslook(wdel * (float)k);
            for (int j = 0; j < m2; j += 2) {
                q *= lsp[j] - w;
                p *= lsp[j + 1] - w;
            }
            if ((m & 1) != 0) {
                q *= lsp[m - 1] - w;
                q *= q;
                p *= p * (1.0f - w * w);
            } else {
                q *= q * (1.0f + w);
                p *= p * (1.0f - w);
            }
            q = p + q;
            int hx = Float.floatToIntBits(q);
            int ix = Integer.MAX_VALUE & hx;
            int qexp = 0;
            if (ix < 2139095040 && ix != 0) {
                if (ix < 0x800000) {
                    q = (float)((double)q * 3.3554432E7);
                    hx = Float.floatToIntBits(q);
                    ix = Integer.MAX_VALUE & hx;
                    qexp = -25;
                }
                qexp += (ix >>> 23) - 126;
                hx = hx & 0x807FFFFF | 0x3F000000;
                q = Float.intBitsToFloat(hx);
            }
            q = Lookup.fromdBlook(amp * Lookup.invsqlook(q) * Lookup.invsq2explook(qexp + m) - ampoffset);
            do {
                int n2 = i2++;
                curve[n2] = curve[n2] * q;
            } while (i2 < n && map2[i2] == k);
        }
    }
}

