package dev.shadrin.file_filter_tool.statistics;

public final class StatisticsPrinter {
    /**
     * выводит статистику в консоль
     */
    public void printStatistics(Statistics stats, boolean fullStats) {
        if(fullStats) {
            System.out.println("Количество: " + stats.getCount());
            if (stats.getLongestLength() > 0) {
                System.out.println("Длина самой короткой строки: " + stats.getShortestLength());
                System.out.println("Длина самой длинной строки: " + stats.getLongestLength());
            } else {
                System.out.printf("Минимальное значение: %.2f%n", stats.getMin());
                System.out.printf("Максимальное значение: %.2f%n", stats.getMax());
                System.out.printf("Сумма: %.2f%n", stats.getSum());
                System.out.printf("Среднее значение: %.2f%n", stats.getAverage());

            }
        } else {
            //краткая статистика
            System.out.println("Количество: " + stats.getCount() + "\n");
        }
    }

}
