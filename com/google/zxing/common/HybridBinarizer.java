package com.google.zxing.common;

import com.google.zxing.Binarizer;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;

public final class HybridBinarizer extends GlobalHistogramBinarizer {
    private static final int BLOCK_SIZE;
    private static final int BLOCK_SIZE_MASK;
    private static final int BLOCK_SIZE_POWER;
    private static final int MINIMUM_DIMENSION;
    private static final int MIN_DYNAMIC_RANGE;
    private BitMatrix matrix;

    public HybridBinarizer(LuminanceSource luminanceSource0) {
    }

    private static int[][] calculateBlackPoints(byte[] arr_b, int v, int v1, int v2, int v3) {
        int[][] arr2_v = new int[v1][v];
        for(int v4 = 0; v4 < v1; ++v4) {
            for(int v5 = 0; v5 < v; ++v5) {
                int v6 = (v4 << 3 <= v3 - 8 ? v4 << 3 : v3 - 8) * v2 + (v5 << 3 <= v2 - 8 ? v5 << 3 : v2 - 8);
                int v7 = 0;
                int v8 = 0;
                int v9 = 0xFF;
                int v10 = 0;
                while(v10 < 8) {
                    int v11 = v7;
                    for(int v12 = 0; v12 < 8; ++v12) {
                        int v13 = arr_b[v6 + v12] & 0xFF;
                        v11 += v13;
                        if(v13 < v9) {
                            v9 = v13;
                        }
                        if(v13 > v8) {
                            v8 = v13;
                        }
                    }
                    if(v8 - v9 > 24) {
                        ++v10;
                        v6 += v2;
                        while(v10 < 8) {
                            for(int v14 = 0; v14 < 8; ++v14) {
                                v11 += arr_b[v6 + v14] & 0xFF;
                            }
                            ++v10;
                            v6 += v2;
                        }
                    }
                    v7 = v11;
                    ++v10;
                    v6 += v2;
                }
                int v15 = v7 >> 6;
                if(v8 - v9 <= 24) {
                    v15 = v9 / 2;
                    if(v4 > 0 && v5 > 0) {
                        int v16 = (arr2_v[v4 - 1][v5] + arr2_v[v4][v5 - 1] * 2 + arr2_v[v4 - 1][v5 - 1]) / 4;
                        if(v9 < v16) {
                            v15 = v16;
                        }
                    }
                }
                arr2_v[v4][v5] = v15;
            }
        }
        return arr2_v;
    }

    private static void calculateThresholdForBlock(byte[] arr_b, int v, int v1, int v2, int v3, int[][] arr2_v, BitMatrix bitMatrix0) {
    }

    private static int cap(int v, int v1, int v2) {
    }

    @Override  // com.google.zxing.common.GlobalHistogramBinarizer
    public Binarizer createBinarizer(LuminanceSource luminanceSource0) {
    }

    @Override  // com.google.zxing.common.GlobalHistogramBinarizer
    public BitMatrix getBlackMatrix() throws NotFoundException {
    }

    private static void thresholdBlock(byte[] arr_b, int v, int v1, int v2, int v3, BitMatrix bitMatrix0) {
    }
}

