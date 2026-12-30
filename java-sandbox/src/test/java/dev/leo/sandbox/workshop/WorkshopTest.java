package dev.leo.sandbox.workshop;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class WorkshopTest {

    @Test
    void signUpTakesOnePlace() {
        Workshop pottery = new Workshop(2);

        assertTrue(pottery.signUp("Ana"));
        assertEquals(1, pottery.placesLeft());
    }

    @Test
    void placesLeftIsCorrectWithNullSignup() {
        Workshop pottery = new Workshop(2);
        assertThrows(NullPointerException.class, () -> pottery.signUp(null));

        assertEquals(2, pottery.placesLeft());
    }

    @Test
    void signUpIsRefusedWhenFull() {
        Workshop pottery = new Workshop(1);
        pottery.signUp("Ana");

        assertFalse(pottery.signUp("Mihai"));
        assertEquals(0, pottery.placesLeft());
    }

    @Test
    void nullNameIsRejected() {
        assertThrows(NullPointerException.class, () -> new Workshop(2).signUp(null));
    }

    @Test
    void workshopNeedsAtLeastOnePlace() {
        assertThrows(IllegalArgumentException.class, () -> new Workshop(0));
    }

    // 8 people click at the same moment, 3 places. Repeated 2,000 times,
    // because this bug only shows up when the timing is unlucky.
    @Test
    void neverSellsMorePlacesThanItHas() throws InterruptedException {
        for (int round = 1; round <= 2_000; round++) {
            Workshop pottery = new Workshop(3);
            assertEquals(3, signUpAtTheSameMoment(pottery, 8), "people told yes, round " + round);
            assertEquals(0, pottery.placesLeft(), "places left, round " + round);
        }
    }

    @Test
    void namesAreInSignUpOrder() {
        Workshop pottery = new Workshop(3);
        pottery.signUp("Mihai");
        pottery.signUp("Ana");

        assertEquals(List.of("Mihai", "Ana"), pottery.getNames());
    }

    @Test
    void namesAreEmptyBeforeAnyoneSignsUp() {
        assertEquals(List.of(), new Workshop(3).getNames());
    }

    @Test
    void printedNamesDoNotChangeWhenSomeoneSignsUpLater() {
        Workshop pottery = new Workshop(3);
        pottery.signUp("Ana");
        List<String> printed = pottery.getNames();

        pottery.signUp("Mihai");

        assertEquals(List.of("Ana"), printed);
    }

    @Test
    void namesCannotBeChangedFromOutside() {
        Workshop pottery = new Workshop(3);
        pottery.signUp("Ana");

        assertThrows(UnsupportedOperationException.class, () -> pottery.getNames().add("Mihai"));
    }

    // Starts one thread per person, returns how many got "true". Grader code, no need to study it.
    private int signUpAtTheSameMoment(Workshop workshop, int people) throws InterruptedException {
        CountDownLatch startSignal = new CountDownLatch(1);
        AtomicInteger accepted = new AtomicInteger();
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < people; i++) {
            String name = "Person " + i;
            Thread thread = new Thread(() -> {
                try {
                    startSignal.await();
                } catch (InterruptedException e) {
                    return;
                }
                if (workshop.signUp(name)) {
                    accepted.incrementAndGet();
                }
            });
            threads.add(thread);
            thread.start();
        }
        startSignal.countDown();
        for (Thread thread : threads) {
            thread.join();
        }
        return accepted.get();
    }
}