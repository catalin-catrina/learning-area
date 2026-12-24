package dev.leo.sandbox.shelf;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ShelfTest {
    private final Book dune = new Book("Dune", "Herbert", 1965);
    private final Book hobbit = new Book("The Hobbit", "Tolkien", 1937);
    private final Book lotr = new Book("The Lord of the Rings", "Tolkien", 1954);
    private final Shelf shelf = new Shelf(List.of(dune, hobbit, lotr));

    @Test
    void classicMeansBefore1960() {
        assertTrue(hobbit.isClassic());
        assertFalse(dune.isClassic());
    }

    @Test
    void findWithLambdaKeepsMatchesInShelfOrder() {
        assertEquals(List.of(hobbit, lotr), shelf.find(b -> b.author().equals("Tolkien")));
    }

    @Test
    void findWithMethodReference() {
        assertEquals(List.of(hobbit, lotr), shelf.find(Book::isClassic));
    }

    @Test
    void findReturnsEmptyListWhenNothingMatches() {
        assertEquals(List.of(), shelf.find(b -> b.year() > 2000));
    }

    @Test
    void findRejectsNullRule() {
        assertThrows(NullPointerException.class, () -> shelf.find(null));
    }

    @Test
    void toLinesWithMethodReference() {
        assertEquals(List.of("Dune", "The Hobbit", "The Lord of the Rings"), shelf.toLines(Book::title));
    }

    @Test
    void toLinesWithCustomFormatKeepsShelfOrder() {
        assertEquals(
                List.of("Dune (1965)", "The Hobbit (1937)", "The Lord of the Rings (1954)"),
                shelf.toLines(b -> b.title() + " (" + b.year() + ")"));
    }

    @Test
    void toLinesOnEmptyShelfIsEmpty() {
        assertEquals(List.of(), new Shelf(List.of()).toLines(Book::title));
    }

    @Test
    void toLinesRejectsNullEvenOnEmptyShelf() {
        assertThrows(NullPointerException.class, () -> new Shelf(List.of()).toLines(null));
    }
}