package com.google.zxing.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.util.List;

final class AlignmentPatternFinder {
    private final int[] crossCheckStateCount;
    private final int height;
    private final BitMatrix image;
    private final float moduleSize;
    private final List possibleCenters;
    private final ResultPointCallback resultPointCallback;
    private final int startX;
    private final int startY;
    private final int width;

    AlignmentPatternFinder(BitMatrix bitMatrix0, int v, int v1, int v2, int v3, float f, ResultPointCallback resultPointCallback0) {
    }

    private static float centerFromEnd(int[] arr_v, int v) {
    }

    private float crossCheckVertical(int v, int v1, int v2, int v3) {
        BitMatrix bitMatrix0 = this.image;
        int v4 = bitMatrix0.getHeight();
        int[] arr_v = this.crossCheckStateCount;
        arr_v[0] = 0;
        arr_v[1] = 0;
        arr_v[2] = 0;
        int v5;
        for(v5 = v; v5 >= 0 && (bitMatrix0.get(v1, v5)) && arr_v[1] <= v2; --v5) {
            ++arr_v[1];
        }
        if(v5 >= 0 && arr_v[1] <= v2) {
            while(v5 >= 0 && !bitMatrix0.get(v1, v5) && arr_v[0] <= v2) {
                ++arr_v[0];
                --v5;
            }
            if(arr_v[0] > v2) {
                return NaNf;
            }
            int v6;
            for(v6 = v + 1; v6 < v4 && (bitMatrix0.get(v1, v6)) && arr_v[1] <= v2; ++v6) {
                ++arr_v[1];
            }
            if(v6 != v4 && arr_v[1] <= v2) {
                while(v6 < v4 && !bitMatrix0.get(v1, v6) && arr_v[2] <= v2) {
                    ++arr_v[2];
                    ++v6;
                }
                if(arr_v[2] > v2) {
                    return NaNf;
                }
                if(Math.abs(arr_v[0] + arr_v[1] + arr_v[2] - v3) * 5 >= v3 * 2) {
                    return NaNf;
                }
                return this.foundPatternCross(arr_v) ? AlignmentPatternFinder.centerFromEnd(arr_v, v6) : NaNf;
            }
        }
        return NaNf;
    }

    AlignmentPattern find() throws NotFoundException {
    }

    private boolean foundPatternCross(int[] arr_v) {
    }

    private AlignmentPattern handlePossibleCenter(int[] arr_v, int v, int v1) {
    }
}

