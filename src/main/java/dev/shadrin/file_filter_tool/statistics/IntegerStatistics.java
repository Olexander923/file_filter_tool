package dev.shadrin.file_filter_tool.statistics;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * хранит данные для подсчета статистики int
 */
public final class IntegerStatistics {
    private int count;
    private BigInteger max;
    private BigInteger min;
    private BigInteger sum;
    private BigDecimal average;

    public IntegerStatistics(int count, BigInteger max, BigInteger min, BigInteger sum, BigDecimal average) {
        this.count = count;
        this.max = max;
        this.min = min;
        this.sum = sum;
        this.average = average;
    }

    public int getCount() {
        return count;
    }

    public BigInteger getMax() {
        return max;
    }

    public BigInteger getMin() {
        return min;
    }

    public BigInteger getSum() {
        return sum;
    }

    public BigDecimal getAverage() {
        return average;
    }

}
