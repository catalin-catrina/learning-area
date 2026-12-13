package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PollTest {

    @Test
    void keepsOptionsInTheGivenOrder() {
        Poll poll = new Poll(List.of("Tea", "Coffee", "Juice"));
        assertEquals(List.of("Tea", "Coffee", "Juice"), poll.options());
    }

    @Test
    void rejectsNullValuesInOptions() {
        List<String> options = Arrays.asList("Mocha", null);
        assertThrows(NullPointerException.class, () -> new Poll(options));
    }

    @Test
    void acceptsExactlyTwoOptions() {
        Poll poll = new Poll(List.of("Tea", "Coffee"));
        assertEquals(2, poll.options().size());
    }

    @Test
    void rejectsNullOptions() {
        assertThrows(IllegalArgumentException.class, () -> new Poll(null));
    }

    @Test
    void rejectsFewerThanTwoOptions() {
        assertThrows(IllegalArgumentException.class, () -> new Poll(List.of("Tea")));
    }

    @Test
    void rejectsDuplicateOptions() {
        assertThrows(IllegalArgumentException.class, () -> new Poll(List.of("Tea", "Coffee", "Tea")));
    }

    @Test
    void callerChangingTheirListLaterDoesNotChangeThePoll() {
        List<String> input = new ArrayList<>(List.of("Tea", "Coffee"));
        Poll poll = new Poll(input);

        input.add("Juice");

        assertEquals(2, poll.options().size());
    }

    @Test
    void optionsCannotBeModifiedFromOutside() {
        Poll poll = new Poll(new ArrayList<>(List.of("Tea", "Coffee")));
        assertThrows(UnsupportedOperationException.class, () -> poll.options().add("Juice"));
    }
}