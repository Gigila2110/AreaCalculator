package com.example.areacalculator;

public final class AreaCalculator {

    private AreaCalculator() {
    }

    public static double circle(double radius) {
        return Math.PI * radius * radius;
    }
}