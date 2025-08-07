package org.bouncycastle.pqc.crypto.newhope;

import java.security.SecureRandom;

class NewHope {
    public static final int AGREEMENT_SIZE;
    public static final int POLY_SIZE;
    public static final int SENDA_BYTES;
    public static final int SENDB_BYTES;
    private static final boolean STATISTICAL_TEST;

    static void decodeA(short[] arr_v, byte[] arr_b, byte[] arr_b1) {
        Poly.fromBytes(arr_v, arr_b1);
        System.arraycopy(arr_b1, 0x700, arr_b, 0, 0x20);
    }

    static void decodeB(short[] arr_v, short[] arr_v1, byte[] arr_b) {
    }

    static void encodeA(byte[] arr_b, short[] arr_v, byte[] arr_b1) {
    }

    static void encodeB(byte[] arr_b, short[] arr_v, short[] arr_v1) {
        Poly.toBytes(arr_b, arr_v);
        for(int v = 0; v < 0x100; ++v) {
            arr_b[v + 0x700] = (byte)(arr_v1[v * 4 + 3] << 6 | (arr_v1[v * 4] | arr_v1[v * 4 + 1] << 2 | arr_v1[v * 4 + 2] << 4));
        }
    }

    static void generateA(short[] arr_v, byte[] arr_b) {
    }

    public static void keygen(SecureRandom secureRandom0, byte[] arr_b, short[] arr_v) {
    }

    static void sha3(byte[] arr_b) {
    }

    public static void sharedA(byte[] arr_b, short[] arr_v, byte[] arr_b1) {
        short[] arr_v1 = new short[0x400];
        short[] arr_v2 = new short[0x400];
        NewHope.decodeB(arr_v1, arr_v2, arr_b1);
        short[] arr_v3 = new short[0x400];
        Poly.pointWise(arr_v, arr_v1, arr_v3);
        Poly.fromNTT(arr_v3);
        ErrorCorrection.rec(arr_b, arr_v3, arr_v2);
        NewHope.sha3(arr_b);
    }

    public static void sharedB(SecureRandom secureRandom0, byte[] arr_b, byte[] arr_b1, byte[] arr_b2) {
    }
}

