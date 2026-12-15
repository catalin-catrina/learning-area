package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TallyChoiceTest {

    private final Poll drinks = new Poll(List.of("Tea", "Coffee", "Juice"));
    private final Voter ana = new Voter("ana@mail.com", "Ana");
    private final Voter bob = new Voter("bob@mail.com", "Bob");

    @Test
    void voterSeesTheOptionTheyPicked() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Coffee");
        assertEquals(Optional.of("Coffee"), tally.voteOf(ana));
    }

    @Test
    void voterWhoHasNotVotedGetsEmpty() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Coffee");
        assertEquals(Optional.empty(), tally.voteOf(bob));
    }

    @Test
    void differentlyCasedEmailSeesOwnChoice() {
        Tally tally = new Tally(drinks);
        Voter anaCasedEmail = new Voter("aNA@mail.com", "Ana");
        tally.vote(ana, "Tea");
        assertEquals(Optional.of("Tea"), tally.voteOf(anaCasedEmail));
    }

    @Test
    void eachVoterSeesTheirOwnChoice() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Tea");
        tally.vote(bob, "Juice");
        assertEquals(Optional.of("Tea"), tally.voteOf(ana));
        assertEquals(Optional.of("Juice"), tally.voteOf(bob));
    }

    @Test
    void anonymousVotesHaveNoVoter() {
        Tally tally = new Tally(drinks);
        tally.vote("Tea");
        assertEquals(Optional.empty(), tally.voteOf(ana));
    }

    @Test
    void choiceStillVisibleAfterClose() {
        Tally tally = new Tally(drinks);
        tally.vote(ana, "Juice");
        tally.close();
        assertEquals(Optional.of("Juice"), tally.voteOf(ana));
    }

    @Test
    void nullVoterIsRejected() {
        Tally tally = new Tally(drinks);
        assertThrows(NullPointerException.class, () -> tally.voteOf(null));
    }
}