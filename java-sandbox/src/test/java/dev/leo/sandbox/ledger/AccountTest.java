package dev.leo.sandbox.ledger;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccountTest {

    private final Instant now = Instant.parse("2027-01-02T08:30:00Z");
    private final Account account = new Account("leo");

    private Entry entry(String transferId, String amount) {
        return new Entry("leo", transferId, Money.of(amount), now);
    }

    @Test
    void newAccountIsEmpty() {
        assertEquals("leo", account.accountId());
        assertEquals(Money.of("0"), account.balance());
        assertEquals(List.of(), account.history());
    }

    @Test
    void balanceAddsUpAllEntries() {
        account.add(entry("t-1", "100"));
        account.add(entry("t-2", "-40"));
        account.add(entry("t-3", "0.50"));
        assertEquals(Money.of("60.50"), account.balance());
    }

    @Test
    void historyKeepsTheOrderOfAdding() {
        Entry first = entry("t-5", "100");
        Entry second = entry("t-9", "-40");
        Entry third = entry("t-1", "-10");
        account.add(first);
        account.add(second);
        account.add(third);
        assertEquals(List.of(first, second, third), account.history());
    }

    @Test
    void historyCannotBeChangedFromOutside() {
        account.add(entry("t-1", "100"));
        try {
            account.history().clear();
        } catch (UnsupportedOperationException e) {
            // refusing is fine, and so is clearing only a copy
        }
        assertEquals(1, account.history().size());
        assertEquals(Money.of("100"), account.balance());
    }

    @Test
    void entryOfAnotherAccountIsRejected() {
        Entry mihais = new Entry("mihai", "t-1", Money.of("40"), now);
        assertThrows(IllegalArgumentException.class, () -> account.add(mihais));
    }

    @Test
    void repeatedTransferIsRejectedEvenWithANewMoment() {
        account.add(entry("t-1", "-40"));
        Entry repeated = new Entry("leo", "t-1", Money.of("-40"), now.plusSeconds(1));
        assertThrows(IllegalStateException.class, () -> account.add(repeated));
    }

    @Test
    void sameAmountInTwoTransfersIsAllowed() {
        account.add(entry("t-1", "-40"));
        account.add(entry("t-2", "-40"));
        assertEquals(2, account.history().size());
    }

    @Test
    void nullEntryIsRejected() {
        assertThrows(NullPointerException.class, () -> account.add(null));
    }

    @Test
    void nullAccountIdIsRejected() {
        assertThrows(NullPointerException.class, () -> new Account(null));
    }

    @Test
    void blankAccountIdIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Account(" "));
    }
}