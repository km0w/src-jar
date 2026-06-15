/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.style.markers;

import java.awt.Graphics2D;
import java.awt.geom.Path2D;
import org.knowm.xchart.style.markers.Marker;

public class Cross
extends Marker {
    @Override
    public void paint(Graphics2D g, double xOffset, double yOffset, int markerSize) {
        g.setStroke(this.stroke);
        double halfSize = (double)markerSize / 2.0;
        Path2D.Double path = new Path2D.Double();
        path.moveTo(xOffset - halfSize, yOffset - halfSize);
        path.lineTo(xOffset + halfSize, yOffset + halfSize);
        path.moveTo(xOffset - halfSize, yOffset + halfSize);
        path.lineTo(xOffset + halfSize, yOffset - halfSize);
        g.draw(path);
    }
}

