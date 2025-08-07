package org.bouncycastle.math.raw;

public class Interleave {
    private static final long M32;
    private static final long M64;

    public static int expand16to32(int v) {
    }

    public static long expand32to64(int v) {
    }

    public static void expand64To128(long v, long[] arr_v, int v1) {
        long v2 = (v >>> 16 ^ v) & 0xFFFF0000L;
        long v3 = v ^ (v2 ^ v2 << 16);
        long v4 = (v3 >>> 8 ^ v3) & 0xFF000000FF00L;
        long v5 = v3 ^ (v4 ^ v4 << 8);
        long v6 = (v5 >>> 4 ^ v5) & 0xF000F000F000F0L;
        long v7 = v5 ^ (v6 ^ v6 << 4);
        long v8 = (v7 >>> 2 ^ v7) & 0xC0C0C0C0C0C0C0CL;
        long v9 = v7 ^ (v8 ^ v8 << 2);
        long v10 = (v9 >>> 1 ^ v9) & 0x2222222222222222L;
        long v11 = v9 ^ (v10 ^ v10 << 1);
        arr_v[v1] = v11 & 0x5555555555555555L;
        arr_v[v1 + 1] = v11 >>> 1 & 0x5555555555555555L;
    }

    public static int expand8to16(int v) {
        int v1 = v & 0xFF;
        int v2 = (v1 | v1 << 4) & 0xF0F;
        int v3 = (v2 | v2 << 2) & 13107;
        return (v3 | v3 << 1) & 0x5555;
    }

    public static long unshuffle(long v) {
    }
}

