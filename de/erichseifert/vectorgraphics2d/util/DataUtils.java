/*
 * Decompiled with CFR 0.152.
 */
package de.erichseifert.vectorgraphics2d.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public abstract class DataUtils {
    private static final DecimalFormat a = new DecimalFormat("0", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
    private static final DecimalFormat b = new DecimalFormat("0", DecimalFormatSymbols.getInstance(Locale.ENGLISH));

    DataUtils() {
        throw new UnsupportedOperationException();
    }

    public static <K, V> Map<K, V> map(K[] KArray, V[] VArray) {
        if (KArray.length != VArray.length) {
            throw new IllegalArgumentException("Cannot create a Map: The number of keys and values differs.");
        }
        LinkedHashMap<K, V> linkedHashMap = new LinkedHashMap<K, V>(KArray.length);
        for (int j = 0; j < KArray.length; ++j) {
            K k = KArray[j];
            V v = VArray[j];
            linkedHashMap.put(k, v);
        }
        return linkedHashMap;
    }

    public static String join(String string, List<?> object) {
        if (object == null || object.size() == 0) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(object.size() * 3);
        int n = 0;
        object = object.iterator();
        while (object.hasNext()) {
            Object e2 = object.next();
            if (string.length() > 0 && n++ > 0) {
                stringBuilder.append(string);
            }
            stringBuilder.append(DataUtils.format(e2));
        }
        return stringBuilder.toString();
    }

    public static String join(String string, Object[] objectArray) {
        if (objectArray == null || objectArray.length == 0) {
            return "";
        }
        return DataUtils.join(string, Arrays.asList(objectArray));
    }

    public static String join(String string, double[] dArray) {
        if (dArray == null || dArray.length == 0) {
            return "";
        }
        ArrayList<Double> arrayList = new ArrayList<Double>(dArray.length);
        int n = dArray.length;
        for (int j = 0; j < n; ++j) {
            Double d2 = dArray[j];
            arrayList.add(d2);
        }
        return DataUtils.join(string, arrayList);
    }

    public static String join(String string, float[] fArray) {
        if (fArray == null || fArray.length == 0) {
            return "";
        }
        ArrayList<Float> arrayList = new ArrayList<Float>(fArray.length);
        int n = fArray.length;
        for (int j = 0; j < n; ++j) {
            Float f = Float.valueOf(fArray[j]);
            arrayList.add(f);
        }
        return DataUtils.join(string, arrayList);
    }

    public static int max(int ... nArray) {
        if (nArray.length == 0) {
            throw new IllegalArgumentException("No values provided: Cannot determine maximum value.");
        }
        int n = nArray[0];
        for (int j = 1; j < nArray.length; ++j) {
            if (nArray[j] <= n) continue;
            n = nArray[j];
        }
        return n;
    }

    public static void transfer(InputStream inputStream2, OutputStream outputStream2, int n) throws IOException {
        int n2;
        byte[] byArray = new byte[n];
        while ((n2 = inputStream2.read(byArray)) != -1) {
            outputStream2.write(byArray, 0, n2);
        }
    }

    public static String format(Number object) {
        object = object instanceof Double ? a.format(((Number)object).doubleValue()) : (object instanceof Float ? b.format(((Number)object).floatValue()) : object.toString());
        return object;
    }

    public static String format(Object object) {
        if (object instanceof Number) {
            return DataUtils.format((Number)object);
        }
        return object.toString();
    }

    public static List<Float> asList(float[] fArray) {
        int n = fArray != null ? fArray.length : 0;
        ArrayList<Float> arrayList = new ArrayList<Float>(n);
        if (fArray != null) {
            int n2 = fArray.length;
            for (int j = 0; j < n2; ++j) {
                Float f = Float.valueOf(fArray[j]);
                arrayList.add(f);
            }
        }
        return arrayList;
    }

    public static List<Double> asList(double[] dArray) {
        int n = dArray != null ? dArray.length : 0;
        ArrayList<Double> arrayList = new ArrayList<Double>(n);
        if (dArray != null) {
            int n2 = dArray.length;
            for (int j = 0; j < n2; ++j) {
                Double d2 = dArray[j];
                arrayList.add(d2);
            }
        }
        return arrayList;
    }

    public static String stripTrailing(String string, String string2) {
        return string.replaceAll("(" + Pattern.quote(string2) + ")+$", "");
    }

    static {
        a.setMaximumFractionDigits(15);
        b.setMaximumFractionDigits(6);
    }
}

