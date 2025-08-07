package org.bouncycastle.pqc.crypto.newhope;

class Poly {
    static void add(short[] arr_v, short[] arr_v1, short[] arr_v2) {
        for(int v = 0; v < 0x400; ++v) {
            arr_v2[v] = Reduce.barrett(((short)(arr_v[v] + arr_v1[v])));
        }
    }

    static void fromBytes(short[] arr_v, byte[] arr_b) {
    }

    static void fromNTT(short[] arr_v) {
    }

    static void getNoise(short[] arr_v, byte[] arr_b, byte b) {
    }

    private static short normalize(short v) {
    }

    static void pointWise(short[] arr_v, short[] arr_v1, short[] arr_v2) {
    }

    static void toBytes(byte[] arr_b, short[] arr_v) {
    }

    static void toNTT(short[] arr_v) {
    }

    static void uniform(short[] arr_v, byte[] arr_b) {
    }
}

