/*
 * Decompiled with CFR 0.152.
 */
package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Quadric;

public class Disk
extends Quadric {
    public void draw(float innerRadius, float outerRadius, int slices, int loops) {
        if (this.normals != 100002) {
            if (this.orientation == 100020) {
                GL11.glNormal3f(0.0f, 0.0f, 1.0f);
            } else {
                GL11.glNormal3f(0.0f, 0.0f, -1.0f);
            }
        }
        float da = (float)Math.PI * 2 / (float)slices;
        float dr = (outerRadius - innerRadius) / (float)loops;
        switch (this.drawStyle) {
            case 100012: {
                float dtc = 2.0f * outerRadius;
                float r1 = innerRadius;
                for (int l = 0; l < loops; ++l) {
                    float ca;
                    float sa;
                    float a2;
                    int s;
                    float r2 = r1 + dr;
                    if (this.orientation == 100020) {
                        GL11.glBegin(8);
                        for (s = 0; s <= slices; ++s) {
                            a2 = s == slices ? 0.0f : (float)s * da;
                            sa = this.sin(a2);
                            ca = this.cos(a2);
                            this.TXTR_COORD(0.5f + sa * r2 / dtc, 0.5f + ca * r2 / dtc);
                            GL11.glVertex2f(r2 * sa, r2 * ca);
                            this.TXTR_COORD(0.5f + sa * r1 / dtc, 0.5f + ca * r1 / dtc);
                            GL11.glVertex2f(r1 * sa, r1 * ca);
                        }
                        GL11.glEnd();
                    } else {
                        GL11.glBegin(8);
                        for (s = slices; s >= 0; --s) {
                            a2 = s == slices ? 0.0f : (float)s * da;
                            sa = this.sin(a2);
                            ca = this.cos(a2);
                            this.TXTR_COORD(0.5f - sa * r2 / dtc, 0.5f + ca * r2 / dtc);
                            GL11.glVertex2f(r2 * sa, r2 * ca);
                            this.TXTR_COORD(0.5f - sa * r1 / dtc, 0.5f + ca * r1 / dtc);
                            GL11.glVertex2f(r1 * sa, r1 * ca);
                        }
                        GL11.glEnd();
                    }
                    r1 = r2;
                }
                break;
            }
            case 100011: {
                int s;
                int l;
                for (l = 0; l <= loops; ++l) {
                    float r = innerRadius + (float)l * dr;
                    GL11.glBegin(2);
                    for (s = 0; s < slices; ++s) {
                        float a3 = (float)s * da;
                        GL11.glVertex2f(r * this.sin(a3), r * this.cos(a3));
                    }
                    GL11.glEnd();
                }
                for (s = 0; s < slices; ++s) {
                    float a4 = (float)s * da;
                    float x = this.sin(a4);
                    float y = this.cos(a4);
                    GL11.glBegin(3);
                    for (l = 0; l <= loops; ++l) {
                        float r = innerRadius + (float)l * dr;
                        GL11.glVertex2f(r * x, r * y);
                    }
                    GL11.glEnd();
                }
                break;
            }
            case 100010: {
                GL11.glBegin(0);
                for (int s = 0; s < slices; ++s) {
                    float a5 = (float)s * da;
                    float x = this.sin(a5);
                    float y = this.cos(a5);
                    for (int l = 0; l <= loops; ++l) {
                        float r = innerRadius * (float)l * dr;
                        GL11.glVertex2f(r * x, r * y);
                    }
                }
                GL11.glEnd();
                break;
            }
            case 100013: {
                float y;
                float x;
                float a6;
                if ((double)innerRadius != 0.0) {
                    GL11.glBegin(2);
                    a6 = 0.0f;
                    while ((double)a6 < 6.2831854820251465) {
                        x = innerRadius * this.sin(a6);
                        y = innerRadius * this.cos(a6);
                        GL11.glVertex2f(x, y);
                        a6 += da;
                    }
                    GL11.glEnd();
                }
                GL11.glBegin(2);
                for (a6 = 0.0f; a6 < (float)Math.PI * 2; a6 += da) {
                    x = outerRadius * this.sin(a6);
                    y = outerRadius * this.cos(a6);
                    GL11.glVertex2f(x, y);
                }
                GL11.glEnd();
                break;
            }
            default: {
                return;
            }
        }
    }
}

