package dev.leo.sandbox.coffee;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CoffeeTest {

    // --- CupSize ---
    @Test
    void sizeKnowsItsVolume() {
        assertEquals(350, CupSize.MEDIUM.ml());
    }

    @Test
    void parseIgnoresCaseAndSpaces() {
        assertEquals(CupSize.LARGE, CupSize.parse("  large "));
    }

    @Test
    void parseRejectsUnknownSize() {
        assertThrows(IllegalArgumentException.class, () -> CupSize.parse("huge"));
    }

    @Test
    void parseRejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> CupSize.parse(null));
    }

    // --- Order ---
    @Test
    void orderKeepsItsValues() {
        Order o = new Order("Ana", CupSize.SMALL, 2);
        assertEquals("Ana", o.customer());
        assertEquals(CupSize.SMALL, o.size());
        assertEquals(2, o.shots());
    }

    @Test
    void ordersWithSameValuesAreEqual() {
        assertEquals(new Order("Ana", CupSize.SMALL, 2), new Order("Ana", CupSize.SMALL, 2));
    }

    @Test
    void orderRejectsBlankCustomer() {
        assertThrows(IllegalArgumentException.class, () -> new Order("  ", CupSize.SMALL, 1));
    }

    @Test
    void orderRejectsNullCustomer() {
        assertThrows(IllegalArgumentException.class, () -> new Order(null, CupSize.SMALL, 1));
    }

    @Test
    void orderRejectsNullSize() {
        assertThrows(IllegalArgumentException.class, () -> new Order("Ana", null, 1));
    }

    @Test
    void orderRejectsZeroShots() {
        assertThrows(IllegalArgumentException.class, () -> new Order("Ana", CupSize.SMALL, 0));
    }

    @Test
    void orderRejectsNegativeShots() {
        assertThrows(IllegalArgumentException.class, () -> new Order("Ana", CupSize.SMALL, -1));
    }

    @Test
    void orderRejectsOverFourShots() {
        assertThrows(IllegalArgumentException.class, () -> new Order("Ana", CupSize.SMALL, 5));
    }

    @Test
    void orderAcceptsOneShot() {
        assertEquals(1, new Order("Ana", CupSize.SMALL, 1).shots());
    }

    @Test
    void orderAcceptsFourShots() {
        assertEquals(4, new Order("Ana", CupSize.SMALL, 4).shots());
    }

    // --- Pricing ---
    @Test
    void singleShotPaysBasePrice() {
        PriceRule rule = new StandardPricing();
        assertEquals(1100, rule.priceCents(new Order("Ana", CupSize.MEDIUM, 1)));
    }

    @Test
    void extraShotsCostExtra() {
        PriceRule rule = new StandardPricing();
        assertEquals(1600, rule.priceCents(new Order("Ana", CupSize.LARGE, 3)));
    }
}