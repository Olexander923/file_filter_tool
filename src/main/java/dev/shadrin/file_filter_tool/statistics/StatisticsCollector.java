package dev.shadrin.file_filter_tool.statistics;

import java.math.BigInteger;
import java.util.List;
import java.util.stream.Collectors;
/**
 * вычисляет статистику для int,double,strings и возвращает строку с результатами
 */
public final class StatisticsCollector {
    public Statistics calculateInteger(List<String> numbers) {
        int count = numbers.size();
        if (count == 0) {
            return new Statistics(0, 0, 0, 0, 0);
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

        double sumAsDouble = sum.doubleValue();
        double average = sumAsDouble/count;
        return new Statistics(count,max.doubleValue(), min.doubleValue(), sum.doubleValue(), average);
    }

    public Statistics calculateDouble(List<Double> numbers) {
        int count = numbers.size();
        if (count == 0) {
            return new Statistics(0, 0, 0, 0, 0);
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
        return new Statistics(count, max, min, sum, average);
    }

    public Statistics calculateString(List<String> strings) {
        int count = strings.size();
        if (count == 0) {
            return new Statistics(0, 0, 0);
        }
        int shortestLength = Integer.MAX_VALUE;
        int longestLength = 0;

        for (String str : strings) {
            int length = str.length();
            if (length < shortestLength) {
                shortestLength = length; //обновляем длину самой короткой строки
            }
            if (length > longestLength) {
                longestLength = length;
            }
        }
        return new Statistics(count, shortestLength, longestLength);
    }
}
