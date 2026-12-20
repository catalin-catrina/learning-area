package dev.leo.sandbox.library;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoanPolicyTest {
    @Test
    void sundayDueDateMovesToMonday() {
        LocalDate checkout = LocalDate.of(2026, 12, 20);
        assertEquals(LocalDate.of(2027, 1, 4), LoanPolicy.dueDate(checkout));
    }

    @Test
    void dueDateHandlesNewYearDaysCorrectly() {
        LocalDate checkout = LocalDate.of(2026, 12, 31);
        assertEquals(LocalDate.of(2027, 1, 14), LoanPolicy.dueDate((checkout)));
    }

    @Test
    void saturdayDueDateMovesToMonday() {
        LocalDate checkout = LocalDate.of(2026, 12, 19);   // +14 = Sat 2 Jan
        assertEquals(LocalDate.of(2027, 1, 4), LoanPolicy.dueDate(checkout));
    }
}