package com.google.zxing.common.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

public final class WhiteRectangleDetector {
    private static final int CORR;
    private static final int INIT_SIZE;
    private final int downInit;
    private final int height;
    private final BitMatrix image;
    private final int leftInit;
    private final int rightInit;
    private final int upInit;
    private final int width;

    public WhiteRectangleDetector(BitMatrix bitMatrix0) throws NotFoundException {
    }

    public WhiteRectangleDetector(BitMatrix bitMatrix0, int v, int v1, int v2) throws NotFoundException {
    }

    private ResultPoint[] centerEdges(ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3) {
    }

    private boolean containsBlackPoint(int v, int v1, int v2, boolean z) {
    }

    public ResultPoint[] detect() throws NotFoundException {
    }

    private ResultPoint getBlackPointOnSegment(float f, float f1, float f2, float f3) {
    }
}

