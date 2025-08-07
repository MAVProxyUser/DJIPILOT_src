package com.google.android.material.math;

public final class MathUtils {
    public static final float DEFAULT_EPSILON;

    public static float dist(float f, float f1, float f2, float f3) {
    }

    public static float distanceToFurthestCorner(float f, float f1, float f2, float f3, float f4, float f5) {
    }

    public static boolean geq(float f, float f1, float f2) {
        return f + f2 >= f1;
    }

    public static float lerp(float f, float f1, float f2) {
    }

    private static float max(float f, float f1, float f2, float f3) {
        if(f <= f1 || f <= f2 || f <= f3) {
            if(((f1 > f2)) && ((f1 > f3))) {
                return f1;
            }
            return f2 > f3 ? f2 : f3;
        }
        return f;
    }
}

