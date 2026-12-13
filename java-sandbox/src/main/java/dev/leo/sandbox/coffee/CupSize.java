package dev.leo.sandbox.coffee;

public enum CupSize {
    SMALL(250), MEDIUM(350), LARGE(450);

    private final int ml;

    CupSize(int ml) {
        this.ml = ml;
    }

    public int ml() {
        return ml;
    }

    public static CupSize parse(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("raw can't be null or empty");
        }
        String parsedRaw = raw.trim().toUpperCase();
        return CupSize.valueOf(parsedRaw);
    }
}
