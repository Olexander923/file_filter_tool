package dev.shadrin.file_filter_tool;

import dev.shadrin.file_filter_tool.filter.DataFilter;
import dev.shadrin.file_filter_tool.filter.FilteredData;
import dev.shadrin.file_filter_tool.statistics.*;
import dev.shadrin.file_filter_tool.util.ArgumentParser;
import dev.shadrin.file_filter_tool.util.FileManager;
import dev.shadrin.file_filter_tool.util.Validator;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RunApp {
    public static void main(String[] args) {
        ArgumentParser parser;
        try {
            parser = new ArgumentParser();
            parser.parseArgs(args);
        } catch (IllegalArgumentException e) {
            System.err.println("Не указаны входные файлы.");
            return;
        }
        Validator validator = new Validator();

        FileManager fileManager = new FileManager(validator);
        List<String> allLines = new ArrayList<>();
        for (String inputFile : parser.getInputFiles()) {
            try {
                allLines.addAll(fileManager.readFile(inputFile));
            } catch (IOException e) {
                System.err.println("Не удалось прочитать файл: " + inputFile + " - " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.err.println("Файл не найден: " + inputFile);
            }
        }

        DataFilter filter = new DataFilter();
        FilteredData filteredData = filter.filterData(allLines);

        String prefix = parser.getPrefix();
        if (prefix == null || prefix.isEmpty()) {
            prefix = "";//без параметров
        }
        String integersFilePath = fileManager.generateFileName(parser.getOutputPath(), prefix + "integers", "txt");
        String floatsFilePath = fileManager.generateFileName(parser.getOutputPath(), prefix + "floats", "txt");
        String stringsFilePath = fileManager.generateFileName(parser.getOutputPath(), prefix + "strings", "txt");

        if (!filteredData.getIntegers().isEmpty()) {
            fileManager.writeToFile(filteredData.getIntegers(), integersFilePath, parser.isAppend());
        }
        if (!filteredData.getDoubles().isEmpty()) {
            fileManager.writeToFile(filteredData.getDoubles(), floatsFilePath, parser.isAppend());
        }
        if (!filteredData.getStrings().isEmpty()) {
            fileManager.writeToFile(filteredData.getStrings(), stringsFilePath, parser.isAppend());
        }

        StatisticsCollector statistics = new StatisticsCollector();
        StatisticsPrinter printer = new StatisticsPrinter();
        if (parser.isShortStats() || parser.isFullStats()) {
            if (!filteredData.getIntegers().isEmpty()) {
                IntegerStatistics intStats = statistics.calculateInteger(filteredData.getIntegers());
                System.out.println("Статистика по целым числам: ");
                printer.printIntegerStats(intStats, parser.isFullStats());
            }

            if (!filteredData.getDoubles().isEmpty()) {
                DoubleStatistics doublesStats = statistics.calculateDouble(filteredData.getDoubles());
                System.out.println("Статистика по вещественным числам: ");
                printer.printDoubleStats(doublesStats, parser.isFullStats());

            }
            if (!filteredData.getStrings().isEmpty()) {
                StringStatistics stringsStats = statistics.calculateString(filteredData.getStrings());
                System.out.println("Статистика по строкам: ");
                printer.printStringStats(stringsStats, parser.isFullStats());

            }
        }
    }
}
