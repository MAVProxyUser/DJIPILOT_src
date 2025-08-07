package com.vividsolutions.jts.io;

public class ByteOrderValues {
    public static final int iFA;
    public static final int iFz;

    public static double Wwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, byte[] arr_b, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, int v1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, byte[] arr_b, int v1) {
    }

    public static int getInt(byte[] arr_b, int v) {
    }

    public static long getLong(byte[] arr_b, int v) {
        return v == 1 ? ((long)(arr_b[4] & 0xFF)) << 24 | (((long)(arr_b[3] & 0xFF)) << 0x20 | (((long)(arr_b[1] & 0xFF)) << 0x30 | ((long)(arr_b[0] & 0xFF)) << 56 | ((long)(arr_b[2] & 0xFF)) << 40)) | ((long)(arr_b[5] & 0xFF)) << 16 | ((long)(arr_b[6] & 0xFF)) << 8 | ((long)(arr_b[7] & 0xFF)) : ((long)(arr_b[2] & 0xFF)) << 16 | (((long)(arr_b[3] & 0xFF)) << 24 | (((long)(arr_b[4] & 0xFF)) << 0x20 | (((long)(arr_b[5] & 0xFF)) << 40 | (((long)(arr_b[6] & 0xFF)) << 0x30 | ((long)(arr_b[7] & 0xFF)) << 56)))) | ((long)(arr_b[1] & 0xFF)) << 8 | ((long)(arr_b[0] & 0xFF));
    }
}

