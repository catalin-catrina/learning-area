package dev.leo.sandbox.library;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Objects;

public class LoanPolicy {
    public static LocalDate dueDate(LocalDate checkout) {
        Objects.requireNonNull(checkout, "date must not be null");
        LocalDate expiry = checkout.plusDays(14);
        DayOfWeek day = expiry.getDayOfWeek();
        if (day == DayOfWeek.SATURDAY) {
            expiry = expiry.plusDays(2);
        } else if (day == DayOfWeek.SUNDAY) {
            expiry = expiry.plusDays(1);
        }
        return expiry;
    }
}
