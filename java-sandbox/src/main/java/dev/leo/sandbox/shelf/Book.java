package dev.leo.sandbox.shelf;

import java.util.Objects;

public record Book(String title, String author, int year) {
    public Book {
        Objects.requireNonNull(title, "title can't be null");
        Objects.requireNonNull(author, "author can't be null");
        if (year < 1) {
            throw new IllegalArgumentException("year can't be <1");
        }
    }

    public boolean isClassic() {
        return year < 1960;
    }
}
