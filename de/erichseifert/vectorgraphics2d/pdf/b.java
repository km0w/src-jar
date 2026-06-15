/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.pdf;

import de.erichseifert.vectorgraphics2d.GraphicsState;
import de.erichseifert.vectorgraphics2d.SizedDocument;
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
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetFontCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetHintCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetPaintCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetStrokeCommand;
import de.erichseifert.vectorgraphics2d.intermediate.commands.SetTransformCommand;
import de.erichseifert.vectorgraphics2d.pdf.PDFObject;
import de.erichseifert.vectorgraphics2d.pdf.Stream;
import de.erichseifert.vectorgraphics2d.pdf.a;
import de.erichseifert.vectorgraphics2d.pdf.c;
import de.erichseifert.vectorgraphics2d.pdf.d;
import de.erichseifert.vectorgraphics2d.pdf.e;
import de.erichseifert.vectorgraphics2d.util.DataUtils;
import de.erichseifert.vectorgraphics2d.util.FlateEncodeStream;
import de.erichseifert.vectorgraphics2d.util.FormattingWriter;
import de.erichseifert.vectorgraphics2d.util.GraphicsUtils;
import de.erichseifert.vectorgraphics2d.util.ImageDataStream;
import de.erichseifert.vectorgraphics2d.util.PageSize;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Paint;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;

final class b
extends SizedDocument {
    private static final Map<Integer, Integer> a = DataUtils.map(new Integer[]{0, 1, 2}, new Integer[]{0, 1, 2});
    private static final Map<Integer, Integer> b = DataUtils.map(new Integer[]{0, 1, 2}, new Integer[]{0, 1, 2});
    private final List<PDFObject> c;
    private final Map<PDFObject, Long> d;
    private final Stream e;
    private d f;
    private final Map<Integer, PDFObject> g;
    private final Stack<GraphicsState> h = new Stack();
    private boolean i;

    public b(CommandSequence object, PageSize object2, boolean bl) {
        super((PageSize)object2, bl);
        this.h.push(new GraphicsState());
        this.c = new LinkedList<PDFObject>();
        this.d = new HashMap<PDFObject, Long>();
        this.g = new HashMap<Integer, PDFObject>();
        this.e = this.b();
        object = object.iterator();
        while (object.hasNext()) {
            object2 = (Command)object.next();
            try {
                object2 = this.a((Command<?>)object2);
                this.e.write((byte[])object2);
                this.e.write("\n".getBytes("ISO-8859-1"));
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
        }
        object = this;
        try {
            object2 = "Q";
            if (((b)object).i) {
                object2 = (String)object2 + "\nQ";
            }
            ((b)object).e.write(((String)object2).getBytes("ISO-8859-1"));
            ((b)object).e.close();
            return;
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
    }

    private GraphicsState a() {
        return this.h.peek();
    }

    private Stream b() {
        Stream.Filter[] filterArray;
        Object object;
        Object object2 = this;
        Object object3 = DataUtils.map(new String[]{"Type"}, new Object[]{"Catalog"});
        object2 = ((b)object2).a((Map<String, Object>)object3);
        Stream.Filter[] filterArray2 = object = new LinkedList();
        object3 = object2;
        object2 = this;
        Map<String, Object> map2 = DataUtils.map(new String[]{"Type", "Kids", "Count"}, new Object[]{"Pages", filterArray2, 1});
        a a2 = super.a(map2);
        ((a)object3).a.put("Pages", a2);
        object3 = object2 = a2;
        object2 = this;
        double d2 = ((SizedDocument)object2).getPageSize().getX() * 2.834645669291339;
        double d3 = ((SizedDocument)object2).getPageSize().getY() * 2.834645669291339;
        double d4 = ((SizedDocument)object2).getPageSize().getWidth() * 2.834645669291339;
        double d5 = ((SizedDocument)object2).getPageSize().getHeight() * 2.834645669291339;
        object3 = DataUtils.map(new String[]{"Type", "Parent", "MediaBox"}, new Object[]{"Page", object3, new double[]{d2, d3, d4, d5}});
        object2 = super.a((Map<String, Object>)object3);
        object.add(object2);
        if (this.isCompressed()) {
            Stream.Filter[] filterArray3 = new Stream.Filter[1];
            filterArray = filterArray3;
            filterArray3[0] = Stream.Filter.FLATE;
        } else {
            filterArray = new Stream.Filter[]{};
        }
        object = filterArray;
        object = new Stream((Stream.Filter)((Object)object));
        this.c.add((PDFObject)object);
        ((a)object2).a.put("Contents", object);
        try {
            object3 = new FormattingWriter((OutputStream)object, "ISO-8859-1", "\n");
            ((FormattingWriter)object3).writeln("q");
            ((FormattingWriter)object3).writeln(this.a(this.a().getColor()));
            ((FormattingWriter)object3).write(2.834645669291339).write(" 0 0 ").write(-2.834645669291339).write(" 0 ").write(this.getPageSize().getHeight() * 2.834645669291339).writeln(" cm");
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        this.f = new d();
        this.c.add(this.f);
        ((a)object2).a.put("Resources", this.f);
        object3 = this.a().getFont();
        object2 = this.f.a((Font)object3);
        float f = ((Font)object3).getSize2D();
        Object object4 = object;
        try {
            FormattingWriter formattingWriter = new FormattingWriter((OutputStream)object4, "ISO-8859-1", "\n");
            formattingWriter.write("/").write((String)object2).write(" ").write(Float.valueOf(f)).writeln(" Tf");
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        return object;
    }

    private a a(Map<String, Object> object) {
        object = new a((Map<String, Object>)object, null, false);
        this.c.add((PDFObject)object);
        return object;
    }

    private a a(Image image) {
        image = GraphicsUtils.toBufferedImage(image);
        int n = ((BufferedImage)image).getWidth();
        int n2 = ((BufferedImage)image).getHeight();
        int n3 = DataUtils.max(((BufferedImage)image).getSampleModel().getSampleSize());
        int n4 = ((BufferedImage)image).getSampleModel().getNumBands();
        String string = n4 == 1 ? "DeviceGray" : "DeviceRGB";
        c c2 = new c();
        String[] stringArray = new String[]{};
        if (this.isCompressed()) {
            c2.a(FlateEncodeStream.class);
            stringArray = new String[]{"FlateDecode"};
        }
        ImageDataStream imageDataStream = new ImageDataStream((BufferedImage)image, ImageDataStream.Interleaving.WITHOUT_ALPHA);
        try {
            DataUtils.transfer(imageDataStream, c2, 1024);
            c2.close();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        int n5 = c2.a().length;
        Object object = DataUtils.map(new String[]{"Type", "Subtype", "Width", "Height", "ColorSpace", "BitsPerComponent", "Length", "Filter"}, new Object[]{"XObject", "Image", n, n2, string, n3, n5, stringArray});
        c c3 = c2;
        Object object2 = object;
        object = this;
        object2 = new a((Map<String, Object>)object2, c3, true);
        ((b)object).c.add((PDFObject)object2);
        object = object2;
        boolean bl = ((BufferedImage)image).getColorModel().hasAlpha();
        if (bl) {
            image = GraphicsUtils.getAlphaImage((BufferedImage)image);
            a a2 = this.a(image);
            boolean bl2 = ((BufferedImage)image).getSampleModel().getSampleSize(0) == 1;
            if (bl2) {
                a2.a.put("ImageMask", true);
                a2.a.remove("ColorSpace");
                ((a)object).a.put("Mask", a2);
            } else {
                ((a)object).a.put("SMask", a2);
            }
        }
        return object;
    }

    @Override
    public final void writeTo(OutputStream closeable) throws IOException {
        Object object;
        closeable = new FormattingWriter((OutputStream)closeable, "ISO-8859-1", "\n");
        ((FormattingWriter)closeable).writeln("%PDF-1.4");
        for (PDFObject pDFObject : this.c) {
            this.d.put(pDFObject, ((FormattingWriter)closeable).tell());
            object = pDFObject instanceof d ? this.a((d)pDFObject) : (Object)(pDFObject instanceof Stream ? this.a((Stream)pDFObject) : this.b(pDFObject));
            ((FormattingWriter)closeable).writeln((byte[])object);
            ((FormattingWriter)closeable).flush();
        }
        long l = ((FormattingWriter)closeable).tell();
        ((FormattingWriter)closeable).writeln("xref");
        ((FormattingWriter)closeable).write(0).write(" ").writeln(this.c.size() + 1);
        ((FormattingWriter)closeable).writeln("%010d %05d f ", 0, 65535);
        object = this.c.iterator();
        while (object.hasNext()) {
            PDFObject pDFObject = (PDFObject)object.next();
            ((FormattingWriter)closeable).writeln("%010d %05d n ", this.d.get(pDFObject), 0);
        }
        ((FormattingWriter)closeable).flush();
        ((FormattingWriter)closeable).writeln("trailer");
        ((FormattingWriter)closeable).writeln(this.a((Object)DataUtils.map(new String[]{"Size", "Root"}, new Object[]{this.c.size() + 1, this.c.get(0)})));
        ((FormattingWriter)closeable).writeln("startxref");
        ((FormattingWriter)closeable).writeln(l);
        ((FormattingWriter)closeable).writeln("%%EOF");
        ((FormattingWriter)closeable).flush();
    }

    private int a(PDFObject pDFObject) {
        int n = this.c.indexOf(pDFObject);
        if (n < 0) {
            throw new IllegalArgumentException("Object " + pDFObject + " is not part of this document.");
        }
        return n + 1;
    }

    private byte[] a(d object) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.write(this.a((PDFObject)object)).write(" ").write(0).writeln(" obj");
            formattingWriter.writeln("<<");
            if (!((d)object).a().isEmpty()) {
                formattingWriter.write("/ProcSet ").writeln(this.a(((d)object).a()));
            }
            if (!((d)object).b().isEmpty()) {
                formattingWriter.write("/Font ").writeln(this.a(((d)object).b()));
            }
            if (((d)object).a.get("ExtGState") != null) {
                formattingWriter.write("/ExtGState ").writeln(this.a(((d)object).a.get("ExtGState")));
            }
            if (((d)object).a.get("XObject") != null) {
                formattingWriter.write("/XObject ").writeln(this.a(((d)object).a.get("XObject")));
            }
            formattingWriter.writeln(">>");
            formattingWriter.write("endobj");
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private byte[] a(Stream object) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.write(this.a((PDFObject)object)).write(" ").write(0).writeln(" obj");
            formattingWriter.writeln(de.erichseifert.vectorgraphics2d.pdf.b.b((Stream)object));
            formattingWriter.write("endobj");
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private static byte[] b(Stream object) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.writeln("<<");
            formattingWriter.write("/Length ").writeln(((Stream)object).a());
            if (((Stream)object).c().contains((Object)Stream.Filter.FLATE)) {
                formattingWriter.writeln("/Filter /FlateDecode");
            }
            formattingWriter.writeln(">>");
            formattingWriter.writeln("stream");
            formattingWriter.writeln(((Stream)object).b());
            formattingWriter.write("endstream");
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private static byte[] a(e object) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.writeln("<<");
            formattingWriter.write("/Type /").writeln(de.erichseifert.vectorgraphics2d.pdf.e.b());
            formattingWriter.write("/Subtype /").writeln(de.erichseifert.vectorgraphics2d.pdf.e.c());
            formattingWriter.write("/Encoding /").writeln(((e)object).a());
            formattingWriter.write("/BaseFont /").writeln(((e)object).d());
            formattingWriter.write(">>");
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private byte[] b(PDFObject object) {
        object = (a)object;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.write(this.a((PDFObject)object)).write(" ").write(0).writeln(" obj");
            if (!((a)object).a.isEmpty()) {
                formattingWriter.writeln(this.a((Object)((a)object).a));
            }
            if (((a)object).b != null && !((a)object).b.b()) {
                if (((a)object).c) {
                    formattingWriter.writeln("stream");
                }
                formattingWriter.writeln(((a)object).b.a());
                if (((a)object).c) {
                    formattingWriter.writeln("endstream");
                }
            }
            formattingWriter.write("endobj");
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private byte[] a(Object entry2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            if (entry2 instanceof String) {
                formattingWriter.write("/").write(entry2.toString());
            } else if (entry2 instanceof float[]) {
                formattingWriter.write(this.a(DataUtils.asList((float[])entry2)));
            } else if (entry2 instanceof double[]) {
                formattingWriter.write(this.a(DataUtils.asList((double[])entry2)));
            } else if (entry2 instanceof Object[]) {
                formattingWriter.write(this.a(Arrays.asList((Object[])entry2)));
            } else if (entry2 instanceof List) {
                entry2 = (List)((Object)entry2);
                formattingWriter.write("[");
                int n = 0;
                entry2 = entry2.iterator();
                while (entry2.hasNext()) {
                    Object e2 = entry2.next();
                    if (n++ > 0) {
                        formattingWriter.write(" ");
                    }
                    formattingWriter.write(this.a(e2));
                }
                formattingWriter.write("]");
            } else if (entry2 instanceof Map) {
                entry2 = (Map)((Object)entry2);
                formattingWriter.writeln("<<");
                for (Map.Entry entry2 : entry2.entrySet()) {
                    String string = entry2.getKey().toString();
                    entry2 = entry2.getValue();
                    formattingWriter.write(this.a(string)).write(" ").writeln(this.a(entry2));
                }
                formattingWriter.write(">>");
            } else if (entry2 instanceof e) {
                formattingWriter.write(de.erichseifert.vectorgraphics2d.pdf.b.a((e)((Object)entry2)));
            } else if (entry2 instanceof PDFObject) {
                entry2 = (PDFObject)((Object)entry2);
                formattingWriter.write(this.a((PDFObject)((Object)entry2))).write(" ").write(0).write(" R");
            } else {
                formattingWriter.write(DataUtils.format(entry2));
            }
            entry2 = (Map.Entry)byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    entry2 = throwable2;
                    throwable = throwable2;
                    throw entry2;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return entry2;
    }

    private byte[] a(Command<?> object) {
        Object object2;
        block41: {
            object2 = new byte[]{};
            if (object instanceof Group) {
                object = (Group)object;
                object2 = (List)((Command)object).getValue();
                object = this;
                for (Command byteArrayOutputStream2 : object2) {
                    Command byteArrayOutputStream2;
                    if (byteArrayOutputStream2 instanceof SetHintCommand) {
                        SetHintCommand iOException = (SetHintCommand)byteArrayOutputStream2;
                        super.a().getHints().put(iOException.getKey(), iOException.getValue());
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof SetBackgroundCommand) {
                        SetBackgroundCommand byteArrayOutputStream3 = (SetBackgroundCommand)byteArrayOutputStream2;
                        super.a().setBackground((Color)byteArrayOutputStream3.getValue());
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof SetColorCommand) {
                        SetColorCommand iOException = (SetColorCommand)byteArrayOutputStream2;
                        super.a().setColor((Color)iOException.getValue());
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof SetPaintCommand) {
                        SetPaintCommand image = (SetPaintCommand)byteArrayOutputStream2;
                        super.a().setPaint((Paint)image.getValue());
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof SetStrokeCommand) {
                        SetStrokeCommand setStrokeCommand = (SetStrokeCommand)byteArrayOutputStream2;
                        super.a().setStroke((Stroke)setStrokeCommand.getValue());
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof SetFontCommand) {
                        SetFontCommand setFontCommand = (SetFontCommand)byteArrayOutputStream2;
                        super.a().setFont((Font)setFontCommand.getValue());
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof SetTransformCommand) {
                        throw new UnsupportedOperationException("The PDF format has no means of setting the transformation matrix.");
                    }
                    if (byteArrayOutputStream2 instanceof AffineTransformCommand) {
                        AffineTransformCommand affineTransformCommand = (AffineTransformCommand)byteArrayOutputStream2;
                        AffineTransform affineTransform = super.a().getTransform();
                        AffineTransform affineTransform2 = (AffineTransform)affineTransformCommand.getValue();
                        affineTransform.concatenate(affineTransform2);
                        super.a().setTransform(affineTransform);
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof SetClipCommand) {
                        SetClipCommand setClipCommand = (SetClipCommand)byteArrayOutputStream2;
                        super.a().setClip((Shape)setClipCommand.getValue());
                        continue;
                    }
                    if (byteArrayOutputStream2 instanceof CreateCommand) {
                        try {
                            ((b)object).h.push((GraphicsState)super.a().clone());
                        }
                        catch (CloneNotSupportedException cloneNotSupportedException) {
                            CloneNotSupportedException cloneNotSupportedException2 = cloneNotSupportedException;
                            cloneNotSupportedException.printStackTrace();
                        }
                        continue;
                    }
                    if (!(byteArrayOutputStream2 instanceof DisposeCommand)) continue;
                    ((b)object).h.pop();
                }
                object2 = this.a(this.a(), this.f, !this.i);
                this.i = true;
            } else {
                if (object instanceof DrawShapeCommand) {
                    object = (DrawShapeCommand)object;
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Throwable throwable = null;
                        try {
                            byteArrayOutputStream.write(this.a((Shape)((Command)object).getValue()));
                            byteArrayOutputStream.write(this.a(" S"));
                            object2 = byteArrayOutputStream.toByteArray();
                        }
                        catch (Throwable throwable2) {
                            try {
                                object = throwable2;
                                throwable = throwable2;
                                throw object;
                            }
                            catch (Throwable throwable3) {
                                if (throwable != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    }
                                    catch (Throwable throwable4) {
                                        throwable.addSuppressed(throwable4);
                                    }
                                } else {
                                    byteArrayOutputStream.close();
                                }
                                throw throwable3;
                            }
                        }
                        byteArrayOutputStream.close();
                        break block41;
                    }
                    catch (IOException iOException) {
                        throw new IllegalStateException(iOException);
                    }
                }
                if (object instanceof FillShapeCommand) {
                    object = (FillShapeCommand)object;
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Throwable throwable = null;
                        try {
                            byteArrayOutputStream.write(this.a((Shape)((Command)object).getValue()));
                            byteArrayOutputStream.write(this.a(" f"));
                            object2 = byteArrayOutputStream.toByteArray();
                        }
                        catch (Throwable throwable3) {
                            try {
                                object = throwable3;
                                throwable = throwable3;
                                throw object;
                            }
                            catch (Throwable throwable6) {
                                if (throwable != null) {
                                    try {
                                        byteArrayOutputStream.close();
                                    }
                                    catch (Throwable throwable7) {
                                        throwable.addSuppressed(throwable7);
                                    }
                                } else {
                                    byteArrayOutputStream.close();
                                }
                                throw throwable6;
                            }
                        }
                        byteArrayOutputStream.close();
                        break block41;
                    }
                    catch (IOException iOException) {
                        throw new IllegalStateException(iOException);
                    }
                }
                if (object instanceof DrawStringCommand) {
                    object = (DrawStringCommand)object;
                    object2 = de.erichseifert.vectorgraphics2d.pdf.b.a((String)((Command)object).getValue(), ((DrawStringCommand)object).getX(), ((DrawStringCommand)object).getY());
                } else if (object instanceof DrawImageCommand) {
                    Image image = (Image)((Command)(object = (DrawImageCommand)object)).getValue();
                    PDFObject pDFObject = this.g.get(image.hashCode());
                    if (pDFObject == null) {
                        pDFObject = this.a(image);
                        this.g.put(image.hashCode(), pDFObject);
                    }
                    object2 = de.erichseifert.vectorgraphics2d.pdf.b.a(pDFObject, ((DrawImageCommand)object).getX(), ((DrawImageCommand)object).getY(), ((DrawImageCommand)object).getWidth(), ((DrawImageCommand)object).getHeight(), this.f);
                }
            }
        }
        return object2;
    }

    private byte[] a(Color object) {
        Object[] objectArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            if (((Color)object).getColorSpace().getType() == 9) {
                objectArray = ((Color)object).getComponents(null);
                byte[] byArray = this.a(Float.valueOf(objectArray[0]));
                object = this.a(Float.valueOf(objectArray[1]));
                byte[] byArray2 = this.a(Float.valueOf(objectArray[2]));
                objectArray = this.a(Float.valueOf(objectArray[3]));
                formattingWriter.write(byArray).write(" ").write((byte[])object).write(" ").write(byArray2).write(" ").write((byte[])objectArray).write(" k ");
                formattingWriter.write(byArray).write(" ").write((byte[])object).write(" ").write(byArray2).write(" ").write((byte[])objectArray).write(" K");
            } else {
                objectArray = this.a((double)((Color)object).getRed() / 255.0);
                byte[] byArray = this.a((double)((Color)object).getGreen() / 255.0);
                object = this.a((double)((Color)object).getBlue() / 255.0);
                formattingWriter.write((byte[])objectArray).write(" ").write(byArray).write(" ").write((byte[])object).write(" rg ");
                formattingWriter.write((byte[])objectArray).write(" ").write(byArray).write(" ").write((byte[])object).write(" RG");
            }
            objectArray = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    Throwable throwable3 = throwable2;
                    throwable = throwable2;
                    throw throwable3;
                }
                catch (Throwable throwable4) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable5) {
                            throwable.addSuppressed(throwable5);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable4;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return objectArray;
    }

    private byte[] a(Shape object) {
        byte[] byArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            object = object.getPathIterator(null);
            double[] dArray = new double[6];
            double[] dArray2 = new double[2];
            int n = 0;
            while (!object.isDone()) {
                if (n > 0) {
                    formattingWriter.write(" ");
                }
                int n2 = object.currentSegment(dArray);
                switch (n2) {
                    case 0: {
                        formattingWriter.write(this.a(dArray[0])).write(" ").write(this.a(dArray[1])).write(" m");
                        dArray2[0] = dArray[0];
                        dArray2[1] = dArray[1];
                        break;
                    }
                    case 1: {
                        formattingWriter.write(this.a(dArray[0])).write(" ").write(this.a(dArray[1])).write(" l");
                        dArray2[0] = dArray[0];
                        dArray2[1] = dArray[1];
                        break;
                    }
                    case 3: {
                        formattingWriter.write(this.a(dArray[0])).write(" ").write(this.a(dArray[1])).write(" ").write(this.a(dArray[2])).write(" ").write(this.a(dArray[3])).write(" ").write(this.a(dArray[4])).write(" ").write(this.a(dArray[5])).write(" c");
                        dArray2[0] = dArray[4];
                        dArray2[1] = dArray[5];
                        break;
                    }
                    case 2: {
                        double d2 = dArray2[0] + 0.6666666666666666 * (dArray[0] - dArray2[0]);
                        double d3 = dArray2[1] + 0.6666666666666666 * (dArray[1] - dArray2[1]);
                        double d4 = dArray[0] + 0.3333333333333333 * (dArray[2] - dArray[0]);
                        double d5 = dArray[1] + 0.3333333333333333 * (dArray[3] - dArray[1]);
                        double d6 = dArray[2];
                        double d7 = dArray[3];
                        formattingWriter.write(this.a(d2)).write(" ").write(this.a(d3)).write(" ").write(this.a(d4)).write(" ").write(this.a(d5)).write(" ").write(this.a(d6)).write(" ").write(this.a(d7)).write(" c");
                        dArray2[0] = d6;
                        dArray2[1] = d7;
                        break;
                    }
                    case 4: {
                        formattingWriter.write("h");
                        break;
                    }
                    default: {
                        throw new IllegalStateException("Unknown path operation.");
                    }
                }
                ++n;
                object.next();
            }
            byArray = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return byArray;
    }

    private byte[] a(GraphicsState graphicsState, d d2, boolean bl) {
        byte[] byArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            if (!bl) {
                formattingWriter.writeln("Q");
            }
            formattingWriter.writeln("q");
            if (!graphicsState.getColor().equals(GraphicsState.DEFAULT_COLOR)) {
                if (graphicsState.getColor().getAlpha() != GraphicsState.DEFAULT_COLOR.getAlpha()) {
                    double d3 = (double)graphicsState.getColor().getAlpha() / 255.0;
                    String string = d2.a(d3);
                    formattingWriter.write("/").write(string).writeln(" gs");
                }
                formattingWriter.writeln(this.a(graphicsState.getColor()));
            }
            if (!graphicsState.getTransform().equals(GraphicsState.DEFAULT_TRANSFORM)) {
                formattingWriter.write(de.erichseifert.vectorgraphics2d.pdf.b.a(graphicsState.getTransform())).writeln(" cm");
            }
            if (!graphicsState.getStroke().equals(GraphicsState.DEFAULT_STROKE)) {
                formattingWriter.writeln(this.a(graphicsState.getStroke()));
            }
            if (graphicsState.getClip() != GraphicsState.DEFAULT_CLIP) {
                formattingWriter.write(this.a(graphicsState.getClip())).writeln(" W n");
            }
            if (!graphicsState.getFont().equals(GraphicsState.DEFAULT_FONT)) {
                Font font = graphicsState.getFont();
                String string = d2.a(font);
                float f = font.getSize2D();
                formattingWriter.write("/").write(string).write(" ").write(Float.valueOf(f)).writeln(" Tf");
            }
            byArray = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    Throwable throwable3 = throwable2;
                    throwable = throwable2;
                    throw throwable3;
                }
                catch (Throwable throwable4) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable5) {
                            throwable.addSuppressed(throwable5);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable4;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return byArray;
    }

    private byte[] a(Stroke object) {
        if (!(object instanceof BasicStroke)) {
            throw new UnsupportedOperationException("Only BasicStroke objects are supported.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            BasicStroke basicStroke = (BasicStroke)GraphicsState.DEFAULT_STROKE;
            object = (BasicStroke)object;
            if (((BasicStroke)object).getLineWidth() != basicStroke.getLineWidth()) {
                formattingWriter.write(Float.valueOf(((BasicStroke)object).getLineWidth())).writeln(" w");
            }
            if (((BasicStroke)object).getLineJoin() == 0 && ((BasicStroke)object).getMiterLimit() != basicStroke.getMiterLimit()) {
                formattingWriter.write(Float.valueOf(((BasicStroke)object).getMiterLimit())).writeln(" M");
            }
            if (((BasicStroke)object).getLineJoin() != basicStroke.getLineJoin()) {
                formattingWriter.write(b.get(((BasicStroke)object).getLineJoin())).writeln(" j");
            }
            if (((BasicStroke)object).getEndCap() != basicStroke.getEndCap()) {
                formattingWriter.write(a.get(((BasicStroke)object).getEndCap())).writeln(" J");
            }
            if (((BasicStroke)object).getDashArray() != basicStroke.getDashArray()) {
                if (((BasicStroke)object).getDashArray() != null) {
                    formattingWriter.write(this.a(((BasicStroke)object).getDashArray())).write(" ").write(Float.valueOf(((BasicStroke)object).getDashPhase())).writeln(" d");
                } else {
                    formattingWriter.writeln();
                    formattingWriter.writeln("[] 0 d");
                }
            }
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    Throwable throwable3 = throwable2;
                    throwable = throwable2;
                    throw throwable3;
                }
                catch (Throwable throwable4) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable5) {
                            throwable.addSuppressed(throwable5);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable4;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private static byte[] a(AffineTransform affineTransform) {
        double[] dArray = new double[6];
        affineTransform.getMatrix(dArray);
        try {
            return DataUtils.join(" ", dArray).getBytes("ISO-8859-1");
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return null;
        }
    }

    private static byte[] a(String object, double d2, double d3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.write("q 1 0 0 -1 ").write(d2).write(" ").write(d3).write(" cm BT ").write(de.erichseifert.vectorgraphics2d.pdf.b.a((String)object)).write(" Tj ET Q");
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private static byte[] a(String object) {
        object = ((String)object).replaceAll("\\\\", "\\\\\\\\").replaceAll("\t", "\\\\t").replaceAll("\b", "\\\\b").replaceAll("\f", "\\\\f").replaceAll("\\(", "\\\\(").replaceAll("\\)", "\\\\)").replaceAll("[\r\n]", "");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter(byteArrayOutputStream, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.write("(").write((String)object).write(")");
            object = byteArrayOutputStream.toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }

    private static byte[] a(PDFObject object, double d2, double d3, double d4, double d5, d object2) {
        object = ((d)object2).a((PDFObject)object);
        object2 = new ByteArrayOutputStream();
        FormattingWriter formattingWriter = new FormattingWriter((OutputStream)object2, "ISO-8859-1", "\n");
        Throwable throwable = null;
        try {
            formattingWriter.write("q ").write(d4).write(" 0 0 ").write(d5).write(" ").write(d2).write(" ").write(d3).write(" cm 1 0 0 -1 0 1 cm /").write((String)object).write(" Do Q");
            object = ((ByteArrayOutputStream)object2).toByteArray();
        }
        catch (Throwable throwable2) {
            try {
                try {
                    object = throwable2;
                    throwable = throwable2;
                    throw object;
                }
                catch (Throwable throwable3) {
                    if (throwable != null) {
                        try {
                            formattingWriter.close();
                        }
                        catch (Throwable throwable4) {
                            throwable.addSuppressed(throwable4);
                        }
                    } else {
                        formattingWriter.close();
                    }
                    throw throwable3;
                }
            }
            catch (IOException iOException) {
                return null;
            }
        }
        formattingWriter.close();
        return object;
    }
}

