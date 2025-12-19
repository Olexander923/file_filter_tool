package dev.shadrin.file_filter_tool.filter;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * фильтр для для классификации данных
 */
public final class DataFilter {
    private boolean isInteger(String value) {
        if (value == null || value.isEmpty()) return false;
            String regex = "^[+-]?\\d+$";
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(value);
            return matcher.matches();
    }
    private boolean isDouble(String value) {
        if (value == null || value.isEmpty()) return false;
        try {
            Double.parseDouble(value);
            return true;
        } catch(NumberFormatException e) {
            return false;
        }
    }
    public FilteredData filterData(List<String> data) {
        //передача данных именно как String,
        //потому что число, например 1234567890123456789, не вместит ни один примитив
        List<String> integers = new ArrayList<>();
        List<String> strings = new ArrayList<>();
        List<Double> doubles = new ArrayList<>();

        for(String line : data) {
            if(line == null || line.trim().isEmpty()) {
                continue;// пропуская пустые строки
            }
            if(isInteger(line.trim())) {
                integers.add(line.trim());
            } else if (isDouble(line.trim())) {
                doubles.add(Double.valueOf(line.trim()));
            } else {
                strings.add(line.trim());
            }
        }
        return new FilteredData(integers, strings,doubles);
    }
}

