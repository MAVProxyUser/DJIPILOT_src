package com.google.zxing.common;

import com.google.zxing.ResultPoint;

public class DetectorResult {
    private final BitMatrix bits;
    private final ResultPoint[] points;

    public DetectorResult(BitMatrix bitMatrix0, ResultPoint[] arr_resultPoint) {
        this.bits = bitMatrix0;
        this.points = arr_resultPoint;
    }

    public final BitMatrix getBits() {
    }

    public final ResultPoint[] getPoints() {
    }
}

