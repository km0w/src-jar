/*
 * Decompiled with CFR 0.152.
 */
package lombok.launch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class ClassFileMetaData {
    private static final byte UTF8 = 1;
    private static final byte INTEGER = 3;
    private static final byte FLOAT = 4;
    private static final byte LONG = 5;
    private static final byte DOUBLE = 6;
    private static final byte CLASS = 7;
    private static final byte STRING = 8;
    private static final byte FIELD = 9;
    private static final byte METHOD = 10;
    private static final byte INTERFACE_METHOD = 11;
    private static final byte NAME_TYPE = 12;
    private static final byte METHOD_HANDLE = 15;
    private static final byte METHOD_TYPE = 16;
    private static final byte DYNAMIC = 17;
    private static final byte INVOKE_DYNAMIC = 18;
    private static final byte MODULE = 19;
    private static final byte PACKAGE = 20;
    private static final int NOT_FOUND = -1;
    private static final int START_OF_CONSTANT_POOL = 8;
    private final byte[] byteCode;
    private final int maxPoolSize;
    private final int[] offsets;
    private final byte[] types;
    private final String[] utf8s;
    private final int endOfPool;

    public ClassFileMetaData(byte[] byteCode) {
        this.byteCode = byteCode;
        this.maxPoolSize = this.readValue(8);
        this.offsets = new int[this.maxPoolSize];
        this.types = new byte[this.maxPoolSize];
        this.utf8s = new String[this.maxPoolSize];
        int position = 10;
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            byte type;
            this.types[i2] = type = byteCode[position];
            this.offsets[i2] = ++position;
            switch (type) {
                case 1: {
                    int length = this.readValue(position);
                    this.utf8s[i2] = this.decodeString(position += 2, length);
                    position += length;
                    break;
                }
                case 7: 
                case 8: 
                case 16: 
                case 19: 
                case 20: {
                    position += 2;
                    break;
                }
                case 15: {
                    position += 3;
                    break;
                }
                case 3: 
                case 4: 
                case 9: 
                case 10: 
                case 11: 
                case 12: 
                case 17: 
                case 18: {
                    position += 4;
                    break;
                }
                case 5: 
                case 6: {
                    position += 8;
                    ++i2;
                    break;
                }
                case 0: {
                    break;
                }
                default: {
                    throw new AssertionError((Object)("Unknown constant pool type " + type));
                }
            }
            ++i2;
        }
        this.endOfPool = position;
    }

    private String decodeString(int pos, int size) {
        int end = pos + size;
        char[] result2 = new char[size];
        int length = 0;
        while (pos < end) {
            int y;
            int x;
            int first2;
            if ((first2 = this.byteCode[pos++] & 0xFF) < 128) {
                result2[length++] = (char)first2;
                continue;
            }
            if ((first2 & 0xE0) == 192) {
                x = (first2 & 0x1F) << 6;
                y = this.byteCode[pos++] & 0x3F;
                result2[length++] = (char)(x | y);
                continue;
            }
            x = (first2 & 0xF) << 12;
            y = (this.byteCode[pos++] & 0x3F) << 6;
            int z = this.byteCode[pos++] & 0x3F;
            result2[length++] = (char)(x | y | z);
        }
        return new String(result2, 0, length);
    }

    public int[] getOffsets(byte type) {
        int[] out = new int[this.types.length];
        int ptr = 0;
        int i2 = 0;
        while (i2 < this.types.length) {
            if (this.types[i2] == type) {
                out[ptr++] = this.offsets[i2];
            }
            ++i2;
        }
        return Arrays.copyOf(out, ptr);
    }

    public boolean containsUtf8(String value) {
        return this.findUtf8(value) != -1;
    }

    public boolean usesClass(String className) {
        return this.findClass(className) != -1;
    }

    public boolean usesField(String className, String fieldName) {
        int classIndex = this.findClass(className);
        if (classIndex == -1) {
            return false;
        }
        int fieldNameIndex = this.findUtf8(fieldName);
        if (fieldNameIndex == -1) {
            return false;
        }
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            int nameAndTypeIndex;
            if (this.types[i2] == 9 && this.readValue(this.offsets[i2]) == classIndex && this.readValue(this.offsets[nameAndTypeIndex = this.readValue(this.offsets[i2] + 2)]) == fieldNameIndex) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    public boolean usesMethod(String className, String methodName) {
        int classIndex = this.findClass(className);
        if (classIndex == -1) {
            return false;
        }
        int methodNameIndex = this.findUtf8(methodName);
        if (methodNameIndex == -1) {
            return false;
        }
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            int nameAndTypeIndex;
            if (this.isMethod(i2) && this.readValue(this.offsets[i2]) == classIndex && this.readValue(this.offsets[nameAndTypeIndex = this.readValue(this.offsets[i2] + 2)]) == methodNameIndex) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    public boolean usesMethod(String className, String methodName, String descriptor) {
        int classIndex = this.findClass(className);
        if (classIndex == -1) {
            return false;
        }
        int nameAndTypeIndex = this.findNameAndType(methodName, descriptor);
        if (nameAndTypeIndex == -1) {
            return false;
        }
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            if (this.isMethod(i2) && this.readValue(this.offsets[i2]) == classIndex && this.readValue(this.offsets[i2] + 2) == nameAndTypeIndex) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    public boolean containsStringConstant(String value) {
        int index = this.findUtf8(value);
        if (index == -1) {
            return false;
        }
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            if (this.types[i2] == 8 && this.readValue(this.offsets[i2]) == index) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    public boolean containsLong(long value) {
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            if (this.types[i2] == 5 && this.readLong(i2) == value) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    public boolean containsDouble(double value) {
        boolean isNan = Double.isNaN(value);
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            double d2;
            if (this.types[i2] == 6 && ((d2 = this.readDouble(i2)) == value || isNan && Double.isNaN(d2))) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    public boolean containsInteger(int value) {
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            if (this.types[i2] == 3 && this.readInteger(i2) == value) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    public boolean containsFloat(float value) {
        boolean isNan = Float.isNaN(value);
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            float f;
            if (this.types[i2] == 4 && ((f = this.readFloat(i2)) == value || isNan && Float.isNaN(f))) {
                return true;
            }
            ++i2;
        }
        return false;
    }

    private long readLong(int index) {
        int pos = this.offsets[index];
        return (long)this.read32(pos) << 32 | (long)this.read32(pos + 4) & 0xFFFFFFFFL;
    }

    private double readDouble(int index) {
        return Double.longBitsToDouble(this.readLong(index));
    }

    private int readInteger(int index) {
        return this.read32(this.offsets[index]);
    }

    private float readFloat(int index) {
        return Float.intBitsToFloat(this.readInteger(index));
    }

    private int read32(int pos) {
        return (this.byteCode[pos] & 0xFF) << 24 | (this.byteCode[pos + 1] & 0xFF) << 16 | (this.byteCode[pos + 2] & 0xFF) << 8 | this.byteCode[pos + 3] & 0xFF;
    }

    public String getClassName() {
        return this.getClassName(this.readValue(this.endOfPool + 2));
    }

    public String getSuperClassName() {
        return this.getClassName(this.readValue(this.endOfPool + 4));
    }

    public List<String> getInterfaces() {
        int size = this.readValue(this.endOfPool + 6);
        if (size == 0) {
            return Collections.emptyList();
        }
        ArrayList<String> result2 = new ArrayList<String>();
        int i2 = 0;
        while (i2 < size) {
            result2.add(this.getClassName(this.readValue(this.endOfPool + 8 + i2 * 2)));
            ++i2;
        }
        return result2;
    }

    public String poolContent() {
        StringBuilder result2 = new StringBuilder();
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            result2.append(String.format("#%02x: ", i2));
            int pos = this.offsets[i2];
            switch (this.types[i2]) {
                case 1: {
                    result2.append("Utf8 ").append(this.utf8s[i2]);
                    break;
                }
                case 7: {
                    result2.append("Class ").append(this.getClassName(i2));
                    break;
                }
                case 8: {
                    result2.append("String \"").append(this.utf8s[this.readValue(pos)]).append("\"");
                    break;
                }
                case 3: {
                    result2.append("int ").append(this.readInteger(i2));
                    break;
                }
                case 4: {
                    result2.append("float ").append(this.readFloat(i2));
                    break;
                }
                case 9: {
                    this.appendAccess(result2.append("Field "), i2);
                    break;
                }
                case 10: 
                case 11: {
                    this.appendAccess(result2.append("Method "), i2);
                    break;
                }
                case 12: {
                    this.appendNameAndType(result2.append("Name&Type "), i2);
                    break;
                }
                case 5: {
                    result2.append("long ").append(this.readLong(i2));
                    break;
                }
                case 6: {
                    result2.append("double ").append(this.readDouble(i2));
                    break;
                }
                case 15: {
                    result2.append("MethodHandle...");
                    break;
                }
                case 16: {
                    result2.append("MethodType...");
                    break;
                }
                case 17: {
                    result2.append("Dynamic...");
                    break;
                }
                case 18: {
                    result2.append("InvokeDynamic...");
                    break;
                }
                case 0: {
                    result2.append("(cont.)");
                }
            }
            result2.append("\n");
            ++i2;
        }
        return result2.toString();
    }

    private void appendAccess(StringBuilder result2, int index) {
        int pos = this.offsets[index];
        result2.append(this.getClassName(this.readValue(pos))).append(".");
        this.appendNameAndType(result2, this.readValue(pos + 2));
    }

    private void appendNameAndType(StringBuilder result2, int index) {
        int pos = this.offsets[index];
        result2.append(this.utf8s[this.readValue(pos)]).append(":").append(this.utf8s[this.readValue(pos + 2)]);
    }

    private String getClassName(int classIndex) {
        if (classIndex < 1) {
            return null;
        }
        return this.utf8s[this.readValue(this.offsets[classIndex])];
    }

    private boolean isMethod(int i2) {
        byte type = this.types[i2];
        return type == 10 || type == 11;
    }

    private int findNameAndType(String name, String descriptor) {
        int nameIndex = this.findUtf8(name);
        if (nameIndex == -1) {
            return -1;
        }
        int descriptorIndex = this.findUtf8(descriptor);
        if (descriptorIndex == -1) {
            return -1;
        }
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            if (this.types[i2] == 12 && this.readValue(this.offsets[i2]) == nameIndex && this.readValue(this.offsets[i2] + 2) == descriptorIndex) {
                return i2;
            }
            ++i2;
        }
        return -1;
    }

    private int findUtf8(String value) {
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            if (value.equals(this.utf8s[i2])) {
                return i2;
            }
            ++i2;
        }
        return -1;
    }

    private int findClass(String className) {
        int index = this.findUtf8(className);
        if (index == -1) {
            return -1;
        }
        int i2 = 1;
        while (i2 < this.maxPoolSize) {
            if (this.types[i2] == 7 && this.readValue(this.offsets[i2]) == index) {
                return i2;
            }
            ++i2;
        }
        return -1;
    }

    private int readValue(int position) {
        return (this.byteCode[position] & 0xFF) << 8 | this.byteCode[position + 1] & 0xFF;
    }
}

