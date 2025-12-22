package dev.shadrin.file_filter_tool.statistics;
/**
 * вывод статистики в консоль
 */
public final class StatisticsPrinter {
    public void printIntegerStats(IntegerStatistics stats, boolean fullStats) {
        if(fullStats) {
            System.out.println("Количество: " + stats.getCount());
                System.out.println("Минимальное значение: " + stats.getMin());
                System.out.println("Максимальное значение: " + stats.getMax());
                System.out.println("Сумма: " + stats.getSum());
                System.out.println("Среднее значение: " + stats.getAverage());
        } else {
            //краткая статистика
            System.out.println("Количество: " + stats.getCount() + "\n");
        }
    }

    public void printDoubleStats(DoubleStatistics stats,boolean fullStats) {
        if (fullStats) {
            System.out.println("Минимальное значение: " + stats.getMin());
            System.out.println("Максимальное значение: " + stats.getMax());
            System.out.println("Сумма: " + stats.getSum());
            System.out.println("Среднее значение: " + stats.getAverage());
        } else {
            System.out.println("Количество: " + stats.getCount());
        }
    }

    public void printStringStats(StringStatistics stats,boolean fullStats) {
        if (fullStats) {
            System.out.println("Длина самой короткой строки: " + stats.getShortestLength());
            System.out.println("Длина самой длинной строки: " + stats.getLongestLength());
        } else {
            System.out.println("Количество: " + stats.getCount());
        }
    }
}
