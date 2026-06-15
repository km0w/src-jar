/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.xml;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.xml.ASMContentHandler;
import org.objectweb.asm.xml.ASMContentHandler$Rule;
import org.xml.sax.Attributes;

final class ASMContentHandler$AnnotationValueEnumRule
extends ASMContentHandler$Rule {
    private final /* synthetic */ ASMContentHandler this$0;

    ASMContentHandler$AnnotationValueEnumRule(ASMContentHandler aSMContentHandler) {
        super(aSMContentHandler);
        this.this$0 = aSMContentHandler;
    }

    public void begin(String string, Attributes attributes) {
        AnnotationVisitor annotationVisitor = (AnnotationVisitor)this.this$0.peek();
        if (annotationVisitor != null) {
            annotationVisitor.visitEnum(attributes.getValue("name"), attributes.getValue("desc"), attributes.getValue("value"));
        }
    }
}

