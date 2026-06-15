/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.svg;

import de.erichseifert.vectorgraphics2d.GraphicsState;
import de.erichseifert.vectorgraphics2d.SizedDocument;
import de.erichseifert.vectorgraphics2d.VectorHints;
import de.erichseifert.vectorgraphics2d.intermediate.CommandSequence;
import de.erichseifert.vectorgraphics2d.intermediate.commands.AffineTransformCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.Command;
import de.erichseifert.vectorgraphics2d.intermediate.commands.CreateCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DisposeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DrawImageCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DrawShapeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.DrawStringCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.FillShapeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.Group;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetBackgroundCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetClipCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetColorCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetCompositeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetFontCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetHintCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetPaintCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetStrokeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetTransformCommand;
import de.erichseifert.vectorgraphics2d.util.Base64EncodeStream;
import de.erichseifert.vectorgraphics2d.util.DataUtils;
import de.erichseifert.vectorgraphics2d.util.GraphicsUtils;
import de.erichseifert.vectorgraphics2d.util.PageSize;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.Image;
import java.awt.Paint;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RectangularShape;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import javax.imageio.ImageIO;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

final class a
extends SizedDocument {
    private final Stack<GraphicsState> a = new Stack();
    private final Document b;
    private final Element c;
    private Element d;
    private boolean e;
    private Element f;
    private final Map<Integer, Element> g;
    private static final Map<Integer, String> h = DataUtils.map(new Integer[]{0, 1, 2}, new String[]{"butt", "round", "square"});
    private static final Map<Integer, String> i = DataUtils.map(new Integer[]{0, 1, 2}, new String[]{"miter", "round", "bevel"});

    public a(CommandSequence object, PageSize object2) {
        super((PageSize)object2, true);
        this.a.push(new GraphicsState());
        this.g = new HashMap<Integer, Element>();
        object2 = DocumentBuilderFactory.newInstance();
        ((DocumentBuilderFactory)object2).setValidating(false);
        try {
            object2 = ((DocumentBuilderFactory)object2).newDocumentBuilder();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            throw new IllegalStateException("Could not create XML builder.");
        }
        object2 = ((DocumentBuilder)object2).getDOMImplementation();
        Node node = object2.createDocumentType("svg", "-//W3C//DTD SVG 1.1//EN", "http://www.w3.org/Graphics/SVG/1.1/DTD/svg11.dtd");
        this.b = object2.createDocument("http://www.w3.org/2000/svg", "svg", (DocumentType)node);
        try {
            this.b.setXmlStandalone(false);
        }
        catch (AbstractMethodError abstractMethodError) {
            System.err.println("Your XML parser does not support standalone XML documents.");
        }
        this.c = this.b.getDocumentElement();
        object2 = this;
        double d2 = ((SizedDocument)object2).getPageSize().getX();
        double d3 = ((SizedDocument)object2).getPageSize().getY();
        double d4 = ((SizedDocument)object2).getPageSize().getWidth();
        double d5 = ((SizedDocument)object2).getPageSize().getHeight();
        ((a)object2).c.setAttribute("xmlns:xlink", "http://www.w3.org/1999/xlink");
        ((a)object2).c.setAttribute("version", "1.1");
        ((a)object2).c.setAttribute("x", DataUtils.format(d2) + "px");
        ((a)object2).c.setAttribute("y", DataUtils.format(d3) + "px");
        ((a)object2).c.setAttribute("width", DataUtils.format(d4) + "px");
        ((a)object2).c.setAttribute("height", DataUtils.format(d5) + "px");
        ((a)object2).c.setAttribute("viewBox", DataUtils.join(" ", new double[]{d2, d3, d4, d5}));
        this.d = this.c;
        object = object.iterator();
        while (object.hasNext()) {
            Object object3;
            Object object4;
            Command command2;
            Object object5 = object2 = (Command)object.next();
            object2 = this;
            if (object5 instanceof Group) {
                Object object6;
                Object object7;
                Object object8;
                command2 = (Group)object5;
                super.a((List)command2.getValue());
                if (!de.erichseifert.vectorgraphics2d.svg.a.b((List)command2.getValue())) continue;
                object4 = object2;
                ((a)object2).d = ((a)object4).b.createElement("g");
                ((a)object4).e = false;
                Shape shape = super.a().getClip();
                if (shape != GraphicsState.DEFAULT_CLIP) {
                    Object object9;
                    object3 = shape;
                    object8 = object4;
                    object7 = ((a)object8).g.get(object3.hashCode());
                    if (object7 != null) {
                        object9 = object7;
                    } else {
                        if (((a)object8).f == null) {
                            ((a)object8).f = ((a)object8).b.createElement("defs");
                            ((a)object8).c.insertBefore(((a)object8).f, ((a)object8).c.getFirstChild());
                        }
                        object7 = ((a)object8).b.createElement("clipPath");
                        object7.setAttribute("id", "clip" + object3.hashCode());
                        Element element = super.a((Shape)object3);
                        element.removeAttribute("style");
                        object7.appendChild(element);
                        ((a)object8).f.appendChild((Node)object7);
                        ((a)object8).g.put(object3.hashCode(), (Element)object7);
                        object9 = object7;
                    }
                    object6 = object9;
                    String string = "url(#" + object6.getAttribute("id") + ")";
                    ((a)object4).d.setAttribute("clip-path", string);
                }
                if (GraphicsState.DEFAULT_TRANSFORM.equals(object6 = super.a().getTransform())) continue;
                Element element = ((a)object4).d;
                object8 = object6;
                object3 = new StringBuilder();
                if (AffineTransform.getTranslateInstance(((AffineTransform)object8).getTranslateX(), ((AffineTransform)object8).getTranslateY()).equals(object8)) {
                    ((StringBuilder)object3).append("translate(").append(DataUtils.format(((AffineTransform)object8).getTranslateX())).append(" ").append(DataUtils.format(((AffineTransform)object8).getTranslateY())).append(")");
                } else {
                    object7 = new double[6];
                    ((AffineTransform)object8).getMatrix((double[])object7);
                    ((StringBuilder)object3).append("matrix(").append(DataUtils.join(" ", (double[])object7)).append(")");
                }
                element.setAttribute("transform", ((StringBuilder)object3).toString());
                continue;
            }
            if (object5 instanceof DrawImageCommand) {
                boolean bl;
                command2 = (DrawImageCommand)object5;
                double d6 = ((DrawImageCommand)command2).getHeight();
                double d7 = ((DrawImageCommand)command2).getWidth();
                double d8 = ((DrawImageCommand)command2).getY();
                double d9 = ((DrawImageCommand)command2).getX();
                Image image = (Image)command2.getValue();
                object4 = object2;
                node = ((a)object4).b.createElement("image");
                node.setAttribute("x", DataUtils.format(d9));
                node.setAttribute("y", DataUtils.format(d8));
                node.setAttribute("width", DataUtils.format(d7));
                node.setAttribute("height", DataUtils.format(d6));
                node.setAttribute("preserveAspectRatio", "none");
                boolean bl2 = bl = super.a().getHints().get(VectorHints.KEY_EXPORT) == VectorHints.VALUE_EXPORT_SIZE;
                Object object10 = image;
                object10 = GraphicsUtils.toBufferedImage((Image)object10);
                Object object11 = de.erichseifert.vectorgraphics2d.svg.a.a((BufferedImage)object10, "png");
                if (!GraphicsUtils.usesAlpha((Image)object10) && bl2 && ((String)(object10 = de.erichseifert.vectorgraphics2d.svg.a.a((BufferedImage)object10, "jpeg"))).length() > 0 && ((String)object10).length() < ((String)object11).length()) {
                    object11 = object10;
                }
                node.setAttribute("xlink:href", (String)object11);
                Node node2 = node;
                super.a((Element)node2);
                continue;
            }
            if (object5 instanceof DrawShapeCommand) {
                command2 = (DrawShapeCommand)object5;
                Element element = super.a((Shape)command2.getValue());
                element.setAttribute("style", super.a(false));
                super.a(element);
                continue;
            }
            if (object5 instanceof DrawStringCommand) {
                command2 = (DrawStringCommand)object5;
                double d10 = ((DrawStringCommand)command2).getY();
                double d11 = ((DrawStringCommand)command2).getX();
                Object object12 = (String)command2.getValue();
                object4 = object2;
                Element element = ((a)object4).b.createElement("text");
                element.appendChild(((a)object4).b.createTextNode((String)object12));
                element.setAttribute("x", DataUtils.format(d11));
                element.setAttribute("y", DataUtils.format(d10));
                Element element2 = element;
                object12 = super.a().getFont();
                object4 = object2;
                String string = super.a(true);
                if (!GraphicsState.DEFAULT_FONT.equals(object12)) {
                    StringBuilder stringBuilder = new StringBuilder().append(string);
                    Object object13 = object12;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    if (!GraphicsState.DEFAULT_FONT.getFamily().equals(((Font)object13).getFamily())) {
                        object3 = GraphicsUtils.getPhysicalFont((Font)object13).getFamily();
                        stringBuilder2.append("font-family:\"").append((String)object3).append("\";");
                    }
                    if (((Font)object13).getSize2D() != GraphicsState.DEFAULT_FONT.getSize2D()) {
                        stringBuilder2.append("font-size:").append(DataUtils.format(Float.valueOf(((Font)object13).getSize2D()))).append("px;");
                    }
                    if ((((Font)object13).getStyle() & 2) != 0) {
                        stringBuilder2.append("font-style:italic;");
                    }
                    if ((((Font)object13).getStyle() & 1) != 0) {
                        stringBuilder2.append("font-weight:bold;");
                    }
                    string = stringBuilder.append(stringBuilder2.toString()).toString();
                }
                element2.setAttribute("style", string);
                super.a(element2);
                continue;
            }
            if (!(object5 instanceof FillShapeCommand)) continue;
            command2 = (FillShapeCommand)object5;
            Element element = super.a((Shape)command2.getValue());
            element.setAttribute("style", super.a(true));
            super.a(element);
        }
    }

    private GraphicsState a() {
        return this.a.peek();
    }

    @Override
    public final void writeTo(OutputStream outputStream2) throws IOException {
        Object object = TransformerFactory.newInstance();
        try {
            object = ((TransformerFactory)object).newTransformer();
            ((Transformer)object).setOutputProperty("indent", "yes");
            ((Transformer)object).setOutputProperty("standalone", "no");
            ((Transformer)object).setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            ((Transformer)object).setOutputProperty("encoding", "UTF-8");
            ((Transformer)object).setOutputProperty("doctype-public", this.b.getDoctype().getPublicId());
            ((Transformer)object).setOutputProperty("doctype-system", this.b.getDoctype().getSystemId());
            ((Transformer)object).transform(new DOMSource(this.b), new StreamResult(outputStream2));
            return;
        }
        catch (TransformerException transformerException) {
            throw new IOException(transformerException.getMessage());
        }
    }

    public final String toString() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            this.writeTo(byteArrayOutputStream);
            return byteArrayOutputStream.toString("UTF-8");
        }
        catch (IOException iOException) {
            return "";
        }
    }

    private void a(Element element) {
        this.d.appendChild(element);
        if (!this.e && this.d != this.c) {
            this.c.appendChild(this.d);
            this.e = true;
        }
    }

    private void a(List<Command<?>> object) {
        object = object.iterator();
        while (object.hasNext()) {
            Object object2 = (Command)object.next();
            GraphicsState graphicsState = this.a();
            if (object2 instanceof SetBackgroundCommand) {
                object2 = (SetBackgroundCommand)object2;
                graphicsState.setBackground((Color)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof SetClipCommand) {
                object2 = (SetClipCommand)object2;
                graphicsState.setClip((Shape)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof SetColorCommand) {
                object2 = (SetColorCommand)object2;
                graphicsState.setColor((Color)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof SetCompositeCommand) {
                object2 = (SetCompositeCommand)object2;
                graphicsState.setComposite((Composite)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof SetFontCommand) {
                object2 = (SetFontCommand)object2;
                graphicsState.setFont((Font)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof SetPaintCommand) {
                object2 = (SetPaintCommand)object2;
                graphicsState.setPaint((Paint)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof SetStrokeCommand) {
                object2 = (SetStrokeCommand)object2;
                graphicsState.setStroke((Stroke)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof SetTransformCommand) {
                object2 = (SetTransformCommand)object2;
                graphicsState.setTransform((AffineTransform)((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof AffineTransformCommand) {
                object2 = (AffineTransformCommand)object2;
                AffineTransform affineTransform = graphicsState.getTransform();
                object2 = (AffineTransform)((Command)object2).getValue();
                affineTransform.concatenate((AffineTransform)object2);
                graphicsState.setTransform(affineTransform);
                continue;
            }
            if (object2 instanceof SetHintCommand) {
                object2 = (SetHintCommand)object2;
                graphicsState.getHints().put(((SetHintCommand)object2).getKey(), ((Command)object2).getValue());
                continue;
            }
            if (object2 instanceof CreateCommand) {
                try {
                    this.a.push((GraphicsState)this.a().clone());
                }
                catch (CloneNotSupportedException cloneNotSupportedException) {
                    object2 = cloneNotSupportedException;
                    cloneNotSupportedException.printStackTrace();
                }
                continue;
            }
            if (!(object2 instanceof DisposeCommand)) continue;
            this.a.pop();
        }
    }

    private static boolean b(List<Command<?>> object) {
        object = object.iterator();
        while (object.hasNext()) {
            Command command2 = (Command)object.next();
            if (!(command2 instanceof SetClipCommand) && !(command2 instanceof SetTransformCommand) && !(command2 instanceof AffineTransformCommand)) continue;
            return true;
        }
        return false;
    }

    private String a(boolean bl) {
        String string;
        StringBuilder stringBuilder = new StringBuilder();
        Color color = this.a().getColor();
        Object object = color;
        if (color.getColorSpace().getType() == 9) {
            float[] fArray = ((Color)object).getComponents(null);
            string = String.format(null, "rgb(%d,%d,%d) icc-color(Generic-CMYK-profile,%f,%f,%f,%f)", ((Color)object).getRed(), ((Color)object).getGreen(), ((Color)object).getBlue(), Float.valueOf(fArray[0]), Float.valueOf(fArray[1]), Float.valueOf(fArray[2]), Float.valueOf(fArray[3]));
        } else {
            string = String.format(null, "rgb(%d,%d,%d)", ((Color)object).getRed(), ((Color)object).getGreen(), ((Color)object).getBlue());
        }
        object = string;
        double d2 = (double)color.getAlpha() / 255.0;
        if (bl) {
            de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "fill", object);
            if (color.getAlpha() < 255) {
                de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "fill-opacity", d2);
            }
        } else {
            de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "fill", "none");
        }
        if (!bl) {
            Stroke stroke;
            de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke", object);
            if (color.getAlpha() < 255) {
                de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke-opacity", d2);
            }
            if ((stroke = this.a().getStroke()) instanceof BasicStroke) {
                if (((BasicStroke)(stroke = (BasicStroke)stroke)).getLineWidth() != 1.0f) {
                    de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke-width", Float.valueOf(((BasicStroke)stroke).getLineWidth()));
                }
                if (((BasicStroke)stroke).getMiterLimit() != 4.0f) {
                    de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke-miterlimit", Float.valueOf(((BasicStroke)stroke).getMiterLimit()));
                }
                if (((BasicStroke)stroke).getEndCap() != 0) {
                    de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke-linecap", h.get(((BasicStroke)stroke).getEndCap()));
                }
                if (((BasicStroke)stroke).getLineJoin() != 0) {
                    de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke-linejoin", i.get(((BasicStroke)stroke).getLineJoin()));
                }
                if (((BasicStroke)stroke).getDashArray() != null) {
                    de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke-dasharray", DataUtils.join(",", ((BasicStroke)stroke).getDashArray()));
                    if (((BasicStroke)stroke).getDashPhase() != 0.0f) {
                        de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke-dashoffset", Float.valueOf(((BasicStroke)stroke).getDashPhase()));
                    }
                }
            }
        } else {
            de.erichseifert.vectorgraphics2d.svg.a.a(stringBuilder, "stroke", "none");
        }
        return stringBuilder.toString();
    }

    private static void a(StringBuilder stringBuilder, String string, Object object) {
        stringBuilder.append(string).append(":").append(DataUtils.format(object)).append(";");
    }

    private static String a(BufferedImage object, String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Base64EncodeStream base64EncodeStream = new Base64EncodeStream(byteArrayOutputStream);
        try {
            ImageIO.write((RenderedImage)object, string, base64EncodeStream);
            base64EncodeStream.close();
            object = byteArrayOutputStream.toString("ISO-8859-1");
            return String.format("data:image/%s;base64,%s", string, object);
        }
        catch (IOException iOException) {
            return "";
        }
    }

    private Element a(Shape object) {
        Element element;
        if (object instanceof Line2D) {
            object = (Line2D)object;
            element = this.b.createElement("line");
            element.setAttribute("x1", DataUtils.format(((Line2D)object).getX1()));
            element.setAttribute("y1", DataUtils.format(((Line2D)object).getY1()));
            element.setAttribute("x2", DataUtils.format(((Line2D)object).getX2()));
            element.setAttribute("y2", DataUtils.format(((Line2D)object).getY2()));
        } else if (object instanceof Rectangle2D) {
            object = (Rectangle2D)object;
            element = this.b.createElement("rect");
            element.setAttribute("x", DataUtils.format(((RectangularShape)object).getX()));
            element.setAttribute("y", DataUtils.format(((RectangularShape)object).getY()));
            element.setAttribute("width", DataUtils.format(((RectangularShape)object).getWidth()));
            element.setAttribute("height", DataUtils.format(((RectangularShape)object).getHeight()));
        } else if (object instanceof RoundRectangle2D) {
            object = (RoundRectangle2D)object;
            element = this.b.createElement("rect");
            element.setAttribute("x", DataUtils.format(((RectangularShape)object).getX()));
            element.setAttribute("y", DataUtils.format(((RectangularShape)object).getY()));
            element.setAttribute("width", DataUtils.format(((RectangularShape)object).getWidth()));
            element.setAttribute("height", DataUtils.format(((RectangularShape)object).getHeight()));
            element.setAttribute("rx", DataUtils.format(((RoundRectangle2D)object).getArcWidth() / 2.0));
            element.setAttribute("ry", DataUtils.format(((RoundRectangle2D)object).getArcHeight() / 2.0));
        } else if (object instanceof Ellipse2D) {
            object = (Ellipse2D)object;
            element = this.b.createElement("ellipse");
            element.setAttribute("cx", DataUtils.format(((RectangularShape)object).getCenterX()));
            element.setAttribute("cy", DataUtils.format(((RectangularShape)object).getCenterY()));
            element.setAttribute("rx", DataUtils.format(((RectangularShape)object).getWidth() / 2.0));
            element.setAttribute("ry", DataUtils.format(((RectangularShape)object).getHeight() / 2.0));
        } else {
            element = this.b.createElement("path");
            StringBuilder stringBuilder = new StringBuilder();
            object = object.getPathIterator(null);
            double[] dArray = new double[6];
            int n = 0;
            while (!object.isDone()) {
                if (n > 0) {
                    stringBuilder.append(" ");
                }
                int n2 = object.currentSegment(dArray);
                switch (n2) {
                    case 0: {
                        stringBuilder.append("M").append(DataUtils.format(dArray[0])).append(",").append(DataUtils.format(dArray[1]));
                        break;
                    }
                    case 1: {
                        stringBuilder.append("L").append(dArray[0]).append(",").append(DataUtils.format(dArray[1]));
                        break;
                    }
                    case 3: {
                        stringBuilder.append("C").append(DataUtils.format(dArray[0])).append(",").append(DataUtils.format(dArray[1])).append(" ").append(DataUtils.format(dArray[2])).append(",").append(DataUtils.format(dArray[3])).append(" ").append(DataUtils.format(dArray[4])).append(",").append(DataUtils.format(dArray[5]));
                        break;
                    }
                    case 2: {
                        stringBuilder.append("Q").append(DataUtils.format(dArray[0])).append(",").append(DataUtils.format(dArray[1])).append(" ").append(DataUtils.format(dArray[2])).append(",").append(DataUtils.format(dArray[3]));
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
            element.setAttribute("d", stringBuilder.toString());
        }
        return element;
    }
}

