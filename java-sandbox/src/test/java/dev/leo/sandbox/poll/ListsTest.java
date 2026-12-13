package dev.leo.sandbox.poll;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ListsTest {

    @Test
    void lastOrNullReturnsLastElement() {
        assertEquals("Emma", Lists.lastOrNull(List.of("Dune", "Emma")));
    }

    @Test
    void lastOrNullReturnsNullForEmptyList() {
        assertNull(Lists.lastOrNull(List.of()));
    }
}