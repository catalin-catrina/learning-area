package dev.leo.sandbox.till;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MenuItemTest {

    @Test
    void priceIsStoredWithTwoDecimals() {
        MenuItem tea = new MenuItem("Tea", new BigDecimal("2.5"));
        assertEquals(new BigDecimal("2.50"), tea.price());
    }

    @Test
    void wholeNumberPriceGetsTwoDecimals() {
        MenuItem cake = new MenuItem("Cake", new BigDecimal("3"));
        assertEquals(new BigDecimal("3.00"), cake.price());
    }

    @Test
    void freeItemIsAllowed() {
        MenuItem water = new MenuItem("Water", new BigDecimal("0"));
        assertEquals(new BigDecimal("0.00"), water.price());
    }

    @Test
    void negativePriceIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new MenuItem("Tea", new BigDecimal("-1.00")));
    }

    @Test
    void moreThanTwoDecimalsIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new MenuItem("Tea", new BigDecimal("2.499")));
    }

    @Test
    void nullNameIsRejected() {
        assertThrows(NullPointerException.class,
                () -> new MenuItem(null, new BigDecimal("1.00")));
    }

    @Test
    void nullPriceIsRejected() {
        assertThrows(NullPointerException.class,
                () -> new MenuItem("Tea", null));
    }
}