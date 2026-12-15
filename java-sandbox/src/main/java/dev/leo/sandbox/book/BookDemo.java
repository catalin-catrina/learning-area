package dev.leo.sandbox.book;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Book {
    private final String isbn;
    private final String title;

    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.isbn);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Book other)) return false;
        return Objects.equals(this.isbn, other.isbn);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Set<Book> books = new HashSet<>();
        books.add(new Book("123", "Dune"));
        books.add(new Book("123", "Dune (2nd ed.)"));
        System.out.println(books.size());
    }
}