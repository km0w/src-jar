/*
 * Decompiled with CFR 0.152.
 */
package com.ibm.icu.impl;

import com.ibm.icu.impl.Utility;
import com.ibm.icu.util.Freezable;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public class Row<C0, C1, C2, C3, C4>
implements Comparable,
Cloneable,
Freezable<Row<C0, C1, C2, C3, C4>> {
    protected Object[] items;
    protected boolean frozen;

    public static <C0, C1> R2<C0, C1> of(C0 p0, C1 p1) {
        return new R2<C0, C1>(p0, p1);
    }

    public static <C0, C1, C2> R3<C0, C1, C2> of(C0 p0, C1 p1, C2 p2) {
        return new R3<C0, C1, C2>(p0, p1, p2);
    }

    public static <C0, C1, C2, C3> R4<C0, C1, C2, C3> of(C0 p0, C1 p1, C2 p2, C3 p3) {
        return new R4<C0, C1, C2, C3>(p0, p1, p2, p3);
    }

    public static <C0, C1, C2, C3, C4> R5<C0, C1, C2, C3, C4> of(C0 p0, C1 p1, C2 p2, C3 p3, C4 p4) {
        return new R5<C0, C1, C2, C3, C4>(p0, p1, p2, p3, p4);
    }

    public Row<C0, C1, C2, C3, C4> set0(C0 item) {
        return this.set(0, item);
    }

    public C0 get0() {
        return (C0)this.items[0];
    }

    public Row<C0, C1, C2, C3, C4> set1(C1 item) {
        return this.set(1, item);
    }

    public C1 get1() {
        return (C1)this.items[1];
    }

    public Row<C0, C1, C2, C3, C4> set2(C2 item) {
        return this.set(2, item);
    }

    public C2 get2() {
        return (C2)this.items[2];
    }

    public Row<C0, C1, C2, C3, C4> set3(C3 item) {
        return this.set(3, item);
    }

    public C3 get3() {
        return (C3)this.items[3];
    }

    public Row<C0, C1, C2, C3, C4> set4(C4 item) {
        return this.set(4, item);
    }

    public C4 get4() {
        return (C4)this.items[4];
    }

    protected Row<C0, C1, C2, C3, C4> set(int i2, Object item) {
        if (this.frozen) {
            throw new UnsupportedOperationException("Attempt to modify frozen object");
        }
        this.items[i2] = item;
        return this;
    }

    public int hashCode() {
        int sum = this.items.length;
        for (Object item : this.items) {
            sum = sum * 37 + Utility.checkHash(item);
        }
        return sum;
    }

    public boolean equals(Object other) {
        if (other == null) {
            return false;
        }
        if (this == other) {
            return true;
        }
        try {
            Row that = (Row)other;
            if (this.items.length != that.items.length) {
                return false;
            }
            int i2 = 0;
            for (Object item : this.items) {
                if (Utility.objectEquals(item, that.items[i2++])) continue;
                return false;
            }
            return true;
        }
        catch (Exception e2) {
            return false;
        }
    }

    public int compareTo(Object other) {
        Row that = (Row)other;
        int result2 = this.items.length - that.items.length;
        if (result2 != 0) {
            return result2;
        }
        int i2 = 0;
        for (Object item : this.items) {
            if ((result2 = Utility.checkCompare((Comparable)item, (Comparable)that.items[i2++])) == 0) continue;
            return result2;
        }
        return 0;
    }

    public String toString() {
        StringBuilder result2 = new StringBuilder("[");
        boolean first2 = true;
        for (Object item : this.items) {
            if (first2) {
                first2 = false;
            } else {
                result2.append(", ");
            }
            result2.append(item);
        }
        return result2.append("]").toString();
    }

    @Override
    public boolean isFrozen() {
        return this.frozen;
    }

    @Override
    public Row<C0, C1, C2, C3, C4> freeze() {
        this.frozen = true;
        return this;
    }

    public Object clone() {
        if (this.frozen) {
            return this;
        }
        try {
            Row result2 = (Row)super.clone();
            this.items = (Object[])this.items.clone();
            return result2;
        }
        catch (CloneNotSupportedException e2) {
            return null;
        }
    }

    @Override
    public Row<C0, C1, C2, C3, C4> cloneAsThawed() {
        try {
            Row result2 = (Row)super.clone();
            this.items = (Object[])this.items.clone();
            result2.frozen = false;
            return result2;
        }
        catch (CloneNotSupportedException e2) {
            return null;
        }
    }

    /*
     * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
     */
    public static class R5<C0, C1, C2, C3, C4>
    extends Row<C0, C1, C2, C3, C4> {
        public R5(C0 a2, C1 b2, C2 c2, C3 d2, C4 e2) {
            this.items = new Object[]{a2, b2, c2, d2, e2};
        }
    }

    /*
     * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
     */
    public static class R4<C0, C1, C2, C3>
    extends Row<C0, C1, C2, C3, C3> {
        public R4(C0 a2, C1 b2, C2 c2, C3 d2) {
            this.items = new Object[]{a2, b2, c2, d2};
        }
    }

    /*
     * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
     */
    public static class R3<C0, C1, C2>
    extends Row<C0, C1, C2, C2, C2> {
        public R3(C0 a2, C1 b2, C2 c2) {
            this.items = new Object[]{a2, b2, c2};
        }
    }

    /*
     * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
     */
    public static class R2<C0, C1>
    extends Row<C0, C1, C1, C1, C1> {
        public R2(C0 a2, C1 b2) {
            this.items = new Object[]{a2, b2};
        }
    }
}

