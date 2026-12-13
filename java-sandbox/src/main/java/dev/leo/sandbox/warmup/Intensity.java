package dev.leo.sandbox.warmup;

public enum Intensity {
    LOW(4), MEDIUM(8), HIGH(12);

    private final int caloriesPerMinute;

    Intensity(int caloriesPerMinute) {
        this.caloriesPerMinute = caloriesPerMinute;
    }

    public int caloriesPerMinute() {
        return caloriesPerMinute;
    }
}
