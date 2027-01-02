package dev.leo.sandbox.ledger;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Account {
    private final String accountId;
    private final Map<String, Entry> entries = new LinkedHashMap<>();

    public Account(String accountId) {
        Objects.requireNonNull(accountId, "accountId can't be null");
        if (accountId.isBlank()) {
            throw new IllegalArgumentException("accountId can't be blank");
        }
        this.accountId = accountId;
    }

    public String accountId() {
        return this.accountId;
    }

    public void add(Entry entry) {
        Objects.requireNonNull(entry, "entry can't be null");
        if (!Objects.equals(entry.accountId(), accountId)) {
            throw new IllegalArgumentException("can't add entries to another account than your own");
        }
        if (entries.containsKey(entry.transferId())) {
            throw new IllegalStateException("transferId already exists");
        }
        entries.put(entry.transferId(), entry);
    }

    public Money balance() {
        Money balance = Money.of("0");
        for (Entry entry : entries.values()) {
            balance = balance.plus(entry.money());
        }
        return balance;
    }

    public List<Entry> history() {
        return List.copyOf(entries.values());
    }
}
