import dev.shadrin.file_filter_tool.util.ArgumentParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ArgumentParserTest {
private ArgumentParser parser;
    @BeforeEach
    void setUp() {
        parser = new ArgumentParser();
    }

    @Test
    void testOutputPath() {
        parser.parseArgs(new String[]{"-o","out","f1.txt"});
        assertEquals("out",parser.getOutputPath());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }

    @Test
    void prefixTest() {
        parser.parseArgs(new String[]{"-p","prefix","f1.txt"});
        assertEquals("prefix",parser.getPrefix());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }

    @Test
    void appendTrueTest() {
        parser.parseArgs(new String[]{"-a","f1.txt"});
        assertTrue(parser.isAppend());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }

    @Test
    void shortStatsTrue() {
        parser.parseArgs(new String[]{"-s","f1.txt"});
        assertTrue(parser.isShortStats());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }

    @Test
    void fullStatsTrue() {
        parser.parseArgs(new String[]{"-f","f1.txt"});
        assertTrue(parser.isFullStats());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }

    @Test
    void outputPathWith_P_option() {
        parser.parseArgs(new String[]{"-o","out","-p","prefix","f1.txt"});
        assertEquals("out",parser.getOutputPath());
        assertEquals("prefix",parser.getPrefix());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }

    @Test
    void combineAppendAndShortStats() {
        parser.parseArgs(new String[]{"-s","-a","f1.txt"});
        assertTrue(parser.isShortStats());
        assertTrue(parser.isAppend());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }

    @Test
    void throwsOnBothStatsOption() {
         assertThrows(IllegalArgumentException.class,()-> parser.parseArgs(new String[]{"-s","-f","f1.txt"}));
    }

    @Test
    void outputWithoutArgumentThrowsException() {
        assertThrows(IllegalArgumentException.class,()-> parser.parseArgs(new String[]{"-o"}));
    }

    @Test
    void emptyListOfFilesThrowsException() {
        assertThrows(IllegalArgumentException.class,()-> parser.parseArgs(new String[]{}));
    }

    @Test
    void saveFilePathTest() {
        parser.parseArgs(new String[]{"-o","out","data/f.txt"});
        assertEquals(List.of("data/f.txt"),parser.getInputFiles());
    }

    @Test
    void severalFilesTest() {
        parser.parseArgs(new String[]{"-o","out","data/f.txt","out.txt","any.txt"});
        assertEquals(List.of("data/f.txt","out.txt","any.txt"),parser.getInputFiles());
    }

    @Test
    void optionsInDifferentOrder() {
        parser.parseArgs(new String[]{"-s","-a","-o","out","f1.txt"});
        assertTrue(parser.isShortStats());
        assertTrue(parser.isAppend());
        assertEquals("out",parser.getOutputPath());
        assertEquals(List.of("f1.txt"),parser.getInputFiles());
    }
}
