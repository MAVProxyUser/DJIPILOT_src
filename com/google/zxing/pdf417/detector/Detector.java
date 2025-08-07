package com.google.zxing.pdf417.detector;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public final class Detector {
    private static final int BARCODE_MIN_HEIGHT;
    private static final int[] INDEXES_START_PATTERN;
    private static final int[] INDEXES_STOP_PATTERN;
    private static final float MAX_AVG_VARIANCE;
    private static final float MAX_INDIVIDUAL_VARIANCE;
    private static final int MAX_PATTERN_DRIFT;
    private static final int MAX_PIXEL_DRIFT;
    private static final int ROW_STEP;
    private static final int SKIPPED_ROW_COUNT_MAX;
    private static final int[] START_PATTERN;
    private static final int[] STOP_PATTERN;

    static {
        Detector.INDEXES_START_PATTERN = new int[]{0, 4, 1, 5};
        Detector.INDEXES_STOP_PATTERN = new int[]{6, 2, 7, 3};
        Detector.START_PATTERN = new int[]{8, 1, 1, 1, 1, 1, 1, 3};
        Detector.STOP_PATTERN = new int[]{7, 1, 1, 3, 1, 1, 1, 2, 1};
    }

    private static void copyToResult(ResultPoint[] arr_resultPoint, ResultPoint[] arr_resultPoint1, int[] arr_v) {
    }

    public static PDF417DetectorResult detect(BinaryBitmap binaryBitmap0, Map map0, boolean z) throws NotFoundException {
    }

    private static List detect(boolean z, BitMatrix bitMatrix0) {
    }

    private static int[] findGuardPattern(BitMatrix bitMatrix0, int v, int v1, int v2, boolean z, int[] arr_v, int[] arr_v1) {
    }

    private static ResultPoint[] findRowsWithPattern(BitMatrix bitMatrix0, int v, int v1, int v2, int v3, int[] arr_v) {
        int v11;
        int v5;
        int[] arr_v3;
        ResultPoint[] arr_resultPoint = new ResultPoint[4];
        int[] arr_v1 = new int[arr_v.length];
        int v4 = v2;
        while(v4 < v) {
            int[] arr_v2 = Detector.findGuardPattern(bitMatrix0, v3, v4, v1, false, arr_v, arr_v1);
            if(arr_v2 != null) {
                do {
                    arr_v3 = arr_v2;
                    if(v4 <= 0) {
                        arr_resultPoint[0] = new ResultPoint(((float)arr_v3[0]), ((float)v4));
                        arr_resultPoint[1] = new ResultPoint(((float)arr_v3[1]), ((float)v4));
                        v5 = 1;
                        goto label_19;
                    }
                    --v4;
                    arr_v2 = Detector.findGuardPattern(bitMatrix0, v3, v4, v1, false, arr_v, arr_v1);
                }
                while(arr_v2 != null);
                ++v4;
                arr_resultPoint[0] = new ResultPoint(((float)arr_v3[0]), ((float)v4));
                arr_resultPoint[1] = new ResultPoint(((float)arr_v3[1]), ((float)v4));
                v5 = 1;
                goto label_19;
            }
            v4 += 5;
        }
        v5 = 0;
    label_19:
        int v6 = v4 + 1;
        if(v5 != 0) {
            int v7 = (int)arr_resultPoint[0].getX();
            int v8 = (int)arr_resultPoint[1].getX();
            int v9 = v6;
            int v10 = 0;
            while(v9 < v) {
                v11 = v10;
                int[] arr_v4 = Detector.findGuardPattern(bitMatrix0, v7, v9, v1, false, arr_v, arr_v1);
                if(arr_v4 != null && Math.abs(v7 - arr_v4[0]) < 5 && Math.abs(v8 - arr_v4[1]) < 5) {
                    v10 = 0;
                }
                else {
                    if(v11 > 25) {
                        goto label_36;
                    }
                    v10 = v11 + 1;
                }
                ++v9;
            }
            v11 = v10;
        label_36:
            v6 = v9 - (v11 + 1);
            arr_resultPoint[2] = new ResultPoint(((float)v7), ((float)v6));
            arr_resultPoint[3] = new ResultPoint(((float)v8), ((float)v6));
        }
        if(v6 - v4 < 10) {
            Arrays.fill(arr_resultPoint, null);
        }
        return arr_resultPoint;
    }

    private static ResultPoint[] findVertices(BitMatrix bitMatrix0, int v, int v1) {
    }

    private static float patternMatchVariance(int[] arr_v, int[] arr_v1, float f) {
    }
}

