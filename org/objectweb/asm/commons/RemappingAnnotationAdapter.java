/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.commons.Remapper;

public class RemappingAnnotationAdapter
implements AnnotationVisitor {
    private final AnnotationVisitor av;
    private final Remapper renamer;

    public RemappingAnnotationAdapter(AnnotationVisitor annotationVisitor, Remapper remapper) {
        this.av = annotationVisitor;
        this.renamer = remapper;
    }

    public void visit(String string, Object object) {
        this.av.visit(string, this.renamer.mapValue(object));
    }

    public void visitEnum(String string, String string2, String string3) {
        this.av.visitEnum(string, this.renamer.mapDesc(string2), string3);
    }

    public AnnotationVisitor visitAnnotation(String string, String string2) {
        AnnotationVisitor annotationVisitor = this.av.visitAnnotation(string, this.renamer.mapDesc(string2));
        return annotationVisitor == null ? null : (annotationVisitor == this.av ? this : new RemappingAnnotationAdapter(annotationVisitor, this.renamer));
    }

    public AnnotationVisitor visitArray(String string) {
        AnnotationVisitor annotationVisitor = this.av.visitArray(string);
        return annotationVisitor == null ? null : (annotationVisitor == this.av ? this : new RemappingAnnotationAdapter(annotationVisitor, this.renamer));
    }

    public void visitEnd() {
        this.av.visitEnd();
    }
}

