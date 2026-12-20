package dev.leo.sandbox.till;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Bill {
    private BigDecimal subtotal = new BigDecimal("0.00");

    public void add(MenuItem item, int quantity) {
        Objects.requireNonNull(item, "item can't be null");
        if (quantity <= 0) throw new IllegalArgumentException("quantity has to be at least 1");

        BigDecimal lineTotal = item.price().multiply(BigDecimal.valueOf(quantity));
        this.subtotal = this.subtotal.add(lineTotal);
    }

    public BigDecimal subtotal() {
        return this.subtotal;
    }

    public BigDecimal vat() {
        return subtotal.multiply(new BigDecimal("0.19")).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal total() {
        return this.subtotal.add(this.vat());
    }

    public List<BigDecimal> split(int count) {
        if (count < 1) throw new IllegalArgumentException("count must be at least 1");

        List<BigDecimal> shares = new ArrayList<>();

        // Convert the total (including VAT) to integer cents so remainder math is exact.
        long totalCents = this.total().movePointRight(2)// e.g. 10.00 -> 1000
                .longValueExact(); // fail loudly if it still doesn't fit as a whole long

        long baseCents = totalCents / count;
        long extraCents = totalCents % count;

        for (int i = 0; i < count; i++) {
            // Give 1 extra cent to the first `extraCents` entries in ArrayList order.
            long shareCents = baseCents + (i < extraCents ? 1 : 0);

            // BigDecimal.valueOf(cents, 2) puts the decimal point back 2 places (334 -> 3.34).
            shares.add(BigDecimal.valueOf(shareCents, 2));
        }

        return shares;
    }
}








