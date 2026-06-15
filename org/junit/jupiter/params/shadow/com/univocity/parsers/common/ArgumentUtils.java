/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.params.shadow.com.univocity.parsers.common;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.NormalizedString;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.fields.FieldSelector;
import org.junit.jupiter.params.shadow.com.univocity.parsers.common.input.BomInput;

public class ArgumentUtils {
    public static final String[] EMPTY_STRING_ARRAY = new String[0];
    public static final NormalizedString[] EMPTY_NORMALIZED_STRING_ARRAY = new NormalizedString[0];

    public static <T> void notEmpty(String argDescription, T ... args2) {
        if (args2 == null) {
            throw new IllegalArgumentException(argDescription + " must not be null");
        }
        if (args2.length == 0) {
            throw new IllegalArgumentException(argDescription + " must not be empty");
        }
    }

    public static <T> void noNulls(String argDescription, T ... args2) {
        ArgumentUtils.notEmpty(argDescription, args2);
        for (T arg : args2) {
            if (arg != null) continue;
            if (args2.length > 0) {
                throw new IllegalArgumentException(argDescription + " must not contain nulls");
            }
            throw new IllegalArgumentException(argDescription + " must not be null");
        }
    }

    public static int indexOf(NormalizedString[] array, NormalizedString element, FieldSelector fieldSelector) {
        int index = ArgumentUtils.indexOf(array, element);
        if (fieldSelector == null || index == -1) {
            return index;
        }
        int[] indexes = fieldSelector.getFieldIndexes(array);
        for (int i2 = 0; i2 < indexes.length; ++i2) {
            if (indexes[i2] != index) continue;
            return i2;
        }
        return -1;
    }

    public static int[] indexesOf(Object[] array, Object element) {
        int[] tmp = new int[]{};
        int i2 = 0;
        int o = 0;
        while (i2 < array.length && (i2 = ArgumentUtils.indexOf(array, element, i2)) != -1) {
            tmp = Arrays.copyOf(tmp, tmp.length + 1);
            tmp[o++] = i2++;
        }
        return tmp;
    }

    public static int indexOf(Object[] array, Object element) {
        return ArgumentUtils.indexOf(array, element, 0);
    }

    public static int indexOf(char[] array, char element, int from) {
        for (int i2 = from; i2 < array.length; ++i2) {
            if (array[i2] != element) continue;
            return i2;
        }
        return -1;
    }

    private static int indexOf(Object[] array, Object element, int from) {
        if (array == null) {
            throw new NullPointerException("Null array");
        }
        if (element == null) {
            for (int i2 = from; i2 < array.length; ++i2) {
                if (array[i2] != null) continue;
                return i2;
            }
        } else {
            if (element.getClass() != array.getClass().getComponentType()) {
                throw new IllegalStateException("a");
            }
            if (element instanceof String && array instanceof String[]) {
                for (int i3 = from; i3 < array.length; ++i3) {
                    String e2 = String.valueOf(array[i3]);
                    if (!element.toString().equalsIgnoreCase(e2)) continue;
                    return i3;
                }
            } else {
                for (int i4 = from; i4 < array.length; ++i4) {
                    if (!element.equals(array[i4])) continue;
                    return i4;
                }
            }
        }
        return -1;
    }

    public static Object[] findMissingElements(Object[] array, Collection<?> elements) {
        return ArgumentUtils.findMissingElements(array, elements.toArray());
    }

    public static Object[] findMissingElements(Object[] array, Object[] elements) {
        ArrayList<Object> out = new ArrayList<Object>();
        for (Object element : elements) {
            if (ArgumentUtils.indexOf(array, element) != -1) continue;
            out.add(element);
        }
        return out.toArray();
    }

    public static Writer newWriter(OutputStream output) {
        return ArgumentUtils.newWriter(output, (Charset)null);
    }

    public static Writer newWriter(OutputStream output, String encoding) {
        return ArgumentUtils.newWriter(output, Charset.forName(encoding));
    }

    public static Writer newWriter(OutputStream output, Charset encoding) {
        if (encoding != null) {
            return new OutputStreamWriter(output, encoding);
        }
        return new OutputStreamWriter(output);
    }

    public static Writer newWriter(File file) {
        return ArgumentUtils.newWriter(file, (Charset)null);
    }

    public static Writer newWriter(File file, String encoding) {
        return ArgumentUtils.newWriter(file, Charset.forName(encoding));
    }

    public static Writer newWriter(File file, Charset encoding) {
        FileOutputStream os;
        if (!file.exists()) {
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try {
                file.createNewFile();
            }
            catch (IOException e2) {
                throw new IllegalArgumentException("Unable to create file '" + file.getAbsolutePath() + "', please ensure your application has permission to create files in that path", e2);
            }
        }
        try {
            os = new FileOutputStream(file);
        }
        catch (FileNotFoundException e3) {
            throw new IllegalArgumentException(e3);
        }
        return ArgumentUtils.newWriter((OutputStream)os, encoding);
    }

    public static Reader newReader(InputStream input) {
        return ArgumentUtils.newReader(input, (Charset)null);
    }

    public static Reader newReader(InputStream input, String encoding) {
        return ArgumentUtils.newReader(input, encoding == null ? (Charset)null : Charset.forName(encoding));
    }

    public static Reader newReader(InputStream input, Charset encoding) {
        if (encoding == null) {
            BomInput bomInput = new BomInput(input);
            if (bomInput.getEncoding() != null) {
                encoding = bomInput.getCharset();
            }
            if (bomInput.hasBytesStored()) {
                input = bomInput;
            }
        }
        if (encoding != null) {
            return new InputStreamReader(input, encoding);
        }
        return new InputStreamReader(input);
    }

    public static Reader newReader(File file) {
        return ArgumentUtils.newReader(file, (Charset)null);
    }

    public static Reader newReader(File file, String encoding) {
        return ArgumentUtils.newReader(file, Charset.forName(encoding));
    }

    public static Reader newReader(File file, Charset encoding) {
        FileInputStream input;
        try {
            input = new FileInputStream(file);
        }
        catch (FileNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
        return ArgumentUtils.newReader((InputStream)input, encoding);
    }

    public static String[] toArray(List<Enum> enums) {
        String[] out = new String[enums.size()];
        for (int i2 = 0; i2 < out.length; ++i2) {
            out[i2] = enums.get(i2).toString();
        }
        return out;
    }

    public static int[] toIntArray(Collection<Integer> ints) {
        int[] out = new int[ints.size()];
        int i2 = 0;
        for (Integer boxed : ints) {
            out[i2++] = boxed;
        }
        return out;
    }

    public static char[] toCharArray(Collection<Character> characters) {
        char[] out = new char[characters.size()];
        int i2 = 0;
        for (Character boxed : characters) {
            out[i2++] = boxed.charValue();
        }
        return out;
    }

    public static String restrictContent(int length, CharSequence content) {
        if (content == null) {
            return null;
        }
        if (length == 0) {
            return "<omitted>";
        }
        if (length == -1) {
            return ((Object)content).toString();
        }
        int errorMessageStart = content.length() - length;
        if (length > 0 && errorMessageStart > 0) {
            return "..." + ((Object)content.subSequence(errorMessageStart, content.length())).toString();
        }
        return ((Object)content).toString();
    }

    public static String restrictContent(int length, Object content) {
        if (content == null) {
            return null;
        }
        if (content instanceof Object[]) {
            return ArgumentUtils.restrictContent(length, Arrays.toString((Object[])content));
        }
        return ArgumentUtils.restrictContent(length, String.valueOf(content));
    }

    public static void throwUnchecked(Throwable error) {
        ArgumentUtils.throwsUnchecked(error);
    }

    private static <T extends Exception> void throwsUnchecked(Throwable toThrow) throws T {
        throw (Exception)toThrow;
    }

    public static byte[] toByteArray(int ... ints) {
        byte[] out = new byte[ints.length];
        for (int i2 = 0; i2 < ints.length; ++i2) {
            out[i2] = (byte)ints[i2];
        }
        return out;
    }

    public static <T> T[] findDuplicates(T[] array) {
        if (array == null || array.length == 0) {
            return array;
        }
        HashSet<T> elements = new HashSet<T>(array.length);
        ArrayList<T> duplicates = new ArrayList<T>(1);
        for (T element : array) {
            if (!elements.contains(element)) {
                elements.add(element);
                continue;
            }
            duplicates.add(element);
        }
        return duplicates.toArray((Object[])Array.newInstance(array.getClass().getComponentType(), duplicates.size()));
    }

    public static String trim(String input, boolean left, boolean right) {
        int begin;
        if (input.length() == 0 || !left && !right) {
            return input;
        }
        for (begin = 0; left && begin < input.length() && input.charAt(begin) <= ' '; ++begin) {
        }
        if (begin == input.length()) {
            return "";
        }
        int end = begin + input.length() - 1;
        if (end >= input.length()) {
            end = input.length() - 1;
        }
        while (right && input.charAt(end) <= ' ') {
            --end;
        }
        if (begin == end) {
            return "";
        }
        if (begin == 0 && end == input.length() - 1) {
            return input;
        }
        return input.substring(begin, end + 1);
    }

    public static String displayLineSeparators(String str, boolean addNewLine) {
        StringBuilder out = new StringBuilder();
        for (int i2 = 0; i2 < str.length(); ++i2) {
            char ch = str.charAt(i2);
            if (ch == '\r' || ch == '\n') {
                out.append('[');
                out.append(ch == '\r' ? "cr" : "lf");
                char next = '\u0000';
                if (i2 + 1 < str.length()) {
                    next = str.charAt(i2 + 1);
                    if (next != ch && (next == '\r' || next == '\n')) {
                        out.append(next == '\r' ? "cr" : "lf");
                        ++i2;
                    } else {
                        next = '\u0000';
                    }
                }
                out.append(']');
                if (!addNewLine) continue;
                out.append(ch);
                if (next == '\u0000') continue;
                out.append(next);
                continue;
            }
            out.append(ch);
        }
        return out.toString();
    }

    public static int[] removeAll(int[] array, int e2) {
        if (array == null || array.length == 0) {
            return array;
        }
        int removeCount = 0;
        for (int i2 = 0; i2 < array.length; ++i2) {
            if (array[i2] != e2) continue;
            ++removeCount;
        }
        if (removeCount == 0) {
            return array;
        }
        int[] tmp = new int[array.length - removeCount];
        int j = 0;
        for (int i3 = 0; i3 < array.length; ++i3) {
            if (array[i3] == e2) continue;
            tmp[j++] = array[i3];
        }
        return tmp;
    }
}

