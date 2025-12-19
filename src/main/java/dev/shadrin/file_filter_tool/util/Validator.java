package dev.shadrin.file_filter_tool.util;

import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

public class Validator {
    /**
     * проверка существования файла по пути
     */
    public boolean isFileExist(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            throw new IllegalArgumentException("Путь к файлу не может быть пустым");
        }

        Path path = FileSystems.getDefault().getPath(filePath);
        boolean exists = Files.exists(path) && Files.isRegularFile(path) && Files.isReadable(path);
        System.out.println("Файл " + path + (exists ? " доступен" : " не доступен"));
        return exists;
    }
}
