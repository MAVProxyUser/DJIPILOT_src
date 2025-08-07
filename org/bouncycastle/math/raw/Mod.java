package org.bouncycastle.math.raw;

public abstract class Mod {
    public static void add(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3) {
    }

    private static int getTrailingZeroes(int v) {
    }

    public static int inverse32(int v) {
    }

    private static void inversionResult(int[] arr_v, int v, int[] arr_v1, int[] arr_v2) {
    }

    private static int inversionStep(int[] arr_v, int[] arr_v1, int v, int[] arr_v2, int v1) {
    }

    public static void invert(int[] arr_v, int[] arr_v1, int[] arr_v2) {
    }

    public static int[] random(int[] arr_v) {
    }

    public static void subtract(int[] arr_v, int[] arr_v1, int[] arr_v2, int[] arr_v3) {
        if(Nat.sub(arr_v.length, arr_v1, arr_v2, arr_v3) != 0) {
            Nat.addTo(arr_v.length, arr_v, arr_v3);
        }
    }
}

