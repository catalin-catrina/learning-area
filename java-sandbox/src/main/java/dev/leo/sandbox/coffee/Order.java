package dev.leo.sandbox.coffee;

public record Order(String customer, CupSize size, int shots) {

    public Order {
        if (customer == null || customer.isBlank())
            throw new IllegalArgumentException("customer can't be null or empty");
        if (size == null) throw new IllegalArgumentException("size can't be null");
        if (shots < 1 || shots > 4) throw new IllegalArgumentException("shots must be between 1-4");
    }
}
