package com.autonavi.base.amap.mapcore;

public class Convert {
    public static final String bytesToHexString(byte[] arr_b) {
    }

    public static void convert1bString(byte[] arr_b, int v, ConvertString convertString0) {
    }

    public static void convert2bString(byte[] arr_b, int v, ConvertString convertString0) {
    }

    public static double convertDouble(byte[] arr_b, int v) {
    }

    public static byte[] convertInt(int v) {
    }

    public static byte[] convertShort(int v) {
    }

    public static byte[] copyString(byte[] arr_b, int v, int v1) {
    }

    public static byte[] covertBytes(byte b) {
        return new byte[]{b};
    }

    public static byte[] get1BString(String s) {
    }

    public static byte[] get2BString(String s) {
    }

    public static boolean getBit(byte b, int v) {
    }

    public static byte[] getDouble(double f) {
    }

    public static int getInt(byte[] arr_b, int v) {
    }

    public static int getNum(byte b, int v, int v1) {
        int v2 = 0x1F - v1;
        return b << v2 >>> v2 >>> v;
    }

    public static int getNum(short v, int v1, int v2) {
    }

    public static short getShort(byte[] arr_b, int v) {
    }

    public static String getString(byte[] arr_b, int v, int v1) {
    }

    public static byte[] getSubBytes(byte[] arr_b, int v, int v1) {
        byte[] arr_b1 = new byte[v1];
        System.arraycopy(arr_b, v, arr_b1, 0, v1);
        return arr_b1;
    }

    public static int getUShort(byte[] arr_b, int v) {
        return ((arr_b[v + 1] & 0xFF) << 8) + (arr_b[v] & 0xFF);
    }

    public static void moveArray(byte[] arr_b, int v, byte[] arr_b1, int v1, int v2) {
    }

    public static void writeInt(byte[] arr_b, int v, int v1) {
    }

    public static void writeShort(byte[] arr_b, int v, short v1) {
    }
}

