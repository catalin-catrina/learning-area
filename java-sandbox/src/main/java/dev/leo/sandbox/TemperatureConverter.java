package dev.leo.sandbox;

public class TemperatureConverter {
    public static double toFahrenheit(double tempInCelsius) {
        return tempInCelsius * 9 / 5 + 32;
    }

    public static double toCelsius(double tempInFahrenheit) {
        return (tempInFahrenheit - 32) * 5 / 9;
    }
}
