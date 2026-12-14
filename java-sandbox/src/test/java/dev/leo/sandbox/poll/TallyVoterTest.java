package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TallyVoterTest {

    private final Poll drinks = new Poll(List.of("Tea", "Coffee", "Juice", "Water"));
    private final Voter ana = new Voter("ana@mail.com", "Ana");
    private final Voter bob = new Voter("bob@mail.com", "Bob");

    @Test
    void voterVoteIsCounted() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Tea");
        assertEquals(1, tally.count("Tea"));
    }

    @Test
    void differentVotersCanBothVote() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Tea");
        tally.vote(bob, "Tea");
        assertEquals(2, tally.count("Tea"));
    }

    @Test
    void differentEmailsSameDisplayNameCanBothVote() {
        Tally tally = new Tally(drinks);
        Voter differentEmailAna = new Voter("anamaria@mail.com", "Ana");
        tally.vote(ana, "Tea");
        tally.vote(differentEmailAna, "Tea");
        assertEquals(2, tally.count("Tea"));
    }

    @Test
    void sameVoterCannotVoteTwice() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Tea");
        Voter anaAgain = new Voter("ANA@mail.com", "Ana P.");
        assertThrows(IllegalStateException.class, () -> tally.vote(anaAgain, "Coffee"));
        assertEquals(0, tally.count("Coffee"));
    }

    @Test
    void voteTwiceThrowsBeforeIncorrectOption() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Tea");
        Voter anaAgain = new Voter("ANA@mail.com", "Ana P.");
        assertThrows(IllegalStateException.class, () -> tally.vote(anaAgain, "Beer"));
    }

    @Test
    void rejectedVoteDoesNotUseUpTheVoter() {
        Tally tally = new Tally(drinks);
        assertThrows(IllegalArgumentException.class, () -> tally.vote(ana, "Beer"));
        tally.vote(ana, "Tea");
        assertEquals(1, tally.count("Tea"));
    }

    @Test
    void closedTallyRejectsVoterVote() {
        Tally tally = new Tally(drinks);
        tally.close();
        assertThrows(IllegalStateException.class, () -> tally.vote(ana, "Tea"));
    }

    @Test
    void nullVoterIsRejected() {
        Tally tally = new Tally(drinks);
        assertThrows(NullPointerException.class, () -> tally.vote(null, "Tea"));
    }
}