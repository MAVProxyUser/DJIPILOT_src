package org.bouncycastle.pqc.crypto.sphincs;

class Horst {
    static final int HORST_K;
    static final int HORST_LOGT;
    static final int HORST_SIGBYTES;
    static final int HORST_SKBYTES;
    static final int HORST_T;
    static final int N_MASKS;

    static void expand_seed(byte[] arr_b, byte[] arr_b1) {
    }

    static int horst_sign(HashFunctions hashFunctions0, byte[] arr_b, int v, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3, byte[] arr_b4) {
        byte[] arr_b5 = new byte[0x200000];
        byte[] arr_b6 = new byte[0x3FFFE0];
        Horst.expand_seed(arr_b5, arr_b2);
        for(int v2 = 0; v2 < 0x10000; ++v2) {
            hashFunctions0.hash_n_n(arr_b6, (0xFFFF + v2) * 0x20, arr_b5, v2 * 0x20);
        }
        for(int v3 = 0; v3 < 16; ++v3) {
            int v4 = 1 << 15 - v3;
            long v5 = (long)(v4 - 1);
            int v6 = 0;
            while(v6 < v4) {
                hashFunctions0.hash_2n_n_mask(arr_b6, ((int)((((long)v6) + v5) * 0x20L)), arr_b6, ((int)((((long)(v6 * 2)) + ((long)((1 << 16 - v3) - 1))) * 0x20L)), arr_b3, v3 * 2 * 0x20);
                ++v6;
                v4 = v4;
                v5 = v5;
            }
        }
        int v7 = v;
        int v8 = 0x7E0;
        while(v8 < 0xFE0) {
            arr_b[v7] = arr_b6[v8];
            ++v8;
            ++v7;
        }
        int v9 = 0;
        while(v9 < 0x20) {
            int v10 = (arr_b4[v9 * 2] & 0xFF) + ((arr_b4[v9 * 2 + 1] & 0xFF) << 8);
            int v11 = v7;
            int v12 = 0;
            while(v12 < 0x20) {
                arr_b[v11] = arr_b5[v10 * 0x20 + v12];
                ++v12;
                ++v11;
            }
            int v13 = v10 + 0xFFFF;
            int v14 = 0;
            while(v14 < 10) {
                int v15 = (v13 & 1) == 0 ? v13 - 1 : v13 + 1;
                int v16 = v11;
                int v17 = 0;
                while(v17 < 0x20) {
                    arr_b[v16] = arr_b6[v15 * 0x20 + v17];
                    ++v17;
                    ++v16;
                }
                v13 = (v15 - 1) / 2;
                ++v14;
                v11 = v16;
            }
            ++v9;
            v7 = v11;
        }
        for(int v1 = 0; v1 < 0x20; ++v1) {
            arr_b1[v1] = arr_b6[v1];
        }
        return 0x3400;
    }

    static int horst_verify(HashFunctions hashFunctions0, byte[] arr_b, byte[] arr_b1, int v, byte[] arr_b2, byte[] arr_b3) {
    }
}

