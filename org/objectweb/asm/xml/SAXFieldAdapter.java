/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.xml.SAXAdapter;
import org.objectweb.asm.xml.SAXAnnotationAdapter;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;

public class SAXFieldAdapter
extends SAXAdapter
implements FieldVisitor {
    public SAXFieldAdapter(ContentHandler contentHandler, Attributes attributes) {
        super(contentHandler);
        this.addStart("field", attributes);
    }

    public AnnotationVisitor visitAnnotation(String string, boolean bl) {
        return new SAXAnnotationAdapter(this.getContentHandler(), "annotation", bl ? 1 : -1, null, string);
    }

    public void visitEnd() {
        this.addEnd("field");
    }
}

