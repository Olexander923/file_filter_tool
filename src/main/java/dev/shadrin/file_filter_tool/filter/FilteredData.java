package dev.shadrin.file_filter_tool.filter;

import java.util.List;

public final class FilteredData {
    private final List<String> integers;
    private final List<String> strings;
    private final List<Double> doubles;

    public FilteredData(List<String> integers, List<String> strings, List<Double> doubles) {
        this.integers = integers;
        this.strings = strings;
        this.doubles = doubles;
    }

    public List<String> getIntegers() {return integers;}

    public List<String> getStrings() {
        return strings;
    }

    public List<Double> getDoubles() {
        return doubles;
    }
}
