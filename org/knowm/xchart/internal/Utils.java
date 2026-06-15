/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart.internal;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Utils {
    private Utils() {
    }

    public static double getTickStartOffset(double workingSpace, double tickSpace) {
        double marginSpace = workingSpace - tickSpace;
        return marginSpace / 2.0;
    }

    public static double pow(double base, int exponent) {
        if (exponent > 0) {
            return Math.pow(base, exponent);
        }
        return 1.0 / Math.pow(base, -1 * exponent);
    }

    public static List<Double> getNumberListFromDoubleArray(double[] data) {
        if (data == null) {
            return null;
        }
        ArrayList<Double> dataNumber = new ArrayList<Double>();
        for (double d2 : data) {
            dataNumber.add(d2);
        }
        return dataNumber;
    }

    public static List<Double> getNumberListFromIntArray(int[] data) {
        if (data == null) {
            return null;
        }
        ArrayList<Double> dataNumber = new ArrayList<Double>();
        int[] nArray = data;
        int n = nArray.length;
        for (int j = 0; j < n; ++j) {
            double d2 = nArray[j];
            dataNumber.add(d2);
        }
        return dataNumber;
    }

    public static List<Double> getGeneratedDataAsList(int length) {
        ArrayList<Double> generatedData = new ArrayList<Double>();
        for (int i2 = 1; i2 < length + 1; ++i2) {
            generatedData.add(Double.valueOf(i2));
        }
        return generatedData;
    }

    public static double[] getDoubleArrayFromFloatArray(float[] data) {
        if (data == null) {
            return null;
        }
        double[] doubles = new double[data.length];
        for (int i2 = 0; i2 < data.length; ++i2) {
            doubles[i2] = data[i2];
        }
        return doubles;
    }

    public static double[] getDoubleArrayFromIntArray(int[] data) {
        if (data == null) {
            return null;
        }
        double[] doubles = new double[data.length];
        for (int i2 = 0; i2 < data.length; ++i2) {
            doubles[i2] = data[i2];
        }
        return doubles;
    }

    public static double[] getDoubleArrayFromNumberList(List<?> data) {
        if (data == null) {
            return null;
        }
        double[] doubles = new double[data.size()];
        int i2 = 0;
        for (Object number : data) {
            if (number == null) {
                doubles[i2++] = Double.NaN;
                continue;
            }
            doubles[i2++] = ((Number)number).doubleValue();
        }
        return doubles;
    }

    public static double[] getDoubleArrayFromDateList(List<?> data) {
        if (data == null) {
            return null;
        }
        double[] doubles = new double[data.size()];
        int i2 = 0;
        for (Object date : data) {
            doubles[i2++] = ((Date)date).getTime();
        }
        return doubles;
    }

    public static double[] getGeneratedDataAsArray(int length) {
        double[] generatedData = new double[length];
        for (int i2 = 0; i2 < length; ++i2) {
            generatedData[i2] = (double)i2 + 1.0;
        }
        return generatedData;
    }

    public static long[] getLongArrayFromIntArray(int[] data) {
        if (data == null) {
            return null;
        }
        long[] longs = new long[data.length];
        for (int i2 = 0; i2 < data.length; ++i2) {
            longs[i2] = data[i2];
        }
        return longs;
    }

    public static long[] getLongArrayFromFloatArray(float[] data) {
        if (data == null) {
            return null;
        }
        long[] longs = new long[data.length];
        for (int i2 = 0; i2 < data.length; ++i2) {
            longs[i2] = (long)data[i2];
        }
        return longs;
    }

    public static long[] getLongArrayFromNumberList(List<?> data) {
        if (data == null) {
            return null;
        }
        long[] longs = new long[data.size()];
        int i2 = 0;
        for (Object number : data) {
            if (number == null) {
                longs[i2++] = 0L;
                continue;
            }
            longs[i2++] = ((Number)number).longValue();
        }
        return longs;
    }

    public static String addFileExtension(String fileName, String fileExtension) {
        String fileNameWithFileExtension = fileName;
        if (fileName.length() <= fileExtension.length() || !fileName.substring(fileName.length() - fileExtension.length()).equalsIgnoreCase(fileExtension)) {
            fileNameWithFileExtension = fileName + fileExtension;
        }
        return fileNameWithFileExtension;
    }
}

