package dev.leo.sandbox.poll;

import java.util.List;

public final class Lists {
    private Lists() {
    }

    public static <T> T lastOrNull(List<T> items) {
        if (items.isEmpty()) return null;
        return items.getLast();
    }
}
