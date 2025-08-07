package com.google.zxing.common.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

public final class MonochromeRectangleDetector {
    private static final int MAX_MODULES;
    private final BitMatrix image;

    public MonochromeRectangleDetector(BitMatrix bitMatrix0) {
    }

    private int[] blackWhiteRange(int v, int v1, int v2, int v3, boolean z) {
    }

    public ResultPoint[] detect() throws NotFoundException {
    }

    private ResultPoint findCornerFromCenter(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8) throws NotFoundException {
        int v9 = v;
        int v10 = v4;
        for(int[] arr_v = null; v10 < v7 && v10 >= v6 && v9 < v3 && v9 >= v2; arr_v = arr_v1) {
            int[] arr_v1 = v1 == 0 ? this.blackWhiteRange(v10, v8, v2, v3, true) : this.blackWhiteRange(v9, v8, v6, v7, false);
            if(arr_v1 == null) {
                if(arr_v != null) {
                    int v11 = 1;
                    if(v1 == 0) {
                        int v12 = v10 - v5;
                        if(arr_v[0] < v) {
                            if(arr_v[1] > v) {
                                if(v5 > 0) {
                                    v11 = 0;
                                }
                                return new ResultPoint(((float)arr_v[v11]), ((float)v12));
                            }
                            return new ResultPoint(((float)arr_v[0]), ((float)v12));
                        }
                        return new ResultPoint(((float)arr_v[1]), ((float)v12));
                    }
                    int v13 = v9 - v1;
                    if(arr_v[0] < v4) {
                        if(arr_v[1] > v4) {
                            if(v1 < 0) {
                                v11 = 0;
                            }
                            return new ResultPoint(((float)v13), ((float)arr_v[v11]));
                        }
                        return new ResultPoint(((float)v13), ((float)arr_v[0]));
                    }
                    return new ResultPoint(((float)v13), ((float)arr_v[1]));
                }
                throw NotFoundException.getNotFoundInstance();
            }
            v10 += v5;
            v9 += v1;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}

