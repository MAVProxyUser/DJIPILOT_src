package org.bouncycastle.pqc.crypto.sphincs;

class Wots {
    static final int WOTS_L;
    static final int WOTS_L1;
    static final int WOTS_LOGW;
    static final int WOTS_LOG_L;
    static final int WOTS_SIGBYTES;
    static final int WOTS_W;

    private static void clear(byte[] arr_b, int v, int v1) {
    }

    static void expand_seed(byte[] arr_b, int v, byte[] arr_b1, int v1) {
    }

    static void gen_chain(HashFunctions hashFunctions0, byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2, int v2, int v3) {
    }

    void wots_pkgen(HashFunctions hashFunctions0, byte[] arr_b, int v, byte[] arr_b1, int v1, byte[] arr_b2, int v2) {
    }

    void wots_sign(HashFunctions hashFunctions0, byte[] arr_b, int v, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3) {
        int[] arr_v = new int[67];
        int v2 = 0;
        int v3;
        for(v3 = 0; v3 < 0x40; v3 += 2) {
            arr_v[v3] = arr_b1[v3 / 2] & 15;
            arr_v[v3 + 1] = (arr_b1[v3 / 2] & 0xFF) >>> 4;
            v2 = v2 + (15 - arr_v[v3]) + (15 - arr_v[v3 + 1]);
        }
        while(v3 < 67) {
            arr_v[v3] = v2 & 15;
            v2 >>>= 4;
            ++v3;
        }
        Wots.expand_seed(arr_b, v, arr_b2, 0);
        for(int v1 = 0; v1 < 67; ++v1) {
            int v4 = v + v1 * 0x20;
            Wots.gen_chain(hashFunctions0, arr_b, v4, arr_b, v4, arr_b3, 0, arr_v[v1]);
        }
    }

    void wots_verify(HashFunctions hashFunctions0, byte[] arr_b, byte[] arr_b1, int v, byte[] arr_b2, byte[] arr_b3) {
    }
}

