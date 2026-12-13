package dev.leo.sandbox.poll;

import java.util.HashSet;
import java.util.List;

public record Poll(List<String> options) {
    public Poll {
        if (options == null) throw new IllegalArgumentException("options can't be null");
        if (options.size() < 2) throw new IllegalArgumentException("options length has to be >= 2");
        if (new HashSet<>(options).size() != options.size())
            throw new IllegalArgumentException("no duplicates allowed");
        options = List.copyOf(options);
    }
}
