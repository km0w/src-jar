/*
 * Decompiled with CFR 0.152.
 */
package org.knowm.xchart;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.knowm.xchart.XYChart;
import org.knowm.xchart.style.Styler;

public class CSVImporter {
    public static XYChart getChartFromCSVDir(String path2Directory, DataOrientation dataOrientation, int width, int height, Styler.ChartTheme chartTheme) {
        File[] csvFiles;
        XYChart chart = chartTheme != null ? new XYChart(width, height, chartTheme) : new XYChart(width, height);
        for (File csvFile : csvFiles = CSVImporter.getAllFiles(path2Directory, ".*.csv")) {
            String[] xAndYData = dataOrientation == DataOrientation.Rows ? CSVImporter.getSeriesDataFromCSVRows(csvFile) : CSVImporter.getSeriesDataFromCSVColumns(csvFile);
            if (xAndYData[2] == null || xAndYData[2].trim().equalsIgnoreCase("")) {
                chart.addSeries(csvFile.getName().substring(0, csvFile.getName().indexOf(".csv")), CSVImporter.getAxisData(xAndYData[0]), CSVImporter.getAxisData(xAndYData[1]));
                continue;
            }
            chart.addSeries(csvFile.getName().substring(0, csvFile.getName().indexOf(".csv")), CSVImporter.getAxisData(xAndYData[0]), CSVImporter.getAxisData(xAndYData[1]), CSVImporter.getAxisData(xAndYData[2]));
        }
        return chart;
    }

    public static SeriesData getSeriesDataFromCSVFile(String path2CSVFile, DataOrientation dataOrientation) {
        File csvFile = new File(path2CSVFile);
        String[] xAndYData = dataOrientation == DataOrientation.Rows ? CSVImporter.getSeriesDataFromCSVRows(csvFile) : CSVImporter.getSeriesDataFromCSVColumns(csvFile);
        return new SeriesData(CSVImporter.getAxisData(xAndYData[0]), CSVImporter.getAxisData(xAndYData[1]), csvFile.getName().substring(0, csvFile.getName().indexOf(".csv")));
    }

    public static XYChart getChartFromCSVDir(String path2Directory, DataOrientation dataOrientation, int width, int height) {
        return CSVImporter.getChartFromCSVDir(path2Directory, dataOrientation, width, height, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static String[] getSeriesDataFromCSVRows(File csvFile) {
        String[] xAndYData = new String[3];
        BufferedReader bufferedReader = null;
        try {
            String line;
            int counter = 0;
            bufferedReader = new BufferedReader(new FileReader(csvFile));
            while ((line = bufferedReader.readLine()) != null) {
                xAndYData[counter++] = line;
            }
        }
        catch (Exception e2) {
            System.out.println("Exception while reading csv file: " + e2);
        }
        finally {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                }
                catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return xAndYData;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static String[] getSeriesDataFromCSVColumns(File csvFile) {
        String[] xAndYData = new String[]{"", "", ""};
        BufferedReader bufferedReader = null;
        try {
            String line;
            bufferedReader = new BufferedReader(new FileReader(csvFile));
            while ((line = bufferedReader.readLine()) != null) {
                String[] dataArray = line.split(",");
                xAndYData[0] = xAndYData[0] + dataArray[0] + ",";
                xAndYData[1] = xAndYData[1] + dataArray[1] + ",";
                if (dataArray.length <= 2) continue;
                xAndYData[2] = xAndYData[2] + dataArray[2] + ",";
            }
        }
        catch (Exception e2) {
            System.out.println("Exception while reading csv file: " + e2);
        }
        finally {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                }
                catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
        }
        return xAndYData;
    }

    private static List<Number> getAxisData(String stringData) {
        String[] stringDataArray;
        ArrayList<Number> axisData = new ArrayList<Number>();
        for (String dataPoint : stringDataArray = stringData.split(",")) {
            try {
                Double value = Double.parseDouble(dataPoint);
                axisData.add(value);
            }
            catch (NumberFormatException e2) {
                System.out.println("Error parsing >" + dataPoint + "< !");
                throw e2;
            }
        }
        return axisData;
    }

    private static File[] getAllFiles(String dirName, String regex) {
        File[] allFiles = CSVImporter.getAllFiles(dirName);
        ArrayList<File> matchingFiles = new ArrayList<File>();
        for (File allFile : allFiles) {
            if (!allFile.getName().matches(regex)) continue;
            matchingFiles.add(allFile);
        }
        return matchingFiles.toArray(new File[matchingFiles.size()]);
    }

    private static File[] getAllFiles(String dirName) {
        File dir = new File(dirName);
        File[] files = dir.listFiles();
        if (files != null) {
            ArrayList<File> filteredFiles = new ArrayList<File>();
            for (File file : files) {
                if (!file.isFile()) continue;
                filteredFiles.add(file);
            }
            return filteredFiles.toArray(new File[filteredFiles.size()]);
        }
        System.out.println(dirName + " does not denote a valid directory!");
        return new File[0];
    }

    public static enum DataOrientation {
        Rows,
        Columns;

    }

    public static class SeriesData {
        private final List<Number> xAxisData;
        private final List<Number> yAxisData;
        private final String seriesName;

        public SeriesData(List<Number> xAxisData, List<Number> yAxisData, String seriesName) {
            this.xAxisData = xAxisData;
            this.yAxisData = yAxisData;
            this.seriesName = seriesName;
        }

        public List<Number> getxAxisData() {
            return this.xAxisData;
        }

        public List<Number> getyAxisData() {
            return this.yAxisData;
        }

        public String getSeriesName() {
            return this.seriesName;
        }
    }
}

