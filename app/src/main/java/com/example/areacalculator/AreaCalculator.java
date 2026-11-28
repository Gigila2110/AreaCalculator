package com.example.areacalculator;

public final class AreaCalculator {

    private AreaCalculator() {
    }

    public static double circle(double radius) {
        return Math.PI * radius * radius;
    }

    public static double square(double side) {
        return side * side;
    }
    public static double rectangle(double width, double height) {
        return width * height;
    }
    public static double triangle(double base, double height) {
        return 0.5 * base * height;
    }
}
