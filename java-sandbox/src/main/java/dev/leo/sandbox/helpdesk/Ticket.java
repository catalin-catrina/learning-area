package dev.leo.sandbox.helpdesk;

import java.util.Objects;

public record Ticket(String title, String area, int waitingMinutes, boolean open) {
    public Ticket {
        Objects.requireNonNull(title, "title can't be null");
        Objects.requireNonNull(area, "area can't be null");
        if (waitingMinutes < 0) {
            throw new IllegalArgumentException("waiting minutes can't be less than 0");
        }
    }
}
