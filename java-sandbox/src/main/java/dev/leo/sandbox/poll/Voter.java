package dev.leo.sandbox.poll;

import java.util.Locale;
import java.util.Objects;

public final class Voter {
    private final String email;
    private final String displayName;

    public Voter(String email, String displayName) {
        Objects.requireNonNull(email, "email must not be null");

        this.email = email;
        this.displayName = displayName;
    }

    public String email() {
        return this.email;
    }

    public String displayName() {
        return this.displayName;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.caseInsensitiveEmail());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Voter other)) return false;
        return Objects.equals(this.caseInsensitiveEmail(), other.caseInsensitiveEmail());
    }

    private String caseInsensitiveEmail() {
        return this.email.toLowerCase(Locale.ROOT);
    }
}
