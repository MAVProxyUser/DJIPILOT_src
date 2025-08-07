package com.google.android.vending.licensing.util;

public class Base64 {
    static final boolean $assertionsDisabled;
    private static final byte[] ALPHABET;
    private static final byte[] DECODABET;
    public static final boolean DECODE;
    public static final boolean ENCODE;
    private static final byte EQUALS_SIGN;
    private static final byte EQUALS_SIGN_ENC;
    private static final byte NEW_LINE;
    private static final byte[] WEBSAFE_ALPHABET;
    private static final byte[] WEBSAFE_DECODABET;
    private static final byte WHITE_SPACE_ENC;

    static {
    }

    public static byte[] decode(String s) throws Base64DecoderException {
    }

    public static byte[] decode(byte[] arr_b) throws Base64DecoderException {
    }

    public static byte[] decode(byte[] arr_b, int v, int v1) throws Base64DecoderException {
    }

    public static byte[] decode(byte[] arr_b, int v, int v1, byte[] arr_b1) throws Base64DecoderException {
    }

    private static int decode4to3(byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2) {
    }

    public static byte[] decodeWebSafe(String s) throws Base64DecoderException {
        byte[] arr_b = s.getBytes();
        return Base64.decodeWebSafe(arr_b, 0, arr_b.length);
    }

    public static byte[] decodeWebSafe(byte[] arr_b) throws Base64DecoderException {
    }

    public static byte[] decodeWebSafe(byte[] arr_b, int v, int v1) throws Base64DecoderException {
        return Base64.decode(arr_b, v, v1, Base64.WEBSAFE_DECODABET);
    }

    public static String encode(byte[] arr_b) {
        return Base64.encode(arr_b, 0, arr_b.length, Base64.ALPHABET, true);
    }

    public static String encode(byte[] arr_b, int v, int v1, byte[] arr_b1, boolean z) {
    }

    public static byte[] encode(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2) {
        int v3 = (v1 + 2) / 3 * 4;
        byte[] arr_b2 = new byte[v3 + v3 / v2];
        int v4 = 0;
        int v5 = 0;
        int v6 = 0;
        while(v4 < v1 - 2) {
            int v7 = arr_b[v4 + v] << 24 >>> 8 | arr_b[v4 + 1 + v] << 24 >>> 16 | arr_b[v4 + 2 + v] << 24 >>> 24;
            arr_b2[v5] = arr_b1[v7 >>> 18];
            int v8 = v5 + 1;
            arr_b2[v8] = arr_b1[v7 >>> 12 & 0x3F];
            arr_b2[v5 + 2] = arr_b1[v7 >>> 6 & 0x3F];
            arr_b2[v5 + 3] = arr_b1[v7 & 0x3F];
            v6 += 4;
            if(v6 == v2) {
                arr_b2[v5 + 4] = 10;
                v6 = 0;
            }
            else {
                v8 = v5;
            }
            v4 += 3;
            v5 = v8 + 4;
        }
        if(v4 < v1) {
            Base64.encode3to4(arr_b, v4 + v, v1 - v4, arr_b2, v5, arr_b1);
            if(v6 + 4 == v2) {
                arr_b2[v5 + 4] = 10;
            }
        }
        return arr_b2;
    }

    private static byte[] encode3to4(byte[] arr_b, int v, int v1, byte[] arr_b1, int v2, byte[] arr_b2) {
    }

    public static String encodeWebSafe(byte[] arr_b, boolean z) {
    }
}

