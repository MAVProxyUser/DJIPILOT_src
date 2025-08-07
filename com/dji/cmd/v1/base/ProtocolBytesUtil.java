package com.dji.cmd.v1.base;

public class ProtocolBytesUtil {
    private static int[] bVa;

    static {
    }

    public static byte[] Kkkkkkkkkk(long v) {
    }

    public static byte[] O0000(float f) {
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static byte Wwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        return arr_b[v];
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        return arr_b != null && v + v1 <= arr_b.length;
    }

    public static byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
        long v2 = 0L;
        if((ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1)) && v1 <= 8) {
            for(int v3 = v1 + v - 1; v3 >= v; --v3) {
                v2 = v2 << 8 | ((long)(arr_b[v3] & 0xFF));
            }
        }
        return v2;
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, int v3) {
        return v3 <= 0 ? ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1) : ((long)ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v, v1, v2, v3));
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, int v3) {
    }

    public static short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1) {
    }

    public static short Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, int v3) {
    }

    public static byte Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, int v1, int v2, int v3) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, byte[] arr_b, int v, int v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte b, byte[] arr_b, int v, int v1, int v2, int v3) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, byte[] arr_b, int v, int v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, byte[] arr_b, int v, int v1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1, int v2) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1, int v2, int v3, int v4) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, byte[] arr_b, int v1, int v2) {
        int v3 = 0;
        if((ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_b, v1, v2)) && v2 <= 8) {
            while(v3 < v2) {
                arr_b[v3 + v1] = (byte)(((int)(v >> v3 * 8 & 0xFFL)));
                ++v3;
            }
            v3 = 1;
        }
        return v3 != 0;
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, byte[] arr_b, int v1, int v2, int v3, int v4) {
        if(v4 > 0) {
            return v >= 0x7FFFFFFFL || v4 > 0x20 ? false : ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((int)v), arr_b, v1, v2, v3, v4);
        }
        return ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_b, v1, v2);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, byte[] arr_b, int v1, int v2) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, byte[] arr_b, int v1, int v2, int v3, int v4) {
        return v4 <= 0 ? ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_b, v1, v2) : ProtocolBytesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_b, v1, v2, v3, v4);
    }

    public static byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v, long v1) {
    }

    public static void arraycopy(Object object0, int v, Object object1, int v1, int v2) {
    }
}

