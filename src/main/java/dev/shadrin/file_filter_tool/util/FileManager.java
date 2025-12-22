package dev.shadrin.file_filter_tool.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * чтение,запись,валидация файлов
 */
public class FileManager {
    private Validator validator;

    public FileManager(Validator validator) {
        this.validator = validator;
    }

    public List<String> readFile(String filePath) throws IOException {
        if (!validator.isFileExist(filePath)) {
            throw new IllegalArgumentException("Файл по указанному пути " + filePath + " не найден");
        }

        List<String> files = new ArrayList<>();
        System.out.println("Выполняется чтение... ");
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
                 //яная кодировка, потому что windows криво перекодирует файл
            String line;
            while ((line = reader.readLine()) != null) {
                files.add(line);
            }
        }
        return files;
    }

    /**
     * для записи + проверка существования дирректории
     */
    public void writeToFile(List<?> data, String filePath, boolean append) {
        File file = new File(filePath);
        if (file.getParent() != null) {
            file.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, append))) {
            for (Object item : data) {
                writer.write(item.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + filePath + e.getMessage());
        }
    }

    /**
     * генерирует имя файла на основе пути, префикса и стандартного имени,
     * возвращает полное имя файла
     */
    public String generateFileName(String outputPath, String prefix, String suffix) {
        //если не указан, используем текущую дирректорию
        if (outputPath == null || outputPath.isEmpty()) {
            return prefix + "." + suffix;
        }

        if (!outputPath.endsWith("/")) {
            outputPath += "/";
        }

        return outputPath + prefix + "." + suffix;
    }
}
