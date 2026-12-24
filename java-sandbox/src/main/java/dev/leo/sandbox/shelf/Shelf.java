package dev.leo.sandbox.shelf;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public class Shelf {
    private final List<Book> books;

    public Shelf(List<Book> books) {
        this.books = List.copyOf(books);
    }

    public List<Book> find(Predicate<Book> rule) {
        Objects.requireNonNull(rule, "rule can't be null");
        List<Book> out = new ArrayList<>();
        for (Book b : books) {
            if (rule.test(b)) {
                out.add(b);
            }
        }
        return out;
    }

    public List<String> toLines(Function<Book, String> line) {
        Objects.requireNonNull(line, "line can't be null");
        List<String> out = new ArrayList<>();
        for (Book b : books) {
            out.add(line.apply(b));
        }
        return out;
    }
}
