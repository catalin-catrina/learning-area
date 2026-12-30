package dev.leo.sandbox.workshop;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Workshop {
    private int places;
    private final List<String> names = new ArrayList<>();

    public Workshop(int places) {
        if (places < 1) {
            throw new IllegalArgumentException("places must be at least 1");
        }
        this.places = places;
    }

    public synchronized boolean signUp(String name) {
        Objects.requireNonNull(name, "name can't be null");

        if (places > 0) {
            this.names.add(name);
            this.places--;
            return true;
        } else {
            return false;
        }
    }

    public synchronized int placesLeft() {
        return this.places;
    }

    public synchronized List<String> getNames() {
        return List.copyOf(this.names);
    }
}
