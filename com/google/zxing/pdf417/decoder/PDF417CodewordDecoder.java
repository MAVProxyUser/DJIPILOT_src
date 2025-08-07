package com.google.zxing.pdf417.decoder;

import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.pdf417.PDF417Common;

final class PDF417CodewordDecoder {
    private static final float[][] RATIOS_TABLE;

    static {
    }

    private static int getBitValue(int[] arr_v) {
    }

    private static int getClosestDecodedValue(int[] arr_v) {
        int v = MathUtils.sum(arr_v);
        float[] arr_f = new float[8];
        if(v > 1) {
            for(int v1 = 0; v1 < 8; ++v1) {
                arr_f[v1] = ((float)arr_v[v1]) / ((float)v);
            }
        }
        int v2 = -1;
        float f = 3.402823E+38f;
        for(int v3 = 0; true; ++v3) {
            float[][] arr2_f = PDF417CodewordDecoder.RATIOS_TABLE;
            if(v3 >= arr2_f.length) {
                return v2;
            }
            float[] arr_f1 = arr2_f[v3];
            float f1 = 0.0f;
            for(int v4 = 0; v4 < 8; ++v4) {
                float f2 = arr_f1[v4] - arr_f[v4];
                f1 += f2 * f2;
                if(f1 >= f) {
                    break;
                }
            }
            if((f1 < f)) {
                v2 = PDF417Common.SYMBOL_TABLE[v3];
                f = f1;
            }
        }
        return v2;
    }

    private static int getDecodedCodewordValue(int[] arr_v) {
    }

    static int getDecodedValue(int[] arr_v) {
    }

    private static int[] sampleBitCounts(int[] arr_v) {
    }
}

