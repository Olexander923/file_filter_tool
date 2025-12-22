import dev.shadrin.file_filter_tool.util.FileManager;
import dev.shadrin.file_filter_tool.util.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class FileManagerTest {
    private FileManager fileManager;
    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = mock(Validator.class);
        fileManager = new FileManager(validator);
    }

    @Test
    void generateFileNamePathWithOutput() {
        String outputPath = "out";
        String prefix = "integers";
        String suffix = "txt";
        String result = fileManager.generateFileName(outputPath, prefix, suffix);
        assertEquals("out/integers.txt", result);
    }

    @Test
    void generateFileNamePathWithoutOutput() {
        String outputPath = null;
        String prefix = "integers";
        String suffix = "txt";
        String result = fileManager.generateFileName(outputPath, prefix, suffix);
        assertEquals("integers.txt", result);
    }

    @Test
    void generateFileNamePathWithPrefix() {
        String outputPath = null;
        String prefix = "result_integers";
        String suffix = "txt";
        String result = fileManager.generateFileName(outputPath, prefix, suffix);
        assertEquals("result_integers.txt", result);
    }

    @Test
    void generateFileNamePathWithoutPrefix() {
        String outputPath = null;
        String prefix = "integers";
        String suffix = "txt";
        String result = fileManager.generateFileName(outputPath, prefix, suffix);
        assertEquals("integers.txt", result);
    }
}
