package dev.leo.sandbox.timer;

public class Countdown {
    private final int durationInSeconds;

    public Countdown(int seconds) {
        if (seconds < 0) {
            throw new IllegalArgumentException("seconds cant be negative");
        }
        this.durationInSeconds = seconds;
    }

    public Countdown(int minutes, int seconds) {
        if (seconds < 0 || minutes < 0 || seconds > 59) {
            throw new IllegalArgumentException("seconds and minutes cant be negative and seconds must be between 0-59");
        }
        this(minutes * 60 + seconds);
    }

    public int totalSeconds() {
        return this.durationInSeconds;
    }

    public Countdown tick() {
        if (durationInSeconds == 0) {
            return this;
        }
        return new Countdown(durationInSeconds - 1);
    }

    public boolean isFinished() {
        return durationInSeconds == 0;
    }
}
