/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.cff;

import java.awt.geom.AffineTransform;
import java.awt.geom.GeneralPath;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.fontbox.cff.CharStringCommand;
import org.apache.fontbox.encoding.StandardEncoding;
import org.apache.fontbox.type1.Type1CharStringReader;

public class Type1CharString {
    private static final Log LOG = LogFactory.getLog(Type1CharString.class);
    private final Type1CharStringReader font;
    private final String fontName;
    private final String glyphName;
    private GeneralPath path = null;
    private int width = 0;
    private Point2D.Float leftSideBearing = null;
    private Point2D.Float current = null;
    private boolean isFlex = false;
    private final List<Point2D.Float> flexPoints = new ArrayList<Point2D.Float>();
    private final List<Object> type1Sequence = new ArrayList<Object>();
    private int commandCount = 0;

    public Type1CharString(Type1CharStringReader font, String fontName, String glyphName, List<Object> sequence2) {
        this(font, fontName, glyphName);
        this.type1Sequence.addAll(sequence2);
    }

    protected Type1CharString(Type1CharStringReader font, String fontName, String glyphName) {
        this.font = font;
        this.fontName = fontName;
        this.glyphName = glyphName;
        this.current = new Point2D.Float(0.0f, 0.0f);
    }

    public String getName() {
        return this.glyphName;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public Rectangle2D getBounds() {
        Log log = LOG;
        synchronized (log) {
            if (this.path == null) {
                this.render();
            }
        }
        return this.path.getBounds2D();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public int getWidth() {
        Log log = LOG;
        synchronized (log) {
            if (this.path == null) {
                this.render();
            }
        }
        return this.width;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public GeneralPath getPath() {
        Log log = LOG;
        synchronized (log) {
            if (this.path == null) {
                this.render();
            }
        }
        return this.path;
    }

    private void render() {
        this.path = new GeneralPath();
        this.leftSideBearing = new Point2D.Float(0.0f, 0.0f);
        this.width = 0;
        ArrayList numbers = new ArrayList();
        this.type1Sequence.forEach(obj -> {
            if (obj instanceof CharStringCommand) {
                List<Number> results = this.handleType1Command(numbers, (CharStringCommand)obj);
                numbers.clear();
                numbers.addAll(results);
            } else {
                numbers.add((Number)obj);
            }
        });
    }

    private List<Number> handleType1Command(List<Number> numbers, CharStringCommand command2) {
        ++this.commandCount;
        CharStringCommand.Type1KeyWord type1KeyWord = command2.getType1KeyWord();
        if (type1KeyWord == null) {
            LOG.warn("Unknown charstring command in glyph " + this.glyphName + " of font " + this.fontName);
            return Collections.emptyList();
        }
        switch (type1KeyWord) {
            case RMOVETO: {
                if (numbers.size() < 2) break;
                if (this.isFlex) {
                    this.flexPoints.add(new Point2D.Float(numbers.get(0).floatValue(), numbers.get(1).floatValue()));
                    break;
                }
                this.rmoveTo(numbers.get(0), numbers.get(1));
                break;
            }
            case VMOVETO: {
                if (numbers.isEmpty()) break;
                if (this.isFlex) {
                    this.flexPoints.add(new Point2D.Float(0.0f, numbers.get(0).floatValue()));
                    break;
                }
                this.rmoveTo(0, numbers.get(0));
                break;
            }
            case HMOVETO: {
                if (numbers.isEmpty()) break;
                if (this.isFlex) {
                    this.flexPoints.add(new Point2D.Float(numbers.get(0).floatValue(), 0.0f));
                    break;
                }
                this.rmoveTo(numbers.get(0), 0);
                break;
            }
            case RLINETO: {
                if (numbers.size() < 2) break;
                this.rlineTo(numbers.get(0), numbers.get(1));
                break;
            }
            case HLINETO: {
                if (numbers.isEmpty()) break;
                this.rlineTo(numbers.get(0), 0);
                break;
            }
            case VLINETO: {
                if (numbers.isEmpty()) break;
                this.rlineTo(0, numbers.get(0));
                break;
            }
            case RRCURVETO: {
                if (numbers.size() < 6) break;
                this.rrcurveTo(numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), numbers.get(4), numbers.get(5));
                break;
            }
            case CLOSEPATH: {
                this.closeCharString1Path();
                break;
            }
            case SBW: {
                if (numbers.size() < 3) break;
                this.leftSideBearing = new Point2D.Float(numbers.get(0).floatValue(), numbers.get(1).floatValue());
                this.width = numbers.get(2).intValue();
                this.current.setLocation(this.leftSideBearing);
                break;
            }
            case HSBW: {
                if (numbers.size() < 2) break;
                this.leftSideBearing = new Point2D.Float(numbers.get(0).floatValue(), 0.0f);
                this.width = numbers.get(1).intValue();
                this.current.setLocation(this.leftSideBearing);
                break;
            }
            case VHCURVETO: {
                if (numbers.size() < 4) break;
                this.rrcurveTo(0, numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), 0);
                break;
            }
            case HVCURVETO: {
                if (numbers.size() < 4) break;
                this.rrcurveTo(numbers.get(0), 0, numbers.get(1), numbers.get(2), 0, numbers.get(3));
                break;
            }
            case SEAC: {
                if (numbers.size() < 5) break;
                this.seac(numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), numbers.get(4));
                break;
            }
            case SETCURRENTPOINT: {
                if (numbers.size() < 2) break;
                this.setcurrentpoint(numbers.get(0), numbers.get(1));
                break;
            }
            case CALLOTHERSUBR: {
                if (numbers.isEmpty()) break;
                this.callothersubr(numbers.get(0).intValue());
                break;
            }
            case DIV: {
                if (numbers.size() < 2) break;
                float b2 = numbers.get(numbers.size() - 1).floatValue();
                float a2 = numbers.get(numbers.size() - 2).floatValue();
                float result2 = a2 / b2;
                ArrayList<Number> list = new ArrayList<Number>(numbers);
                list.remove(list.size() - 1);
                list.remove(list.size() - 1);
                list.add(Float.valueOf(result2));
                return list;
            }
            case HSTEM: 
            case VSTEM: 
            case HSTEM3: 
            case VSTEM3: 
            case DOTSECTION: {
                break;
            }
            case ENDCHAR: {
                break;
            }
            case RET: 
            case CALLSUBR: {
                LOG.warn("Unexpected charstring command: " + (Object)((Object)type1KeyWord) + " in glyph " + this.glyphName + " of font " + this.fontName);
                break;
            }
            default: {
                throw new IllegalArgumentException("Unhandled command: " + (Object)((Object)type1KeyWord));
            }
        }
        return Collections.emptyList();
    }

    private void setcurrentpoint(Number x, Number y) {
        this.current.setLocation(x.floatValue(), y.floatValue());
    }

    private void callothersubr(int num) {
        if (num == 0) {
            this.isFlex = false;
            if (this.flexPoints.size() < 7) {
                LOG.warn("flex without moveTo in font " + this.fontName + ", glyph " + this.glyphName + ", command " + this.commandCount);
                return;
            }
            Point2D.Float reference = this.flexPoints.get(0);
            reference.setLocation(this.current.getX() + reference.getX(), this.current.getY() + reference.getY());
            Point2D.Float first2 = this.flexPoints.get(1);
            first2.setLocation(reference.getX() + first2.getX(), reference.getY() + first2.getY());
            first2.setLocation(first2.getX() - this.current.getX(), first2.getY() - this.current.getY());
            Point2D.Float p1 = this.flexPoints.get(1);
            Point2D.Float p2 = this.flexPoints.get(2);
            Point2D.Float p3 = this.flexPoints.get(3);
            this.rrcurveTo(p1.getX(), p1.getY(), p2.getX(), p2.getY(), p3.getX(), p3.getY());
            Point2D.Float p4 = this.flexPoints.get(4);
            Point2D.Float p5 = this.flexPoints.get(5);
            Point2D.Float p6 = this.flexPoints.get(6);
            this.rrcurveTo(p4.getX(), p4.getY(), p5.getX(), p5.getY(), p6.getX(), p6.getY());
            this.flexPoints.clear();
        } else if (num == 1) {
            this.isFlex = true;
        } else {
            LOG.warn("Invalid callothersubr parameter: " + num);
        }
    }

    private void rmoveTo(Number dx, Number dy) {
        float x = (float)this.current.getX() + dx.floatValue();
        float y = (float)this.current.getY() + dy.floatValue();
        this.path.moveTo(x, y);
        this.current.setLocation(x, y);
    }

    private void rlineTo(Number dx, Number dy) {
        float x = (float)this.current.getX() + dx.floatValue();
        float y = (float)this.current.getY() + dy.floatValue();
        if (this.path.getCurrentPoint() == null) {
            LOG.warn("rlineTo without initial moveTo in font " + this.fontName + ", glyph " + this.glyphName);
            this.path.moveTo(x, y);
        } else {
            this.path.lineTo(x, y);
        }
        this.current.setLocation(x, y);
    }

    private void rrcurveTo(Number dx1, Number dy1, Number dx2, Number dy2, Number dx3, Number dy3) {
        float x1 = (float)this.current.getX() + dx1.floatValue();
        float y1 = (float)this.current.getY() + dy1.floatValue();
        float x2 = x1 + dx2.floatValue();
        float y2 = y1 + dy2.floatValue();
        float x3 = x2 + dx3.floatValue();
        float y3 = y2 + dy3.floatValue();
        if (this.path.getCurrentPoint() == null) {
            LOG.warn("rrcurveTo without initial moveTo in font " + this.fontName + ", glyph " + this.glyphName);
            this.path.moveTo(x3, y3);
        } else {
            this.path.curveTo(x1, y1, x2, y2, x3, y3);
        }
        this.current.setLocation(x3, y3);
    }

    private void closeCharString1Path() {
        if (this.path.getCurrentPoint() == null) {
            LOG.warn("closepath without initial moveTo in font " + this.fontName + ", glyph " + this.glyphName);
        } else {
            this.path.closePath();
        }
        this.path.moveTo(this.current.getX(), this.current.getY());
    }

    private void seac(Number asb, Number adx, Number ady, Number bchar, Number achar) {
        String baseName = StandardEncoding.INSTANCE.getName(bchar.intValue());
        try {
            Type1CharString base = this.font.getType1CharString(baseName);
            this.path.append(base.getPath().getPathIterator(null), false);
        }
        catch (IOException e2) {
            LOG.warn("invalid seac character in glyph " + this.glyphName + " of font " + this.fontName, e2);
        }
        String accentName = StandardEncoding.INSTANCE.getName(achar.intValue());
        try {
            Type1CharString accent = this.font.getType1CharString(accentName);
            GeneralPath accentPath = accent.getPath();
            if (this.path == accentPath) {
                LOG.warn("Path for " + baseName + " and for accent " + accentName + " are same, ignored");
                return;
            }
            AffineTransform at = AffineTransform.getTranslateInstance(this.leftSideBearing.getX() + (double)adx.floatValue() - (double)asb.floatValue(), this.leftSideBearing.getY() + (double)ady.floatValue());
            this.path.append(accentPath.getPathIterator(at), false);
        }
        catch (IOException e3) {
            LOG.warn("invalid seac character in glyph " + this.glyphName + " of font " + this.fontName, e3);
        }
    }

    protected void addCommand(List<Number> numbers, CharStringCommand command2) {
        this.type1Sequence.addAll(numbers);
        this.type1Sequence.add(command2);
    }

    protected boolean isSequenceEmpty() {
        return this.type1Sequence.isEmpty();
    }

    protected Object getLastSequenceEntry() {
        if (!this.type1Sequence.isEmpty()) {
            return this.type1Sequence.get(this.type1Sequence.size() - 1);
        }
        return null;
    }

    public String toString() {
        return this.type1Sequence.toString().replace("|", "\n").replace(",", " ");
    }
}

