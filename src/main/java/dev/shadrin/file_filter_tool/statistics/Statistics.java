package dev.shadrin.file_filter_tool.statistics;
/**
 * хранит данные для подсчета статистики
 */
public final class Statistics {
    private int count;
    private double max;
    private double min;
    private double sum;
    private double average;
    private int longestLength;//для самой длинной строки
    private int shortestLength;//для самой короткой строки

    public Statistics(int count, double max, double min,double sum,double average) {
        this.count = count;
        this.max = max;
        this.min = min;
        this.sum = sum;
        this.average = average;
    }
    public Statistics(int count,int shortestLength,int longestLength) {
        this.count = count;
        this.shortestLength = shortestLength;
        this.longestLength = longestLength;

    }
    public int getCount() {return count;}
    public double getMax() {return max;}
    public double getMin() {return min;}
    public double getSum() {return sum;}
    public double getAverage() {return average;}
    public int getLongestLength() {return longestLength;}
    public int getShortestLength() {return shortestLength;}
}
