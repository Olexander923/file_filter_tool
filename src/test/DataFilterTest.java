import dev.shadrin.file_filter_tool.filter.DataFilter;
import dev.shadrin.file_filter_tool.filter.FilteredData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;

public class DataFilterTest {
    private DataFilter filter;
    private List<String> inputInteger;
    private List<String> inputDouble;
    private List<String> data;
    @BeforeEach
    void setUp() {
        filter = new DataFilter();
        inputInteger = new ArrayList<>();
        inputDouble = new ArrayList<>();
        data = new ArrayList<>();
    }
    @DisplayName("тесты 'isInteger'")
    @Test
    void isIntegerCorrectSimpleData() {
        String value = "6983469235234758023682347";
        inputInteger.add(value);
        FilteredData result = filter.filterData(inputInteger);
        assertEquals(1,result.getIntegers().size());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @Test
    void isIntegerBigDigit() {
        String value = "9999999999999999999999999999999999999999";
        inputInteger.add(value);
        FilteredData result = filter.filterData(inputInteger);
        assertEquals(1,result.getIntegers().size());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @Test
    void doubleInsteadOfInteger() {
        String value = "1.0";
        inputInteger.add(value);
        FilteredData result = filter.filterData(inputInteger);
        assertEquals(1,result.getDoubles().size());
        assertTrue(result.getIntegers().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @Test
    void isIntegerZeroWithMinusSign() {
        String value = "-0";
        inputInteger.add(value);
        FilteredData result = filter.filterData(inputInteger);
        assertEquals(1,result.getIntegers().size());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @Test
    void isIntegerWithSymbol() {
        String value = "+123";
        inputInteger.add(value);
        FilteredData result = filter.filterData(inputInteger);
        assertEquals(1,result.getIntegers().size());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @Test
    void isIntegerWithWhitespace() {
        String value = "698346 923523 4758 0236 82347";
        inputInteger.add(value);
        FilteredData result = filter.filterData(inputInteger);
        assertEquals(0,result.getIntegers().size());
        assertTrue(result.getDoubles().isEmpty());
        assertFalse(result.getStrings().isEmpty());
    }

    @Test
    void nullOrEmptyValue() {
        String value1 = "";
        String value2 = null;
        inputInteger.add(value1);
        inputInteger.add(value2);
        FilteredData result = filter.filterData(inputInteger);
        assertEquals(0,result.getIntegers().size());
        assertTrue(result.getIntegers().isEmpty());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @DisplayName("тесты 'isDouble'")
    @Test
    void isDoubleCorrectSimpleData() {
     String value = "233.03";
     inputDouble.add(value);
     FilteredData result = filter.filterData(inputDouble);
     assertEquals(1,result.getDoubles().size());
     assertTrue(result.getIntegers().isEmpty());
     assertTrue(result.getStrings().isEmpty());
    }
    @Test
    void isDoubleBigDigit() {
        String value = "9999999999999999999999999999999999999999.999";
        inputDouble.add(value);
        FilteredData result = filter.filterData(inputDouble);
        assertEquals(1,result.getDoubles().size());
        assertTrue(result.getIntegers().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }
    @Test
    void integerInsteadOfDouble() {
        String value = "1";
        inputDouble.add(value);
        FilteredData result = filter.filterData(inputDouble);
        assertEquals(1,result.getIntegers().size());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }
    @Test
    void isDoubleZeroWithMinusSign() {
        String value = "-0.0";
        inputDouble.add(value);
        FilteredData result = filter.filterData(inputDouble);
        assertEquals(1,result.getDoubles().size());
        assertTrue(result.getIntegers().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }
    @Test
    void isDoubleWithSymbol() {
        String value = "+123.11";
        inputDouble.add(value);
        FilteredData result = filter.filterData(inputDouble);
        assertEquals(1,result.getDoubles().size());
        assertTrue(result.getIntegers().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }
    @Test
    void isDoubleWithWhitespace() {
        String value = "698346 923523 4758 0236 82347.545421 5451";
        inputDouble.add(value);
        FilteredData result = filter.filterData(inputDouble);
        assertEquals(0,result.getDoubles().size());
        assertTrue(result.getIntegers().isEmpty());
        assertFalse(result.getStrings().isEmpty());
    }

    @Test
    void nullOrEmptyValueIsDouble() {
        String value1 = "";
        String value2 = null;
        inputDouble.add(value1);
        inputDouble.add(value2);
        FilteredData result = filter.filterData(inputDouble);
        assertEquals(0,result.getDoubles().size());
        assertTrue(result.getIntegers().isEmpty());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @DisplayName("тесты 'filterData'")
    @Test
    void filterDataWithCorrectDistributionData() {
        String integerValue = "6983469235234758023682347";
        String doubleValue = "233.03";
        String stringsValue = "Per aspera as astra";
        data = List.of(integerValue,doubleValue,stringsValue);
        FilteredData result = filter.filterData(data);
        assertEquals(1,result.getStrings().size());
        assertEquals(1,result.getDoubles().size());
        assertEquals(1,result.getIntegers().size());
    }

    @Test
    void filteredDataMixedData() {
        data = List.of("45",
                "3.1415",
                "Lorem ipsum",
                "-0.001",
                "100500",
                "");
        FilteredData result = filter.filterData(data);
        assertEquals(1,result.getStrings().size());
        assertEquals(2,result.getDoubles().size());
        assertEquals(2,result.getIntegers().size());
    }

    @Test
    void filteredDataOnlyNullStrings() {
        data = Arrays.asList(null,null,null);
        FilteredData result = filter.filterData(data);
        assertTrue(result.getIntegers().isEmpty());
        assertTrue(result.getDoubles().isEmpty());
        assertTrue(result.getStrings().isEmpty());
    }

    @Test
    void filteredDataInvalidInputData() {//строки с невалидными числами должны попасть в Strings
        data = Arrays.asList("123abc", "--123", "1.2.3", ".");
        FilteredData result = filter.filterData(data);
        assertEquals(4,result.getStrings().size());
        assertEquals(0,result.getDoubles().size());
        assertEquals(0,result.getIntegers().size());
    }

    @Test
    void filteredDataTooLongString() {
        String tooLongString = "abc";
        int count = 300;
        String repeated = tooLongString.repeat(count);
        data.add(repeated);
        FilteredData result = filter.filterData(data);
        assertEquals(1,result.getStrings().size());
    }
    @Test
    void  filteredDataExponentialDataMustBeDouble() {
        data = List.of("1.5e-10","2E5");
        FilteredData result = filter.filterData(data);
        assertEquals(0,result.getStrings().size());
        assertEquals(2,result.getDoubles().size());
        assertEquals(0,result.getIntegers().size());
    }
}
