/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style.markers;

import java.awt.Graphics2D;
import java.awt.Polygon;
import org.knowm.xchart.style.markers.Marker;

public class Trapezoid
extends Marker {
    @Override
    public void paint(Graphics2D g, double xOffset, double yOffset, int markerSize) {
        g.setStroke(this.stroke);
        double halfSize = (double)markerSize / 2.0;
        Polygon polygon = new Polygon();
        for (int i2 = 1; i2 <= 4; ++i2) {
            polygon.addPoint((int)(xOffset + (double)markerSize * 0.75 * Math.sin((double)(i2 * 2) * Math.PI / 5.0)), (int)(yOffset + (double)markerSize * 0.25 + (double)markerSize * 0.75 * Math.cos((double)(i2 * 2) * Math.PI / 5.0)));
        }
        g.fillPolygon(polygon);
    }
}

