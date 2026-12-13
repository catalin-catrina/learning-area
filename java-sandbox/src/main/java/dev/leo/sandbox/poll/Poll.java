// null policy: NPE

package dev.leo.sandbox.poll;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;

public record Poll(List<String> options) {
    public Poll {
        Objects.requireNonNull(options, "options can't be null");
        options = List.copyOf(options); // Also rejects null elements with NPE

        if (options.size() < 2) throw new IllegalArgumentException("options length has to be >= 2");
        if (new HashSet<>(options).size() != options.size())
            throw new IllegalArgumentException("no duplicates allowed");
    }
}
