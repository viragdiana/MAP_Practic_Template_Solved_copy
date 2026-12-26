package org.example.repository;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TextFileWriter {
    public void write(String fileName, List<String> lines) {
        try {
            Files.write(Path.of(fileName), lines);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot write " + fileName, e);
        }
    }
}
