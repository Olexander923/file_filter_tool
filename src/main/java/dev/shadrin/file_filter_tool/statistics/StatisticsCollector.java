package dev.shadrin.file_filter_tool.statistics;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;
/**
 * считает статистику для int,double,strings и возвращает строку с результатами
 */
public final class StatisticsCollector {
    public IntegerStatistics calculateInteger(List<String> numbers) {
        int count = numbers.size();
        if (count == 0) {
            return new IntegerStatistics(0, BigInteger.ZERO, BigInteger.ZERO, BigInteger.ZERO, BigDecimal.ZERO);
        }

        BigInteger min = null;
        BigInteger max = null;
        BigInteger sum = BigInteger.ZERO;

        List<BigInteger> bigIntegers = numbers.stream()
                .map(BigInteger::new)
                .collect(Collectors.toList());

        for (BigInteger number : bigIntegers) {
            if (min == null) {
                min = number;
                max = number;
            } else if (number.compareTo(min) < 0) {
                min = number;
            }
            if (number.compareTo(max) > 0) {
                max = number;
            }

            sum = sum.add(number);
        }

        BigInteger bigSum = sum;
        //тут big decimal по той же причине - большое число, чтобы не было потери точности
        BigDecimal average = new BigDecimal(bigSum).divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
        return new IntegerStatistics(count, max, min, sum, average);
    }

    public DoubleStatistics calculateDouble(List<Double> numbers) {
        int count = numbers.size();
        if (count == 0) {
            return new DoubleStatistics(0, 0, 0, 0, 0);
        }
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        double sum = 0;

        for (Double number : numbers) {

            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
            sum += number;
        }
        double average = sum / count;
        return new DoubleStatistics(count, max, min, sum, average);
    }

    public StringStatistics calculateString(List<String> strings) {
        int count = strings.size();
        if (count == 0) {
            return new StringStatistics(0, 0, 0);
        }
        int shortestLength = Integer.MAX_VALUE;
        int longestLength = 0;

        for (String str : strings) {
            int length = str.length();
            if (length < shortestLength) {
                shortestLength = length;
            }
            if (length > longestLength) {
                longestLength = length;
            }
        }
        return new StringStatistics(count, shortestLength, longestLength);
    }
}
