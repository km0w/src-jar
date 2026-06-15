/*
 * Decompiled with CFR 0.152.
 */
package org.lwjgl.util.glu;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Quadric;

public class Cylinder
extends Quadric {
    public void draw(float baseRadius, float topRadius, float height, int slices, int stacks2) {
        float nsign = this.orientation == 100021 ? -1.0f : 1.0f;
        float da = (float)Math.PI * 2 / (float)slices;
        float dr = (topRadius - baseRadius) / (float)stacks2;
        float dz = height / (float)stacks2;
        float nz = (baseRadius - topRadius) / height;
        if (this.drawStyle == 100010) {
            GL11.glBegin(0);
            for (int i2 = 0; i2 < slices; ++i2) {
                float x = this.cos((float)i2 * da);
                float y = this.sin((float)i2 * da);
                this.normal3f(x * nsign, y * nsign, nz * nsign);
                float z = 0.0f;
                float r = baseRadius;
                for (int j = 0; j <= stacks2; ++j) {
                    GL11.glVertex3f(x * r, y * r, z);
                    z += dz;
                    r += dr;
                }
            }
            GL11.glEnd();
        } else if (this.drawStyle == 100011 || this.drawStyle == 100013) {
            float y;
            float x;
            int i3;
            if (this.drawStyle == 100011) {
                float z = 0.0f;
                float r = baseRadius;
                for (int j = 0; j <= stacks2; ++j) {
                    GL11.glBegin(2);
                    for (i3 = 0; i3 < slices; ++i3) {
                        x = this.cos((float)i3 * da);
                        y = this.sin((float)i3 * da);
                        this.normal3f(x * nsign, y * nsign, nz * nsign);
                        GL11.glVertex3f(x * r, y * r, z);
                    }
                    GL11.glEnd();
                    z += dz;
                    r += dr;
                }
            } else if ((double)baseRadius != 0.0) {
                GL11.glBegin(2);
                for (i3 = 0; i3 < slices; ++i3) {
                    x = this.cos((float)i3 * da);
                    y = this.sin((float)i3 * da);
                    this.normal3f(x * nsign, y * nsign, nz * nsign);
                    GL11.glVertex3f(x * baseRadius, y * baseRadius, 0.0f);
                }
                GL11.glEnd();
                GL11.glBegin(2);
                for (i3 = 0; i3 < slices; ++i3) {
                    x = this.cos((float)i3 * da);
                    y = this.sin((float)i3 * da);
                    this.normal3f(x * nsign, y * nsign, nz * nsign);
                    GL11.glVertex3f(x * topRadius, y * topRadius, height);
                }
                GL11.glEnd();
            }
            GL11.glBegin(1);
            for (i3 = 0; i3 < slices; ++i3) {
                x = this.cos((float)i3 * da);
                y = this.sin((float)i3 * da);
                this.normal3f(x * nsign, y * nsign, nz * nsign);
                GL11.glVertex3f(x * baseRadius, y * baseRadius, 0.0f);
                GL11.glVertex3f(x * topRadius, y * topRadius, height);
            }
            GL11.glEnd();
        } else if (this.drawStyle == 100012) {
            float ds = 1.0f / (float)slices;
            float dt = 1.0f / (float)stacks2;
            float t = 0.0f;
            float z = 0.0f;
            float r = baseRadius;
            for (int j = 0; j < stacks2; ++j) {
                float s = 0.0f;
                GL11.glBegin(8);
                for (int i4 = 0; i4 <= slices; ++i4) {
                    float y;
                    float x;
                    if (i4 == slices) {
                        x = this.sin(0.0f);
                        y = this.cos(0.0f);
                    } else {
                        x = this.sin((float)i4 * da);
                        y = this.cos((float)i4 * da);
                    }
                    if (nsign == 1.0f) {
                        this.normal3f(x * nsign, y * nsign, nz * nsign);
                        this.TXTR_COORD(s, t);
                        GL11.glVertex3f(x * r, y * r, z);
                        this.normal3f(x * nsign, y * nsign, nz * nsign);
                        this.TXTR_COORD(s, t + dt);
                        GL11.glVertex3f(x * (r + dr), y * (r + dr), z + dz);
                    } else {
                        this.normal3f(x * nsign, y * nsign, nz * nsign);
                        this.TXTR_COORD(s, t);
                        GL11.glVertex3f(x * r, y * r, z);
                        this.normal3f(x * nsign, y * nsign, nz * nsign);
                        this.TXTR_COORD(s, t + dt);
                        GL11.glVertex3f(x * (r + dr), y * (r + dr), z + dz);
                    }
                    s += ds;
                }
                GL11.glEnd();
                r += dr;
                t += dt;
                z += dz;
            }
        }
    }
}

