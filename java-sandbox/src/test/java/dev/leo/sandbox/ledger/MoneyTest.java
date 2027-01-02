package dev.leo.sandbox.ledger;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    void amountIsStoredWithTwoDecimals() {
        assertEquals(new BigDecimal("40.00"), Money.of("40").amount());
    }

    @Test
    void sameAmountWrittenDifferentlyIsEqual() {
        assertEquals(Money.of("2.50"), Money.of("2.5"));
    }

    @Test
    void negativeAmountIsAllowed() {
        assertEquals(new BigDecimal("-40.00"), Money.of("-40").amount());
    }

    @Test
    void plusLeavesOriginalMoneyUnchanged() {
        Money originalMoney = Money.of("40");
        Money newMoney = originalMoney.plus(Money.of("20"));
        assertEquals(new BigDecimal("40.00"), originalMoney.amount());
    }

    @Test
    void moreThanTwoDecimalsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> Money.of("2.499"));
    }

    @Test
    void nullAmountIsRejected() {
        assertThrows(NullPointerException.class, () -> new Money(null));
    }

    @Test
    void plusAddsTwoAmounts() {
        assertEquals(Money.of("60.00"), Money.of("100.00").plus(Money.of("-40.00")));
    }

    @Test
    void negateFlipsTheSign() {
        assertEquals(Money.of("-40.00"), Money.of("40.00").negate());
        assertEquals(Money.of("40.00"), Money.of("-40.00").negate());
    }

    @Test
    void anAmountPlusItsNegateIsZero() {
        Money amount = Money.of("40.00");
        assertEquals(Money.of("0"), amount.plus(amount.negate()));
    }

    @Test
    void onlyAmountsBelowZeroAreNegative() {
        assertTrue(Money.of("-0.01").isNegative());
        assertFalse(Money.of("0").isNegative());
        assertFalse(Money.of("0.01").isNegative());
    }
}