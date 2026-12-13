package dev.leo.sandbox.timer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CountdownTest {

    @Test
    void createdFromSecondsOnly() {
        assertEquals(90, new Countdown(90).totalSeconds());
    }

    @Test
    void createdFromMinutesAndSeconds() {
        assertEquals(150, new Countdown(2, 30).totalSeconds());
    }

    @Test
    void zeroIsFinished() {
        assertTrue(new Countdown(0).isFinished());
    }

    @Test
    void nonZeroIsNotFinished() {
        assertFalse(new Countdown(1).isFinished());
    }

    @Test
    void tickReturnsNewCountdownAndLeavesOriginalAlone() {
        Countdown start = new Countdown(10);
        Countdown next = start.tick();
        assertEquals(9, next.totalSeconds());
        assertEquals(10, start.totalSeconds());
    }

    @Test
    void tickAtZeroStaysAtZero() {
        assertEquals(0, new Countdown(0).tick().totalSeconds());
    }

    @Test
    void negativeSecondsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Countdown(-1));
    }

    @Test
    void negativeSecondsFromMinutesAndSecondsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Countdown(1, -1));
    }

    @Test
    void secondsSixtyOrMoreRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Countdown(1, 60));
    }

    @Test
    void negativeMinutesRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Countdown(-1, 0));
    }
}