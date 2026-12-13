package dev.leo.sandbox;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TemperatureConverterTest {

    @Test
    void freezingPointIs32Fahrenheit() {
        assertEquals(32.0, TemperatureConverter.toFahrenheit(0.0));
    }

    @Test
    void boilingPointIs212Fahrenheit() {
        assertEquals(212.0, TemperatureConverter.toFahrenheit(100.0));
    }

    @Test
    void minusFortyIsTheSameInBothScales() {
        assertEquals(-40.0, TemperatureConverter.toFahrenheit(-40.0));
    }

    @Test
    void boilingPointIs100Celsius() {
        assertEquals(100.0, TemperatureConverter.toCelsius(212.0));
    }

    @Test
    void fiftyFahrenheitIsTenCelsius() {
        assertEquals(10.0, TemperatureConverter.toCelsius(50.0));
    }

    @Test
    void freezingPointIsZeroCelsius() {
        assertEquals(0.0, TemperatureConverter.toCelsius(32.0));
    }
}