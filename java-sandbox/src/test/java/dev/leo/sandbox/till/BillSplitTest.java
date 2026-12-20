package dev.leo.sandbox.till;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BillSplitTest {

    private final MenuItem tea = new MenuItem("Tea", new BigDecimal("2.49"));
    private final MenuItem setMenu = new MenuItem("Set menu", new BigDecimal("8.40"));

    private Bill billTotalling10() {
        Bill bill = new Bill();
        bill.add(setMenu, 1);      // 8.40 + 1.60 VAT = 10.00
        return bill;
    }

    private BigDecimal d(String s) {
        return new BigDecimal(s);
    }

    @Test
    void leftoverCentGoesToTheFirstPerson() {
        assertEquals(List.of(d("3.34"), d("3.33"), d("3.33")), billTotalling10().split(3));
    }

    @Test
    void evenSplitHasNoLeftover() {
        assertEquals(List.of(d("2.50"), d("2.50"), d("2.50"), d("2.50")), billTotalling10().split(4));
    }

    @Test
    void sharesAlwaysAddUpToTheTotal() {
        Bill bill = new Bill();
        bill.add(tea, 2);          // total 5.93
        List<BigDecimal> shares = bill.split(4);
        assertEquals(List.of(d("1.49"), d("1.48"), d("1.48"), d("1.48")), shares);

        BigDecimal sum = d("0.00");
        for (BigDecimal share : shares) {
            sum = sum.add(share);
        }
        assertEquals(bill.total(), sum);
    }

    @Test
    void onePersonPaysTheTotal() {
        Bill bill = new Bill();
        bill.add(tea, 2);
        assertEquals(List.of(d("5.93")), bill.split(1));
    }

    @Test
    void emptyBillMeansEveryonePaysZero() {
        assertEquals(List.of(d("0.00"), d("0.00"), d("0.00")), new Bill().split(3));
    }

    @Test
    void zeroPeopleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> billTotalling10().split(0));
    }

    @Test
    void negativePeopleIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> billTotalling10().split(-2));
    }
}