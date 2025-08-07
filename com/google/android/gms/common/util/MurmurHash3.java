package com.google.android.gms.common.util;

public class MurmurHash3 {
    public static int murmurhash3_x86_32(byte[] arr_b, int v, int v1, int v2) {
        int v3 = (v1 & -4) + v;
        while(v < v3) {
            int v4 = (arr_b[v] & 0xFF | (arr_b[v + 1] & 0xFF) << 8 | (arr_b[v + 2] & 0xFF) << 16 | arr_b[v + 3] << 24) * 0xCC9E2D51;
            int v5 = v2 ^ (v4 << 15 | v4 >>> 17) * 461845907;
            v2 = (v5 >>> 19 | v5 << 13) * 5 - 430675100;
            v += 4;
        }
        int v6 = 0;
        switch(v1 & 3) {
            case 1: {
            label_12:
                int v7 = (arr_b[v3] & 0xFF | v6) * 0xCC9E2D51;
                v2 ^= (v7 >>> 17 | v7 << 15) * 461845907;
            label_14:
                int v8 = v2 ^ v1;
                int v9 = (v8 ^ v8 >>> 16) * -2048144789;
                int v10 = (v9 ^ v9 >>> 13) * -1028477387;
                return v10 ^ v10 >>> 16;
            }
            case 2: {
                v6 |= (arr_b[v3 + 1] & 0xFF) << 8;
                goto label_12;
            }
            case 3: {
                v6 = (arr_b[v3 + 2] & 0xFF) << 16;
                v6 |= (arr_b[v3 + 1] & 0xFF) << 8;
                goto label_12;
            }
            default: {
                goto label_14;
            }
        }
    }
}

