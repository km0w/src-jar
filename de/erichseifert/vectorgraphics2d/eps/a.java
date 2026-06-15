/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.eps;

import de.erichseifert.vectorgraphics2d.GraphicsState;
import de.erichseifert.vectorgraphics2d.SizedDocument;
import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.commands.Command;
import de.erichseifert.vectorgraphics2d.intermediate.commands.CreateCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DisposeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DrawImageCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DrawShapeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DrawStringCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.FillShapeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.RotateCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.ScaleCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetClipCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetColorCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetCompositeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetFontCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetPaintCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetStrokeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetTransformCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.ShearCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.TransformCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.TranslateCommand;
import de.erichseifert.vectorgraphics2d.util.ASCII85EncodeStream;
import de.erichseifert.vectorgraphics2d.util.AlphaToMaskOp;
import de.erichseifert.vectorgraphics2d.util.DataUtils;
import de.erichseifert.vectorgraphics2d.util.FlateEncodeStream;
import de.erichseifert.vectorgraphics2d.util.GraphicsUtils;
import de.erichseifert.vectorgraphics2d.util.ImageDataStream;
import de.erichseifert.vectorgraphics2d.util.LineWrapOutputStream;
import de.erichseifert.vectorgraphics2d.util.PageSize;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class a
extends SizedDocument {
    private static final Pattern a = Pattern.compile("(.{1,255})(\\s+|$)");
    private static final Map<Integer, Integer> b = DataUtils.map(new Integer[]{0, 1, 2}, new Integer[]{0, 1, 2});
    private static final Map<Integer, Integer> c = DataUtils.map(new Integer[]{0, 1, 2}, new Integer[]{0, 1, 2});
    private final List<String> d = new LinkedList<String>();

    public a(CommandSequence object, PageSize object2) {
        super((PageSize)object2, true);
        object2 = this;
        double d2 = ((SizedDocument)object2).getPageSize().getX() * 2.834645669291339;
        double d3 = ((SizedDocument)object2).getPageSize().getY() * 2.834645669291339;
        double d4 = ((SizedDocument)object2).getPageSize().getWidth() * 2.834645669291339;
        double d5 = ((SizedDocument)object2).getPageSize().getHeight() * 2.834645669291339;
        ((a)object2).d.addAll(Arrays.asList("%!PS-Adobe-3.0 EPSF-3.0", "%%BoundingBox: " + (int)Math.floor(d2) + " " + (int)Math.floor(d3) + " " + (int)Math.ceil(d2 + d4) + " " + (int)Math.ceil(d3 + d5), "%%HiResBoundingBox: " + d2 + " " + d3 + " " + (d2 + d4) + " " + (d3 + d5), "%%LanguageLevel: 3", "%%Pages: 1", "%%EndComments", "%%Page: 1 1", "/M /moveto load def", "/L /lineto load def", "/C /curveto load def", "/Z /closepath load def", "/RL /rlineto load def", "/rgb /setrgbcolor load def", "/cmyk /setcmykcolor load def", "/rect { /height exch def /width exch def /y exch def /x exch def x y M width 0 RL 0 height RL width neg 0 RL } bind def", "/ellipse { /endangle exch def /startangle exch def /ry exch def /rx exch def /y exch def /x exch def /savematrix matrix currentmatrix def x y translate rx ry scale 0 0 1 startangle endangle arcn savematrix setmatrix } bind def", "/imgdict { /datastream exch def /hasdata exch def /decodeScale exch def /bits exch def /bands exch def /imgheight exch def /imgwidth exch def << /ImageType 1 /Width imgwidth /Height imgheight /BitsPerComponent bits /Decode [bands {0 decodeScale} repeat] /ImageMatrix [imgwidth 0 0 imgheight 0 0] hasdata { /DataSource datastream } if >> } bind def", "/latinize { /fontName exch def /fontNameNew exch def fontName findfont 0 dict copy begin /Encoding ISOLatin1Encoding def fontNameNew /FontName def currentdict end dup /FID undef fontNameNew exch definefont pop } bind def", de.erichseifert.vectorgraphics2d.eps.a.a(GraphicsState.DEFAULT_FONT), "gsave", "clipsave", "/DeviceRGB setcolorspace", "0 " + d5 + " translate", "2.834645669291339 -2.834645669291339 scale", "/basematrix matrix currentmatrix def"));
        object = object.iterator();
        while (object.hasNext()) {
            double d6;
            double[] dArray;
            Object object3;
            Object object4 = object2 = (Command)object.next();
            object2 = this;
            if (object4 instanceof SetClipCommand) {
                SetClipCommand setClipCommand = (SetClipCommand)object4;
                Shape shape = (Shape)setClipCommand.getValue();
                ((a)object2).d.add("cliprestore");
                if (shape == null) continue;
                ((a)object2).d.add(de.erichseifert.vectorgraphics2d.eps.a.a(shape) + " clip");
                continue;
            }
            if (object4 instanceof SetColorCommand) {
                String string;
                SetColorCommand setColorCommand = (SetColorCommand)object4;
                List<String> list = ((a)object2).d;
                object3 = (Color)setColorCommand.getValue();
                if (((Color)object3).getColorSpace().getType() == 9) {
                    float[] fArray = ((Color)object3).getComponents(null);
                    string = String.format(null, "%f %f %f %f cmyk", Float.valueOf(fArray[0]), Float.valueOf(fArray[1]), Float.valueOf(fArray[2]), Float.valueOf(fArray[3]));
                } else {
                    string = String.format(null, "%f %f %f rgb", Float.valueOf((float)((Color)object3).getRed() / 255.0f), Float.valueOf((float)((Color)object3).getGreen() / 255.0f), Float.valueOf((float)((Color)object3).getBlue() / 255.0f));
                }
                list.add(string);
                continue;
            }
            if (object4 instanceof SetCompositeCommand) {
                SetCompositeCommand setCompositeCommand = (SetCompositeCommand)object4;
                ((a)object2).d.add("% composite not yet implemented: " + setCompositeCommand.getValue());
                continue;
            }
            if (object4 instanceof SetFontCommand) {
                SetFontCommand setFontCommand = (SetFontCommand)object4;
                ((a)object2).d.add(de.erichseifert.vectorgraphics2d.eps.a.a((Font)setFontCommand.getValue()));
                continue;
            }
            if (object4 instanceof SetPaintCommand) {
                SetPaintCommand setPaintCommand = (SetPaintCommand)object4;
                ((a)object2).d.add("% paint not yet implemented: " + setPaintCommand.getValue());
                continue;
            }
            if (object4 instanceof SetStrokeCommand) {
                SetStrokeCommand setStrokeCommand = (SetStrokeCommand)object4;
                List<String> list = ((a)object2).d;
                object3 = (Stroke)setStrokeCommand.getValue();
                StringBuilder stringBuilder = new StringBuilder();
                if (object3 instanceof BasicStroke) {
                    BasicStroke basicStroke = (BasicStroke)object3;
                    stringBuilder.append(basicStroke.getLineWidth()).append(" setlinewidth ").append(c.get(basicStroke.getLineJoin())).append(" setlinejoin ").append(b.get(basicStroke.getEndCap())).append(" setlinecap [").append(DataUtils.join(" ", basicStroke.getDashArray())).append("] ").append(basicStroke.getDashPhase()).append(" setdash");
                } else {
                    stringBuilder.append("% Custom strokes aren't supported at the moment");
                }
                list.add(stringBuilder.toString());
                continue;
            }
            if (object4 instanceof SetTransformCommand) {
                SetTransformCommand setTransformCommand = (SetTransformCommand)object4;
                StringBuilder stringBuilder = new StringBuilder();
                dArray = new double[6];
                ((AffineTransform)setTransformCommand.getValue()).getMatrix(dArray);
                stringBuilder.append("basematrix setmatrix [").append(DataUtils.join(" ", dArray)).append("] concat");
                ((a)object2).d.add(stringBuilder.toString());
                continue;
            }
            if (object4 instanceof RotateCommand) {
                RotateCommand rotateCommand = (RotateCommand)object4;
                StringBuilder stringBuilder = new StringBuilder();
                double d7 = rotateCommand.getCenterX();
                double d8 = rotateCommand.getCenterY();
                boolean bl = d7 != 0.0 || d8 != 0.0;
                if (bl) {
                    stringBuilder.append(d7).append(" ").append(d8).append(" translate ");
                }
                stringBuilder.append(Math.toDegrees(rotateCommand.getTheta())).append(" rotate");
                if (bl) {
                    stringBuilder.append(" ");
                    stringBuilder.append(-d7).append(" ").append(-d8).append(" translate");
                }
                ((a)object2).d.add(stringBuilder.toString());
                continue;
            }
            if (object4 instanceof ScaleCommand) {
                ScaleCommand scaleCommand = (ScaleCommand)object4;
                ((a)object2).d.add(DataUtils.format(scaleCommand.getScaleX()) + " " + DataUtils.format(scaleCommand.getScaleY()) + " scale");
                continue;
            }
            if (object4 instanceof ShearCommand) {
                ShearCommand shearCommand = (ShearCommand)object4;
                ((a)object2).d.add("[1 " + DataUtils.format(shearCommand.getShearY()) + " " + DataUtils.format(shearCommand.getShearX()) + " 1 0 0] concat");
                continue;
            }
            if (object4 instanceof TransformCommand) {
                TransformCommand transformCommand = (TransformCommand)object4;
                StringBuilder stringBuilder = new StringBuilder();
                dArray = new double[6];
                ((AffineTransform)transformCommand.getValue()).getMatrix(dArray);
                stringBuilder.append("[").append(DataUtils.join(" ", dArray)).append("] concat");
                ((a)object2).d.add(stringBuilder.toString());
                continue;
            }
            if (object4 instanceof TranslateCommand) {
                TranslateCommand translateCommand = (TranslateCommand)object4;
                ((a)object2).d.add(String.valueOf(translateCommand.getDeltaX()) + " " + translateCommand.getDeltaY() + " translate");
                continue;
            }
            if (object4 instanceof DrawImageCommand) {
                DrawImageCommand drawImageCommand = (DrawImageCommand)object4;
                double d9 = drawImageCommand.getHeight();
                double d10 = drawImageCommand.getWidth();
                double d11 = drawImageCommand.getY();
                d6 = drawImageCommand.getX();
                int n = drawImageCommand.getImageHeight();
                int n2 = drawImageCommand.getImageWidth();
                object3 = (Image)drawImageCommand.getValue();
                StringBuilder stringBuilder = new StringBuilder();
                object3 = GraphicsUtils.toBufferedImage((Image)object3);
                int n3 = ((BufferedImage)object3).getSampleModel().getNumBands();
                int n4 = DataUtils.max(((BufferedImage)object3).getSampleModel().getSampleSize());
                n4 = (int)(Math.ceil((double)n4 / 8.0) * 8.0);
                if (n3 > 3) {
                    n3 = 3;
                }
                stringBuilder.append("gsave\n");
                if (d6 != 0.0 || d11 != 0.0) {
                    stringBuilder.append(d6).append(" ").append(d11).append(" translate\n");
                }
                if (d10 != 1.0 || d9 != 1.0) {
                    stringBuilder.append(d10).append(" ").append(d9).append(" scale\n");
                }
                int n5 = 1;
                if (((BufferedImage)object3).getColorModel().hasAlpha()) {
                    stringBuilder.append("<< /ImageType 3 /InterleaveType 1 /MaskDict ").append(n2).append(" ").append(n).append(" 1").append(" ").append(n4).append(" 1").append(" false").append(" 0").append(" imgdict /DataDict ").append(n2).append(" ").append(n).append(" ").append(n3).append(" ").append(n4).append(" 1").append(" true").append(" currentfile /ASCII85Decode filter << /BitsPerComponent ").append(n4).append(" >> /FlateDecode filter ").append("imgdict >> image").append("\n");
                    object3 = new AlphaToMaskOp(true).filter((BufferedImage)object3, null);
                    de.erichseifert.vectorgraphics2d.eps.a.a((BufferedImage)object3, stringBuilder);
                } else {
                    if (n3 == 1) {
                        stringBuilder.append("/DeviceGray setcolorspace\n");
                    }
                    if (((BufferedImage)object3).getType() == 12) {
                        n5 = 255;
                    }
                    stringBuilder.append(n2).append(" ").append(n).append(" ").append(n3).append(" ").append(n4).append(" ").append(n5).append(" true").append(" currentfile /ASCII85Decode filter << /BitsPerComponent ").append(n4).append(" >> /FlateDecode filter ").append("imgdict image").append("\n");
                    de.erichseifert.vectorgraphics2d.eps.a.a((BufferedImage)object3, stringBuilder);
                }
                stringBuilder.append("grestore");
                String string = stringBuilder.toString();
                ((a)object2).d.add(string);
                continue;
            }
            if (object4 instanceof DrawShapeCommand) {
                DrawShapeCommand drawShapeCommand = (DrawShapeCommand)object4;
                ((a)object2).d.add(de.erichseifert.vectorgraphics2d.eps.a.a((Shape)drawShapeCommand.getValue()) + " stroke");
                continue;
            }
            if (object4 instanceof DrawStringCommand) {
                DrawStringCommand drawStringCommand = (DrawStringCommand)object4;
                List<String> list = ((a)object2).d;
                d6 = drawStringCommand.getY();
                double d12 = drawStringCommand.getX();
                object3 = (String)drawStringCommand.getValue();
                StringBuilder stringBuilder = new StringBuilder("gsave 1 -1 scale ").append(d12).append(" ").append(-d6).append(" M ");
                Object object5 = object3;
                StringBuilder stringBuilder2 = new StringBuilder();
                object5 = ((String)object5).replaceAll("\\\\", "\\\\\\\\").replaceAll("\t", "\\\\t").replaceAll("\b", "\\\\b").replaceAll("\f", "\\\\f").replaceAll("\\(", "\\\\(").replaceAll("\\)", "\\\\)").replaceAll("[\r\n]", "");
                stringBuilder2.append("(").append((String)object5).append(")");
                list.add(stringBuilder.append((Object)stringBuilder2).append(" show grestore").toString());
                continue;
            }
            if (object4 instanceof FillShapeCommand) {
                FillShapeCommand fillShapeCommand = (FillShapeCommand)object4;
                ((a)object2).d.add(de.erichseifert.vectorgraphics2d.eps.a.a((Shape)fillShapeCommand.getValue()) + " fill");
                continue;
            }
            if (object4 instanceof CreateCommand) {
                ((a)object2).d.add("gsave");
                continue;
            }
            if (!(object4 instanceof DisposeCommand)) continue;
            ((a)object2).d.add("grestore");
        }
    }

    @Override
    public final void writeTo(OutputStream closeable) throws IOException {
        closeable = new OutputStreamWriter((OutputStream)closeable, "ISO-8859-1");
        for (String string : this.d) {
            if (string == null) continue;
            Matcher matcher = a.matcher(string);
            boolean bl = false;
            while (matcher.find()) {
                bl = true;
                String string2 = matcher.group();
                ((OutputStreamWriter)closeable).write(string2, 0, string2.length());
                ((Writer)closeable).append("\n");
            }
            if (bl) continue;
            System.err.println("Unable to divide eps element into lines: " + string);
        }
        ((Writer)closeable).append("%%EOF");
        ((OutputStreamWriter)closeable).flush();
    }

    private static String a(Shape object) {
        StringBuilder stringBuilder;
        block10: {
            block13: {
                double d2;
                double d3;
                block14: {
                    block12: {
                        block11: {
                            block9: {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("newpath ");
                                if (!(object instanceof Line2D)) break block9;
                                object = (Line2D)object;
                                stringBuilder.append(((Line2D)object).getX1()).append(" ").append(((Line2D)object).getY1()).append(" M ").append(((Line2D)object).getX2()).append(" ").append(((Line2D)object).getY2()).append(" L");
                                break block10;
                            }
                            if (!(object instanceof Rectangle2D)) break block11;
                            object = (Rectangle2D)object;
                            stringBuilder.append(((RectangularShape)object).getX()).append(" ").append(((RectangularShape)object).getY()).append(" ").append(((RectangularShape)object).getWidth()).append(" ").append(((RectangularShape)object).getHeight()).append(" rect Z");
                            break block10;
                        }
                        if (!(object instanceof Ellipse2D)) break block12;
                        object = (Ellipse2D)object;
                        double d4 = ((RectangularShape)object).getX() + ((RectangularShape)object).getWidth() / 2.0;
                        double d5 = ((RectangularShape)object).getY() + ((RectangularShape)object).getHeight() / 2.0;
                        double d6 = ((RectangularShape)object).getWidth() / 2.0;
                        double d7 = ((RectangularShape)object).getHeight() / 2.0;
                        stringBuilder.append(d4).append(" ").append(d5).append(" ").append(d6).append(" ").append(d7).append(" 360.0").append(" 0.0").append(" ellipse Z");
                        break block10;
                    }
                    if (!(object instanceof Arc2D)) break block13;
                    object = (Arc2D)object;
                    d3 = ((RectangularShape)object).getX() + ((RectangularShape)object).getWidth() / 2.0;
                    d2 = ((RectangularShape)object).getY() + ((RectangularShape)object).getHeight() / 2.0;
                    double d8 = ((RectangularShape)object).getWidth() / 2.0;
                    double d9 = ((RectangularShape)object).getHeight() / 2.0;
                    double d10 = -((Arc2D)object).getAngleStart();
                    double d11 = -(((Arc2D)object).getAngleStart() + ((Arc2D)object).getAngleExtent());
                    stringBuilder.append(d3).append(" ").append(d2).append(" ").append(d8).append(" ").append(d9).append(" ").append(d10).append(" ").append(d11).append(" ellipse");
                    if (((Arc2D)object).getArcType() != 1) break block14;
                    stringBuilder.append(" Z");
                    break block10;
                }
                if (((Arc2D)object).getArcType() != 2) break block10;
                stringBuilder.append(" ").append(d3).append(" ").append(d2).append(" L Z");
                break block10;
            }
            object = object.getPathIterator(null);
            double[] dArray = new double[6];
            double[] dArray2 = new double[2];
            int n = 0;
            while (!object.isDone()) {
                if (n > 0) {
                    stringBuilder.append(" ");
                }
                int n2 = object.currentSegment(dArray);
                switch (n2) {
                    case 0: {
                        stringBuilder.append(dArray[0]).append(" ").append(dArray[1]).append(" M");
                        dArray2[0] = dArray[0];
                        dArray2[1] = dArray[1];
                        break;
                    }
                    case 1: {
                        stringBuilder.append(dArray[0]).append(" ").append(dArray[1]).append(" L");
                        dArray2[0] = dArray[0];
                        dArray2[1] = dArray[1];
                        break;
                    }
                    case 3: {
                        stringBuilder.append(dArray[0]).append(" ").append(dArray[1]).append(" ").append(dArray[2]).append(" ").append(dArray[3]).append(" ").append(dArray[4]).append(" ").append(dArray[5]).append(" C");
                        dArray2[0] = dArray[4];
                        dArray2[1] = dArray[5];
                        break;
                    }
                    case 2: {
                        double d12 = dArray2[0] + 0.6666666666666666 * (dArray[0] - dArray2[0]);
                        double d13 = dArray2[1] + 0.6666666666666666 * (dArray[1] - dArray2[1]);
                        double d14 = dArray[0] + 0.3333333333333333 * (dArray[2] - dArray[0]);
                        double d15 = dArray[1] + 0.3333333333333333 * (dArray[3] - dArray[1]);
                        double d16 = dArray[2];
                        double d17 = dArray[3];
                        stringBuilder.append(d12).append(" ").append(d13).append(" ").append(d14).append(" ").append(d15).append(" ").append(d16).append(" ").append(d17).append(" C");
                        dArray2[0] = d16;
                        dArray2[1] = d17;
                        break;
                    }
                    case 4: {
                        stringBuilder.append("Z");
                        break;
                    }
                    default: {
                        throw new IllegalStateException("Unknown path operation.");
                    }
                }
                ++n;
                object.next();
            }
        }
        return stringBuilder.toString();
    }

    private static void a(BufferedImage object, StringBuilder stringBuilder) {
        object = new ImageDataStream((BufferedImage)object, ImageDataStream.Interleaving.SAMPLE);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FlateEncodeStream flateEncodeStream = new FlateEncodeStream(new ASCII85EncodeStream(new LineWrapOutputStream(byteArrayOutputStream, 80)));
        try {
            DataUtils.transfer((InputStream)object, flateEncodeStream, 1024);
            ((OutputStream)flateEncodeStream).close();
            object = byteArrayOutputStream.toString("ISO-8859-1");
            stringBuilder.append((String)object).append("\n");
            return;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    private static String a(Font font) {
        StringBuilder stringBuilder = new StringBuilder();
        font = GraphicsUtils.getPhysicalFont(font);
        String string = font.getPSName();
        string = string + "Lat";
        stringBuilder.append("/").append(string).append(" /").append(font.getPSName()).append(" latinize ");
        stringBuilder.append("/").append(string).append(" ").append(font.getSize2D()).append(" selectfont");
        return stringBuilder.toString();
    }
}

