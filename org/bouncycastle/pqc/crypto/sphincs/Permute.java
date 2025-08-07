package org.bouncycastle.pqc.crypto.sphincs;

import org.bouncycastle.util.Pack;

class Permute {
    private static final int CHACHA_ROUNDS;

    void chacha_permute(byte[] arr_b, byte[] arr_b1) {
        int[] arr_v = new int[16];
        for(int v1 = 0; v1 < 16; ++v1) {
            arr_v[v1] = Pack.littleEndianToInt(arr_b1, v1 * 4);
        }
        Permute.permute(12, arr_v);
        for(int v = 0; v < 16; ++v) {
            Pack.intToLittleEndian(arr_v[v], arr_b, v * 4);
        }
    }

    public static void permute(int v, int[] arr_v) {
    }

    protected static int rotl(int v, int v1) {
    }
}

