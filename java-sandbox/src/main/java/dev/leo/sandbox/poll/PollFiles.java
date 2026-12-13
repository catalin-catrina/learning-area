package dev.leo.sandbox.poll;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public final class PollFiles {
    private PollFiles() {
    }

    public static Poll load(Path file) throws IOException {
        List<String> lines = Files.readAllLines(file);
        return new Poll(lines);
    }

    public static Poll loadOrDefault(Path file, Poll fallback) {
        Objects.requireNonNull(fallback, "fallback poll can't be null");
        try {
            return load(file);
        } catch (IOException e) {
            return fallback;
        }
    }
}
