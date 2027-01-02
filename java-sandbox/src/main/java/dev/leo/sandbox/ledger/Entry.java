package dev.leo.sandbox.ledger;

import java.time.Instant;
import java.util.Objects;

public record Entry(String accountId, String transferId, Money money, Instant createdAt) {
    public Entry {
        Objects.requireNonNull(accountId, "accountId can't be null");
        Objects.requireNonNull(transferId, "transferId can't be null");
        Objects.requireNonNull(money, "money can't be null");
        Objects.requireNonNull(createdAt, "createdAt can't be null");
        if (money.isZero()) {
            throw new IllegalArgumentException("money can't be zero");
        }
        if (accountId.isBlank()) {
            throw new IllegalArgumentException("accountId can't be empty");
        }
        if (transferId.isBlank()) {
            throw new IllegalArgumentException("transferId can't be empty");
        }
    }
}
