package org.bouncycastle.pqc.crypto.rainbow.util;

public class RainbowUtil {
    public static byte[] convertArray(short[] arr_v) {
        byte[] arr_b = new byte[arr_v.length];
        for(int v = 0; v < arr_v.length; ++v) {
            arr_b[v] = (byte)arr_v[v];
        }
        return arr_b;
    }

    public static short[] convertArray(byte[] arr_b) {
        short[] arr_v = new short[arr_b.length];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_v[v] = (short)(arr_b[v] & 0xFF);
        }
        return arr_v;
    }

    public static byte[][] convertArray(short[][] arr2_v) {
    }

    public static short[][] convertArray(byte[][] arr2_b) {
        short[][] arr2_v = new short[arr2_b.length][arr2_b[0].length];
        for(int v = 0; v < arr2_b.length; ++v) {
            for(int v1 = 0; v1 < arr2_b[0].length; ++v1) {
                arr2_v[v][v1] = (short)(arr2_b[v][v1] & 0xFF);
            }
        }
        return arr2_v;
    }

    public static byte[][][] convertArray(short[][][] arr3_v) {
    }

    public static short[][][] convertArray(byte[][][] arr3_b) {
    }

    public static int[] convertArraytoInt(byte[] arr_b) {
        int[] arr_v = new int[arr_b.length];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_v[v] = arr_b[v] & 0xFF;
        }
        return arr_v;
    }

    public static byte[] convertIntArray(int[] arr_v) {
    }

    public static boolean equals(short[] arr_v, short[] arr_v1) {
    }

    public static boolean equals(short[][] arr2_v, short[][] arr2_v1) {
    }

    public static boolean equals(short[][][] arr3_v, short[][][] arr3_v1) {
    }
}

