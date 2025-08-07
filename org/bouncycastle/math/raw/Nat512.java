package org.bouncycastle.math.raw;

public abstract class Nat512 {
    public static void mul(int[] arr_v, int[] arr_v1, int[] arr_v2) {
        Nat256.mul(arr_v, arr_v1, arr_v2);
        Nat256.mul(arr_v, 8, arr_v1, 8, arr_v2, 16);
        int v = Nat256.addToEachOther(arr_v2, 8, arr_v2, 16);
        int v1 = v + Nat256.addTo(arr_v2, 24, arr_v2, 16, Nat256.addTo(arr_v2, 0, arr_v2, 8, 0) + v);
        int[] arr_v3 = Nat256.create();
        int[] arr_v4 = Nat256.create();
        int v2 = Nat256.diff(arr_v, 8, arr_v, 0, arr_v3, 0) == Nat256.diff(arr_v1, 8, arr_v1, 0, arr_v4, 0) ? 0 : 1;
        int[] arr_v5 = Nat256.createExt();
        Nat256.mul(arr_v3, arr_v4, arr_v5);
        Nat.addWordAt(0x20, v1 + (v2 == 0 ? Nat.subFrom(16, arr_v5, 0, arr_v2, 8) : Nat.addTo(16, arr_v5, 0, arr_v2, 8)), arr_v2, 24);
    }

    public static void square(int[] arr_v, int[] arr_v1) {
    }
}

