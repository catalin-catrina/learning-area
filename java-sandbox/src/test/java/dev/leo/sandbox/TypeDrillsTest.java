package dev.leo.sandbox;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TypeDrillsTest {

    // 1. Integer division: a cinema's average rating
    @Test
    void averageKeepsTheFraction() {
        assertEquals(3.5, TypeDrills.average(7, 2));
    }

    @Test
    void averageOfEvenSplit() {
        assertEquals(4.0, TypeDrills.average(8, 2));
    }

    // 2. Overflow: how long a film stays in the cinema, in milliseconds
    @Test
    void oneDayInMillis() {
        assertEquals(86_400_000L, TypeDrills.toMillis(1));
    }

    @Test
    void thirtyDaysInMillis() {
        assertEquals(2_592_000_000L, TypeDrills.toMillis(30));
    }

    // 3. Safe string comparison: membership tier
    @Test
    void premiumIsPremium() {
        assertTrue(TypeDrills.isPremium("PREMIUM"));
    }

    @Test
    void premiumIgnoresCase() {
        assertTrue(TypeDrills.isPremium("premium"));
    }

    @Test
    void premiumBuiltAtRuntimeStillMatches() {
        assertTrue(TypeDrills.isPremium(new String("PREMIUM")));
    }

    @Test
    void basicIsNotPremium() {
        assertFalse(TypeDrills.isPremium("BASIC"));
    }

    @Test
    void nullTierIsNotPremiumAndDoesNotCrash() {
        assertFalse(TypeDrills.isPremium(null));
    }

    // 4. Nullable Integer: seats left in a hall (null booked = nothing booked yet)
    @Test
    void remainingSubtractsBooked() {
        assertEquals(70, TypeDrills.remaining(100, 30));
    }

    @Test
    void remainingWithNoBookingsYet() {
        assertEquals(100, TypeDrills.remaining(100, null));
    }

    @Test
    void moreBookedThanRemaining() {
        assertEquals(0, TypeDrills.remaining(30, 31));
    }

    // 5. Wrapper equality: are two seats in the same row?
    @Test
    void smallRowNumbersMatch() {
        assertTrue(TypeDrills.sameRow(5, 5));
    }

    @Test
    void bigRowNumbersMatch() {
        assertTrue(TypeDrills.sameRow(200, 200));
    }

    @Test
    void differentRowsDoNotMatch() {
        assertFalse(TypeDrills.sameRow(200, 201));
    }

    @Test
    void unknownRowDoesNotMatch() {
        assertFalse(TypeDrills.sameRow(7, null));
    }

    @Test
    void nullRowOnTheLeftDoesNotCrash() {
        assertFalse(TypeDrills.sameRow(null, 7));
    }

    @Test
    void twoUnknownRowsDoNotMatch() {
        assertFalse(TypeDrills.sameRow(null, null));
    }
}