package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TallyWinnerTest {

    private final Poll drinks = new Poll(List.of("Tea", "Coffee", "Juice"));

    @Test
    void noVotesMeansNoWinner() {
        Tally tally = new Tally(drinks);
        assertEquals(Optional.empty(), tally.winner());
    }

    @Test
    void singleLeaderIsTheWinner() {
        Tally tally = new Tally(drinks);
        tally.vote("Tea");
        tally.vote("Tea");
        tally.vote("Coffee");
        assertEquals(Optional.of("Tea"), tally.winner());
    }

    @Test
    void tieAtTheTopMeansNoWinner() {
        Tally tally = new Tally(drinks);
        tally.vote("Tea");
        tally.vote("Coffee");
        assertEquals(Optional.empty(), tally.winner());
    }

    @Test
    void tieBelowTheTopDoesNotMatter() {
        Tally tally = new Tally(drinks);
        tally.vote("Tea");
        tally.vote("Tea");
        tally.vote("Coffee");
        tally.vote("Juice");
        assertEquals(Optional.of("Tea"), tally.winner());
    }

    @Test
    void winnerStillAvailableAfterClose() {
        Tally tally = new Tally(drinks);
        tally.vote("Juice");
        tally.close();
        assertEquals(Optional.of("Juice"), tally.winner());
    }
}