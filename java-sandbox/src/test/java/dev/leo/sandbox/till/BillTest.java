package dev.leo.sandbox.till;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BillTest {

    private final MenuItem tea = new MenuItem("Tea", new BigDecimal("2.49"));
    private final MenuItem cake = new MenuItem("Cake", new BigDecimal("4.50"));
    private final MenuItem cookie = new MenuItem("Cookie", new BigDecimal("1.50"));

    @Test
    void emptyBillIsZeroWithTwoDecimals() {
        Bill bill = new Bill();
        assertEquals(new BigDecimal("0.00"), bill.subtotal());
        assertEquals(new BigDecimal("0.00"), bill.vat());
        assertEquals(new BigDecimal("0.00"), bill.total());
    }

    @Test
    void subtotalAddsEveryLine() {
        Bill bill = new Bill();
        bill.add(tea, 2);
        bill.add(cake, 1);
        assertEquals(new BigDecimal("9.48"), bill.subtotal());
    }

    @Test
    void callingAddTwiceIsSameAsQtyTwo() {
        Bill billOne = new Bill();
        Bill billTwo = new Bill();
        billOne.add(tea, 1);
        billOne.add(tea, 1);
        billTwo.add(tea, 2);
        assertEquals(billOne.subtotal(), billTwo.subtotal());
    }

    @Test
    void vatIsRoundedToTheCent() {
        Bill bill = new Bill();
        bill.add(tea, 2);          // 4.98 × 0.19 = 0.9462
        assertEquals(new BigDecimal("0.95"), bill.vat());
    }

    @Test
    void vatRoundsHalfUpAtTheHalfCent() {
        Bill bill = new Bill();
        bill.add(cookie, 1);       // 1.50 × 0.19 = 0.285
        assertEquals(new BigDecimal("0.29"), bill.vat());
    }

    @Test
    void totalIsSubtotalPlusVat() {
        Bill bill = new Bill();
        bill.add(tea, 2);
        assertEquals(new BigDecimal("5.93"), bill.total());
    }

    @Test
    void zeroQuantityIsRejected() {
        Bill bill = new Bill();
        assertThrows(IllegalArgumentException.class, () -> bill.add(tea, 0));
    }

    @Test
    void negativeQuantityIsRejected() {
        Bill bill = new Bill();
        assertThrows(IllegalArgumentException.class, () -> bill.add(tea, -1));
    }

    @Test
    void nullItemIsRejected() {
        Bill bill = new Bill();
        assertThrows(NullPointerException.class, () -> bill.add(null, 1));
    }
}