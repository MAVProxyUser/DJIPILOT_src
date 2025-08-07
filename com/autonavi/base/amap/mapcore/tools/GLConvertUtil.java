package com.autonavi.base.amap.mapcore.tools;

public class GLConvertUtil {
    public static double convertDouble(byte[] arr_b, int v) {
    }

    public static byte[] convertInt(int v) {
        return new byte[]{((byte)(v & 0xFF)), ((byte)(v >> 8 & 0xFF)), ((byte)(v >> 16 & 0xFF)), ((byte)(v >> 24 & 0xFF))};
    }

    public static byte[] convertShort(int v) {
        return new byte[]{((byte)(v & 0xFF)), ((byte)(v >> 8 & 0xFF))};
    }

    public static byte[] get1BString(String s) {
    }

    public static int getInt(byte[] arr_b, int v) {
    }

    public static int getInt2(byte[] arr_b, int v) {
    }

    public static long getLong(byte[] arr_b, int v) {
    }

    public static short getShort(byte[] arr_b, int v) {
    }

    public static short getShort2(byte[] arr_b, int v) {
    }

    public static String getString(byte[] arr_b, int v, int v1) {
    }

    public static byte[] getSubBytes(byte[] arr_b, int v, int v1) {
    }

    public static int getUShort(byte[] arr_b, int v) {
    }

    public static void moveArray(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    public static void writeInt(byte[] arr_b, int v, int v1) {
        System.arraycopy(GLConvertUtil.convertInt(v1), 0, arr_b, v, 4);
    }

    public static void writeShort(byte[] arr_b, int v, short v1) {
        System.arraycopy(GLConvertUtil.convertShort(v1), 0, arr_b, v, 2);
    }
}

