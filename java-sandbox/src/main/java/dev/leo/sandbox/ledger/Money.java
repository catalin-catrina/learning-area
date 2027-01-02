package dev.leo.sandbox.ledger;

import java.math.BigDecimal;
import java.util.Objects;

public record Money(BigDecimal amount) {
    public Money {
        Objects.requireNonNull(amount, "amount can't be null");
        if (amount.scale() > 2) {
            throw new IllegalArgumentException("amount can't have more than two decimals");
        }
        amount = amount.setScale(2);
    }

    public static Money of(String moneyText) {
        Objects.requireNonNull(moneyText, "moneyText can't be null");
        return new Money(new BigDecimal(moneyText));
    }

    public Money plus(Money money) {
        Objects.requireNonNull(money, "Money can't be null");
        return new Money(this.amount.add(money.amount));
    }

    public Money negate() {
        return new Money(this.amount.negate());
    }

    public boolean isNegative() {
        return this.amount.signum() < 0;
    }

    public boolean isZero() {
        return this.amount.signum() == 0;
    }
}
