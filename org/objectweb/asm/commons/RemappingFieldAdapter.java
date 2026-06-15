/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.commons.RemappingAnnotationAdapter;

public class RemappingFieldAdapter
implements FieldVisitor {
    private final FieldVisitor fv;
    private final Remapper remapper;

    public RemappingFieldAdapter(FieldVisitor fieldVisitor, Remapper remapper) {
        this.fv = fieldVisitor;
        this.remapper = remapper;
    }

    public AnnotationVisitor visitAnnotation(String string, boolean bl) {
        AnnotationVisitor annotationVisitor = this.fv.visitAnnotation(this.remapper.mapDesc(string), bl);
        return annotationVisitor == null ? null : new RemappingAnnotationAdapter(annotationVisitor, this.remapper);
    }

    public void visitAttribute(Attribute attribute) {
        this.fv.visitAttribute(attribute);
    }

    public void visitEnd() {
        this.fv.visitEnd();
    }
}

