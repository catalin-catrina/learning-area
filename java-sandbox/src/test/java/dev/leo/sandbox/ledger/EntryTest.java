package dev.leo.sandbox.ledger;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EntryTest {

    private final Instant now = Instant.parse("2027-01-02T08:30:00Z");

    @Test
    void moneyComingInIsAllowed() {
        Entry entry = new Entry("mihai", "t-1", Money.of("40"), now);
        assertEquals("mihai", entry.accountId());
        assertEquals(Money.of("40.00"), entry.money());
    }

    @Test
    void moneyGoingOutIsAllowed() {
        Entry entry = new Entry("leo", "t-1", Money.of("-40"), now);
        assertEquals("leo", entry.accountId());
        assertEquals(Money.of("-40.00"), entry.money());
    }

    @Test
    void oneCentIsAllowed() {
        assertEquals(Money.of("0.01"), new Entry("leo", "t-1", Money.of("0.01"), now).money());
    }

    @Test
    void zeroIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Entry("leo", "t-1", Money.of("0"), now));
    }

    @Test
    void emptyAccountIdIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Entry(" ", "t-1", Money.of("40"), now));
    }

    @Test
    void nullAccountIdIsRejected() {
        assertThrows(NullPointerException.class,
                () -> new Entry(null, "t-1", Money.of("40"), now));
    }

    @Test
    void emptyTransferIdIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Entry("leo", "", Money.of("40"), now));
    }

    @Test
    void nullTransferIdIsRejected() {
        assertThrows(NullPointerException.class,
                () -> new Entry("leo", null, Money.of("40"), now));
    }

    @Test
    void nullMoneyIsRejected() {
        assertThrows(NullPointerException.class,
                () -> new Entry("leo", "t-1", null, now));
    }

    @Test
    void nullMomentIsRejected() {
        assertThrows(NullPointerException.class,
                () -> new Entry("leo", "t-1", Money.of("40"), null));
    }
}