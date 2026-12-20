package dev.leo.sandbox.till;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record MenuItem(String name, BigDecimal price) {
    public MenuItem {
        Objects.requireNonNull(name, "name can't be null");
        Objects.requireNonNull(price, "price can't be null");
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("price can't be < 0");
        }
        if (price.scale() > 2) {
            throw new IllegalArgumentException("price can't have >2 decimals");
        }
        price = price.setScale(2, RoundingMode.HALF_UP);
    }
}
