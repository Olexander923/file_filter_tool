package dev.shadrin.file_filter_tool.statistics;
/**
 * хранит данные для подсчета статистики строк
 */
public final class StringStatistics {
    private int count;
    private int shortestLength;
    private int longestLength;


    public StringStatistics(int count, int shortestLength,int longestLength) {

        this.count = count;
        this.longestLength = longestLength;
        this.shortestLength = shortestLength;
    }
    public int getCount() {
        return count;
    }

    public int getLongestLength() {
        return longestLength;
    }

    public int getShortestLength() {
        return shortestLength;
    }


}
