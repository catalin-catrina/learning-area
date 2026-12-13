package dev.leo.sandbox.warmup;

public record Workout(Intensity intensity, int minutes) {
    public Workout {
        if (intensity == null) throw new IllegalArgumentException("intensity must not be null");
        if (minutes < 1 || minutes > 300) throw new IllegalArgumentException("minutes must be 1-300");
    }

    public int calories() {
        return minutes * intensity.caloriesPerMinute();
    }
}
