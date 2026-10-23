package com.cgvsu.my_classes;

import java.util.function.Function;

public class MyUtils {

    @FunctionalInterface
    public static interface Operation {
        double calculate(double a);
    }

    public static int getYProjection(int degreesAngle, int radius) {
        double radAngle = Math.toRadians(degreesAngle);
        return (int)Math.round(radius * Math.sin(radAngle));
    }

    public static int getXProjection(int degreesAngle, int radius) {
        double radAngle = Math.toRadians(degreesAngle);
        return (int)Math.round(radius * Math.cos(radAngle));
    }

    public static boolean sameZnak(int a,  int b, int direction) {
        if (direction >= 0) {
            return (a <= 0 && b <= 0);
        }
        return (a >= 0 && b >= 0);
    }

}
