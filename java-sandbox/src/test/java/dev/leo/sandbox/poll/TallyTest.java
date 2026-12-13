package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TallyTest {

    private final Poll drinks = new Poll(List.of("Tea", "Coffee", "Juice", "Water"));

    @Test
    void rejectsNullPoll() {
        assertThrows(IllegalArgumentException.class, () -> new Tally(null));
    }

    @Test
    void countIsZeroBeforeAnyVote() {
        Tally tally = new Tally(drinks);
        assertEquals(0, tally.count("Tea"));
    }

    @Test
    void countsVotesPerOption() {
        Tally tally = new Tally(drinks);
        tally.vote("Tea");
        tally.vote("Tea");
        tally.vote("Coffee");

        assertEquals(2, tally.count("Tea"));
        assertEquals(1, tally.count("Coffee"));
        assertEquals(0, tally.count("Juice"));
    }

    @Test
    void voteForUnknownOptionIsRejected() {
        Tally tally = new Tally(drinks);
        assertThrows(IllegalArgumentException.class, () -> tally.vote("Beer"));
    }

    @Test
    void voteRejectsNull() {
        Tally tally = new Tally(drinks);
        assertThrows(NullPointerException.class, () -> tally.vote(null));
    }

    @Test
    void countForUnknownOptionIsRejected() {
        Tally tally = new Tally(drinks);
        assertThrows(IllegalArgumentException.class, () -> tally.count("Beer"));
    }

    @Test
    void noWinnersBeforeAnyVote() {
        Tally tally = new Tally(drinks);
        assertEquals(List.of(), tally.winners());
    }

    @Test
    void singleWinner() {
        Tally tally = new Tally(drinks);
        tally.vote("Juice");
        tally.vote("Juice");
        tally.vote("Tea");

        assertEquals(List.of("Juice"), tally.winners());
    }

    @Test
    void tiedWinnersComeInThePollsOrder() {
        Tally tally = new Tally(drinks);
        tally.vote("Water");
        tally.vote("Coffee");
        tally.vote("Water");
        tally.vote("Coffee");
        tally.vote("Tea");

        assertEquals(List.of("Coffee", "Water"), tally.winners());
    }

    @Test
    void winnersCannotBeModifiedFromOutside() {
        Tally tally = new Tally(drinks);
        tally.vote("Tea");
        assertThrows(UnsupportedOperationException.class, () -> tally.winners().add("Beer"));
    }
}