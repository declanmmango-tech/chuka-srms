package com.chuka.srms.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public final class FileUtil {
    private FileUtil() {}

    public static List<String> readAllLines(Path path) throws IOException {
        if (!Files.exists(path)) return new ArrayList<>();
        return Files.readAllLines(path, StandardCharsets.UTF_8);
    }

    public static void writeLine(Path path, String line, boolean append) throws IOException {
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        OpenOption[] options = append
                ? new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.APPEND}
                : new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING};
        Files.write(path, (line + System.lineSeparator()).getBytes(StandardCharsets.UTF_8), options);
    }

    public static void writeAllLines(Path path, List<String> lines) throws IOException {
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        Files.write(path, lines, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public static void clearFile(Path path) throws IOException {
        if (path.getParent() != null) Files.createDirectories(path.getParent());
        Files.write(path, new byte[0], StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}