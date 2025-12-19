import dev.shadrin.file_filter_tool.statistics.StatisticsCollector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatisticsCollectorTest {
    private List<String> integers;
    private List<Double> doubles;
    private List<String> strings;
    private StatisticsCollector statisticsCollector;

    @BeforeEach
    void setUp() {
        integers = new ArrayList<>();
        doubles = new ArrayList<>();
        strings = new ArrayList<>();
        statisticsCollector = new StatisticsCollector();
    }

    @DisplayName("тесты 'calculateInteger'")
    @Test
    void calculateIntegerSuccessAllParameters() {
        integers = List.of(
                "6983469235234758023682347",
                "9999999999999999999999999999999999999999"
        );
        var result = statisticsCollector.calculateInteger(integers);
        double expectedMin = new BigInteger("6983469235234758023682347").doubleValue();
        double expectedMax = new BigInteger("9999999999999999999999999999999999999999").doubleValue();
        double sum = new BigInteger("6983469235234758023682347")
                .add(new BigInteger("9999999999999999999999999999999999999999")).doubleValue();
        double average = sum / 2;
        int count = 2;
        assertEquals(expectedMin, result.getMin(), 0.1);
        assertEquals(expectedMax, result.getMax(), 0.1);
        assertEquals(sum, result.getSum(), 0.1);
        assertEquals(average, result.getAverage(), 0.1);
        assertEquals(count, result.getCount());
    }

    @Test
    void calculateIntegerWithNegativeValues() {
        integers = List.of("-0", "-123");
        var result = statisticsCollector.calculateInteger(integers);
        double expectedMin = new BigInteger("-123").doubleValue();
        double expectedMax = new BigInteger("-0").doubleValue();
        double sum = new BigInteger("-123")
                .add(new BigInteger("-0")).doubleValue();
        double average = sum / 2;
        int count = 2;
        assertEquals(expectedMin, result.getMin(), 0.1);
        assertEquals(expectedMax, result.getMax(), 0.1);
        assertEquals(sum, result.getSum(), 0.1);
        assertEquals(average, result.getAverage(), 0.1);
        assertEquals(count, result.getCount());
    }

    @Test
    void calculateIntegerEmptyList() {
        integers = List.of();
        var result = statisticsCollector.calculateInteger(integers);
        assertEquals(0, result.getMin(), 0.1);
        assertEquals(0, result.getMax(), 0.1);
        assertEquals(0, result.getSum(), 0.1);
        assertEquals(0, result.getAverage(), 0.1);
        assertEquals(0, result.getCount());
    }

    @DisplayName("тесты 'calculateDouble'")
    @Test
    void calculateDoubleSuccessAllParameters() {
        doubles = List.of(698392.0999, 50000000.04);
        var result = statisticsCollector.calculateDouble(doubles);
        double expectedMin = 698392.0999;
        double expectedMax = 50000000.04;
        double sum = expectedMax + expectedMin;
        double average = sum / 2;
        int count = 2;
        assertEquals(expectedMin, result.getMin(), 1e-9);
        assertEquals(expectedMax, result.getMax(), 1e-9);
        assertEquals(sum, result.getSum(), 1e-9);
        assertEquals(average, result.getAverage(), 1e-9);
        assertEquals(count, result.getCount());
    }

    @Test
    void calculateDoubleWithNegativeValues() {
        doubles = List.of(-5.0999, -2.04);
        var result = statisticsCollector.calculateDouble(doubles);
        double expectedMin = -5.0999;
        double expectedMax = -2.04;
        double sum = expectedMax + expectedMin;
        double average = sum / 2;
        int count = 2;
        assertEquals(expectedMin, result.getMin(), 1e-9);
        assertEquals(expectedMax, result.getMax(), 1e-9);
        assertEquals(sum, result.getSum(), 1e-9);
        assertEquals(average, result.getAverage(), 1e-9);
        assertEquals(count, result.getCount());
    }

    @Test
    void calculateDoubleEmptyList() {
        doubles = List.of();
        var result = statisticsCollector.calculateDouble(doubles);
        assertEquals(0.0, result.getMin(), 1e-9);
        assertEquals(0.0, result.getMax(), 1e-9);
        assertEquals(0.0, result.getSum(), 1e-9);
        assertEquals(0.0, result.getAverage(), 1e-9);
        assertEquals(0.0, result.getCount());
    }

    @DisplayName("тесты 'calculateString'")
    @Test
    void calculateStringSuccessAllParameters() {
        strings = List.of("45",
                "Machine",
                "Lorem ipsum",
                "-0.001",
                "100500");
        var result = statisticsCollector.calculateString(strings);
        int shortestLength = 2;
        int longestLength = 11;
        int count = 5;
        assertEquals(shortestLength, result.getShortestLength());
        assertEquals(longestLength, result.getLongestLength());
        assertEquals(count, result.getCount());
    }

    @Test
    void calculateStringEmptyList() {
        strings = List.of();
        var result = statisticsCollector.calculateString(strings);
        int shortestLength = 0;
        int longestLength = 0;
        int count = 0;
        assertEquals(shortestLength, result.getShortestLength());
        assertEquals(longestLength, result.getLongestLength());
        assertEquals(count, result.getCount());
    }

    @Test
    void calculateStringEmptyString() {
        strings = List.of("");
        var result = statisticsCollector.calculateString(strings);
        int shortestLength = 0;
        int longestLength = 0;
        int count = 1;
        assertEquals(shortestLength, result.getShortestLength());
        assertEquals(longestLength, result.getLongestLength());
        assertEquals(count, result.getCount());
    }

    @Test
    void calculateStringSameStringsLength() {
        strings = List.of("Machine", "Machine");
        var result = statisticsCollector.calculateString(strings);
        int shortestLength = 7;
        int longestLength = 7;
        int count = 2;
        assertEquals(shortestLength, result.getShortestLength());
        assertEquals(longestLength, result.getLongestLength());
        assertEquals(count, result.getCount());
    }
}
