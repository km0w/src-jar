/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.xml.ASMContentHandler;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;

public abstract class ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    protected ASMContentHandler$Rule(ASMContentHandler aSMContentHandler) {
        this.this$0 = aSMContentHandler;
    }

    public void begin(String string, Attributes attributes) throws SAXException {
    }

    public void end(String string) {
    }

    protected final Object getValue(String string, String string2) throws SAXException {
        Object object = null;
        if (string2 != null) {
            if ("Ljava/lang/String;".equals(string)) {
                object = this.decode(string2);
            } else if ("Ljava/lang/Integer;".equals(string) || "I".equals(string) || "S".equals(string) || "B".equals(string) || "C".equals(string) || "Z".equals(string)) {
                object = new Integer(string2);
            } else if ("Ljava/lang/Short;".equals(string)) {
                object = new Short(string2);
            } else if ("Ljava/lang/Byte;".equals(string)) {
                object = new Byte(string2);
            } else if ("Ljava/lang/Character;".equals(string)) {
                object = new Character(this.decode(string2).charAt(0));
            } else if ("Ljava/lang/Boolean;".equals(string)) {
                object = Boolean.valueOf(string2);
            } else if ("Ljava/lang/Long;".equals(string) || "J".equals(string)) {
                object = new Long(string2);
            } else if ("Ljava/lang/Float;".equals(string) || "F".equals(string)) {
                object = new Float(string2);
            } else if ("Ljava/lang/Double;".equals(string) || "D".equals(string)) {
                object = new Double(string2);
            } else if (Type.getDescriptor(ASMContentHandler.class$org$objectweb$asm$Type == null ? (ASMContentHandler.class$org$objectweb$asm$Type = ASMContentHandler.class$("org.objectweb.asm.Type")) : ASMContentHandler.class$org$objectweb$asm$Type).equals(string)) {
                object = Type.getType(string2);
            } else {
                throw new SAXException("Invalid value:" + string2 + " desc:" + string + " ctx:" + this);
            }
        }
        return object;
    }

    private final String decode(String string) throws SAXException {
        StringBuffer stringBuffer = new StringBuffer(string.length());
        try {
            for (int j = 0; j < string.length(); ++j) {
                char c2 = string.charAt(j);
                if (c2 == '\\') {
                    if ((c2 = string.charAt(++j)) == '\\') {
                        stringBuffer.append('\\');
                        continue;
                    }
                    stringBuffer.append((char)Integer.parseInt(string.substring(++j, j + 4), 16));
                    j += 3;
                    continue;
                }
                stringBuffer.append(c2);
            }
        }
        catch (RuntimeException runtimeException) {
            throw new SAXException(runtimeException);
        }
        return stringBuffer.toString();
    }

    protected final Label getLabel(Object object) {
        Label label = (Label)this.this$0.labels.get(object);
        if (label == null) {
            label = new Label();
            this.this$0.labels.put(object, label);
        }
        return label;
    }

    protected final MethodVisitor getCodeVisitor() {
        return (MethodVisitor)this.this$0.peek();
    }

    protected final int getAccess(String string) {
        int n = 0;
        if (string.indexOf("public") != -1) {
            n |= 1;
        }
        if (string.indexOf("private") != -1) {
            n |= 2;
        }
        if (string.indexOf("protected") != -1) {
            n |= 4;
        }
        if (string.indexOf("static") != -1) {
            n |= 8;
        }
        if (string.indexOf("final") != -1) {
            n |= 0x10;
        }
        if (string.indexOf("super") != -1) {
            n |= 0x20;
        }
        if (string.indexOf("synchronized") != -1) {
            n |= 0x20;
        }
        if (string.indexOf("volatile") != -1) {
            n |= 0x40;
        }
        if (string.indexOf("bridge") != -1) {
            n |= 0x40;
        }
        if (string.indexOf("varargs") != -1) {
            n |= 0x80;
        }
        if (string.indexOf("transient") != -1) {
            n |= 0x80;
        }
        if (string.indexOf("native") != -1) {
            n |= 0x100;
        }
        if (string.indexOf("interface") != -1) {
            n |= 0x200;
        }
        if (string.indexOf("abstract") != -1) {
            n |= 0x400;
        }
        if (string.indexOf("strict") != -1) {
            n |= 0x800;
        }
        if (string.indexOf("synthetic") != -1) {
            n |= 0x1000;
        }
        if (string.indexOf("annotation") != -1) {
            n |= 0x2000;
        }
        if (string.indexOf("enum") != -1) {
            n |= 0x4000;
        }
        if (string.indexOf("deprecated") != -1) {
            n |= 0x20000;
        }
        return n;
    }
}

