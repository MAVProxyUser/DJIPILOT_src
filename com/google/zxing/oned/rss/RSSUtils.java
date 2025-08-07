package com.google.zxing.oned.rss;

public final class RSSUtils {
    private static int combins(int v, int v1) {
        int v2 = v - v1;
        if(v2 > v1) {
            int v3 = v2;
            v2 = v1;
            v1 = v3;
        }
        int v4 = 1;
        int v5 = 1;
        while(v > v1) {
            v4 *= v;
            if(v5 <= v2) {
                v4 /= v5;
                ++v5;
            }
            --v;
        }
        while(v5 <= v2) {
            v4 /= v5;
            ++v5;
        }
        return v4;
    }

    public static int getRSSvalue(int[] arr_v, int v, boolean z) {
        int[] arr_v1 = arr_v;
        int v2 = 0;
        for(int v1 = 0; v1 < arr_v1.length; ++v1) {
            v2 += arr_v1[v1];
        }
        int v3 = arr_v1.length;
        int v4 = v2;
        int v5 = 0;
        int v6 = 0;
        for(int v7 = 0; v5 < v3 - 1; v7 = v8) {
            int v8 = v7 | 1 << v5;
            int v9 = v6;
            int v10 = 1;
            while(v10 < arr_v1[v5]) {
                int v11 = v4 - v10;
                int v12 = v3 - v5;
                int v13 = v12 - 2;
                int v14 = RSSUtils.combins(v11 - 1, v13);
                if((z) && v8 == 0 && v11 - (v12 - 1) >= v12 - 1) {
                    v14 -= RSSUtils.combins(v11 - v12, v13);
                }
                if(v12 - 1 > 1) {
                    int v15 = v11 - v13;
                    int v16 = 0;
                    while(v15 > v) {
                        v16 += RSSUtils.combins(v11 - v15 - 1, v12 - 3);
                        --v15;
                    }
                    v14 -= v16 * (v3 - 1 - v5);
                }
                else if(v11 > v) {
                    --v14;
                }
                v9 += v14;
                ++v10;
                v8 &= ~(1 << v5);
                arr_v1 = arr_v;
            }
            v4 -= v10;
            ++v5;
            arr_v1 = arr_v;
            v6 = v9;
        }
        return v6;
    }
}

