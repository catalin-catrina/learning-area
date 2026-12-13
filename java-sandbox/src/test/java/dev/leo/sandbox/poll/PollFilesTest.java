package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PollFilesTest {

    @TempDir
    Path dir; // JUnit makes an empty temporary folder before each test and deletes it after

    private final Poll fallback = new Poll(List.of("Tea", "Coffee"));

    @Test
    void loadReadsOneOptionPerLine() throws IOException {
        Path file = dir.resolve("drinks.txt");
        Files.write(file, List.of("Juice", "Water", "Soda"));

        assertEquals(List.of("Juice", "Water", "Soda"), PollFiles.load(file).options());
    }

    @Test
    void loadPassesMissingFileErrorToTheCaller() {
        Path missing = dir.resolve("missing.txt");
        assertThrows(IOException.class, () -> PollFiles.load(missing));
    }

    @Test
    void loadRejectsAFileWithFewerThanTwoOptions() throws IOException {
        Path file = dir.resolve("one.txt");
        Files.write(file, List.of("Juice"));
        assertThrows(IllegalArgumentException.class, () -> PollFiles.load(file));
    }

    @Test
    void loadOrDefaultReturnsTheFilePollWhenTheFileIsFine() throws IOException {
        Path file = dir.resolve("drinks.txt");
        Files.write(file, List.of("Juice", "Water"));
        assertEquals(List.of("Juice", "Water"), PollFiles.loadOrDefault(file, fallback).options());
    }

    @Test
    void loadOrDefaultReturnsFallbackWhenTheFileIsMissing() {
        Path missing = dir.resolve("missing.txt");
        assertSame(fallback, PollFiles.loadOrDefault(missing, fallback));
    }

    @Test
    void loadOrDefaultDoesNotHideABrokenFile() throws IOException {
        Path file = dir.resolve("dupes.txt");
        Files.write(file, List.of("Juice", "Juice"));
        assertThrows(IllegalArgumentException.class, () -> PollFiles.loadOrDefault(file, fallback));
    }

    @Test
    void loadOrDefaultRejectsNullFallback() {
        Path missing = dir.resolve("missing.txt");
        assertThrows(NullPointerException.class, () -> PollFiles.loadOrDefault(missing, null));
    }
}