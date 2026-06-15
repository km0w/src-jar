/*
 * Decompiled with CFR 0.152.
 */
package org.objectweb.asm.commons;

import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import org.objectweb.asm.ClassAdapter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.commons.SerialVersionUIDAdder$Item;

public class SerialVersionUIDAdder
extends ClassAdapter {
    protected boolean computeSVUID;
    protected boolean hasSVUID;
    protected int access;
    protected String name;
    protected String[] interfaces;
    protected Collection svuidFields = new ArrayList();
    protected boolean hasStaticInitializer;
    protected Collection svuidConstructors = new ArrayList();
    protected Collection svuidMethods = new ArrayList();

    public SerialVersionUIDAdder(ClassVisitor classVisitor) {
        super(classVisitor);
    }

    public void visit(int n, int n2, String string, String string2, String string3, String[] stringArray) {
        boolean bl = this.computeSVUID = (n2 & 0x200) == 0;
        if (this.computeSVUID) {
            this.name = string;
            this.access = n2;
            this.interfaces = stringArray;
        }
        super.visit(n, n2, string, string2, string3, stringArray);
    }

    public MethodVisitor visitMethod(int n, String string, String string2, String string3, String[] stringArray) {
        if (this.computeSVUID) {
            if ("<clinit>".equals(string)) {
                this.hasStaticInitializer = true;
            }
            int n2 = n & 0xD3F;
            if ((n & 2) == 0) {
                if ("<init>".equals(string)) {
                    this.svuidConstructors.add(new SerialVersionUIDAdder$Item(string, n2, string2));
                } else if (!"<clinit>".equals(string)) {
                    this.svuidMethods.add(new SerialVersionUIDAdder$Item(string, n2, string2));
                }
            }
        }
        return this.cv.visitMethod(n, string, string2, string3, stringArray);
    }

    public FieldVisitor visitField(int n, String string, String string2, String string3, Object object) {
        if (this.computeSVUID) {
            if ("serialVersionUID".equals(string)) {
                this.computeSVUID = false;
                this.hasSVUID = true;
            }
            if ((n & 2) == 0 || (n & 0x88) == 0) {
                int n2 = n & 0xDF;
                this.svuidFields.add(new SerialVersionUIDAdder$Item(string, n2, string2));
            }
        }
        return super.visitField(n, string, string2, string3, object);
    }

    public void visitInnerClass(String string, String string2, String string3, int n) {
        if (this.name != null && this.name.equals(string)) {
            this.access = n;
        }
        super.visitInnerClass(string, string2, string3, n);
    }

    public void visitEnd() {
        if (this.computeSVUID && !this.hasSVUID) {
            try {
                this.cv.visitField(24, "serialVersionUID", "J", null, new Long(this.computeSVUID()));
            }
            catch (Throwable throwable) {
                throw new RuntimeException("Error while computing SVUID for " + this.name, throwable);
            }
        }
        super.visitEnd();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected long computeSVUID() throws IOException {
        FilterOutputStream filterOutputStream = null;
        long l = 0L;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            filterOutputStream = new DataOutputStream(byteArrayOutputStream);
            ((DataOutputStream)filterOutputStream).writeUTF(this.name.replace('/', '.'));
            ((DataOutputStream)filterOutputStream).writeInt(this.access & 0x611);
            Arrays.sort(this.interfaces);
            for (int j = 0; j < this.interfaces.length; ++j) {
                ((DataOutputStream)filterOutputStream).writeUTF(this.interfaces[j].replace('/', '.'));
            }
            SerialVersionUIDAdder.writeItems(this.svuidFields, (DataOutput)((Object)filterOutputStream), false);
            if (this.hasStaticInitializer) {
                ((DataOutputStream)filterOutputStream).writeUTF("<clinit>");
                ((DataOutputStream)filterOutputStream).writeInt(8);
                ((DataOutputStream)filterOutputStream).writeUTF("()V");
            }
            SerialVersionUIDAdder.writeItems(this.svuidConstructors, (DataOutput)((Object)filterOutputStream), true);
            SerialVersionUIDAdder.writeItems(this.svuidMethods, (DataOutput)((Object)filterOutputStream), true);
            ((DataOutputStream)filterOutputStream).flush();
            byte[] byArray = this.computeSHAdigest(byteArrayOutputStream.toByteArray());
            for (int j = Math.min(byArray.length, 8) - 1; j >= 0; --j) {
                l = l << 8 | (long)(byArray[j] & 0xFF);
            }
        }
        finally {
            if (filterOutputStream != null) {
                filterOutputStream.close();
            }
        }
        return l;
    }

    protected byte[] computeSHAdigest(byte[] byArray) {
        try {
            return MessageDigest.getInstance("SHA").digest(byArray);
        }
        catch (Exception exception) {
            throw new UnsupportedOperationException(exception.toString());
        }
    }

    private static void writeItems(Collection collection, DataOutput dataOutput, boolean bl) throws IOException {
        int n = collection.size();
        Object[] objectArray = collection.toArray(new SerialVersionUIDAdder$Item[n]);
        Arrays.sort(objectArray);
        for (int j = 0; j < n; ++j) {
            dataOutput.writeUTF(((SerialVersionUIDAdder$Item)objectArray[j]).name);
            dataOutput.writeInt(((SerialVersionUIDAdder$Item)objectArray[j]).access);
            dataOutput.writeUTF(bl ? ((SerialVersionUIDAdder$Item)objectArray[j]).desc.replace('/', '.') : ((SerialVersionUIDAdder$Item)objectArray[j]).desc);
        }
    }
}

