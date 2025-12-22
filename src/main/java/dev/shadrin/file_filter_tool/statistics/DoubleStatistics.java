package dev.shadrin.file_filter_tool.statistics;
/**
 * хранит данные для подсчета статистики double
 */
public class DoubleStatistics {
    private int count;
    private double max;
    private double min;
    private double sum;
    private double average;

    public DoubleStatistics(int count, double max, double min, double sum, double average) {
        this.count = count;
        this.max = max;
        this.min = min;
        this.sum = sum;
        this.average = average;
    }

    public int getCount() {
        return count;
    }

    public double getMax() {
        return max;
    }

    public double getMin() {
        return min;
    }

    public double getSum() {
        return sum;
    }

    public double getAverage() {
        return average;
    }
}
