package com.google.zxing.aztec.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.aztec.AztecDetectorResult;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.detector.MathUtils;

public final class Detector {
    static final class Point {
        private final int x;
        private final int y;

        Point(int v, int v1) {
        }

        int getX() {
        }

        int getY() {
        }

        ResultPoint toResultPoint() {
            return new ResultPoint(((float)this.getX()), ((float)this.getY()));
        }

        @Override
        public String toString() {
        }
    }

    private static final int[] EXPECTED_CORNER_BITS;
    private boolean compact;
    private final BitMatrix image;
    private int nbCenterLayers;
    private int nbDataBlocks;
    private int nbLayers;
    private int shift;

    static {
    }

    public Detector(BitMatrix bitMatrix0) {
    }

    public AztecDetectorResult detect() throws NotFoundException {
        return this.detect(false);
    }

    public AztecDetectorResult detect(boolean z) throws NotFoundException {
    }

    private static float distance(ResultPoint resultPoint0, ResultPoint resultPoint1) {
    }

    private static float distance(Point detector$Point0, Point detector$Point1) {
    }

    private static ResultPoint[] expandSquare(ResultPoint[] arr_resultPoint, float f, float f1) {
    }

    private void extractParameters(ResultPoint[] arr_resultPoint) throws NotFoundException {
        long v5;
        long v4;
        if((this.isValid(arr_resultPoint[0])) && (this.isValid(arr_resultPoint[1])) && (this.isValid(arr_resultPoint[2])) && (this.isValid(arr_resultPoint[3]))) {
            int v1 = this.nbCenterLayers * 2;
            int[] arr_v = {this.sampleLine(arr_resultPoint[0], arr_resultPoint[1], v1), this.sampleLine(arr_resultPoint[1], arr_resultPoint[2], v1), this.sampleLine(arr_resultPoint[2], arr_resultPoint[3], v1), this.sampleLine(arr_resultPoint[3], arr_resultPoint[0], v1)};
            this.shift = Detector.getRotation(arr_v, v1);
            long v2 = 0L;
            for(int v = 0; v < 4; ++v) {
                int v3 = arr_v[(this.shift + v) % 4];
                if(this.compact) {
                    v4 = v2 << 7;
                    v5 = (long)(v3 >> 1 & 0x7F);
                }
                else {
                    v4 = v2 << 10;
                    v5 = (long)((v3 >> 2 & 0x3E0) + (v3 >> 1 & 0x1F));
                }
                v2 = v4 + v5;
            }
            int v6 = Detector.getCorrectedParameterData(v2, this.compact);
            if(this.compact) {
                this.nbLayers = (v6 >> 6) + 1;
                this.nbDataBlocks = (v6 & 0x3F) + 1;
                return;
            }
            this.nbLayers = (v6 >> 11) + 1;
            this.nbDataBlocks = (v6 & 0x7FF) + 1;
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private ResultPoint[] getBullsEyeCorners(Point detector$Point0) throws NotFoundException {
    }

    private int getColor(Point detector$Point0, Point detector$Point1) {
        float f = Detector.distance(detector$Point0, detector$Point1);
        float f1 = ((float)(detector$Point1.getX() - detector$Point0.getX())) / f;
        float f2 = ((float)(detector$Point1.getY() - detector$Point0.getY())) / f;
        boolean z = this.image.get(detector$Point0.getX(), detector$Point0.getY());
        int v = (int)Math.ceil(f);
        boolean z1 = false;
        float f3 = (float)detector$Point0.getX();
        float f4 = (float)detector$Point0.getY();
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            f3 += f1;
            f4 += f2;
            if(this.image.get(MathUtils.round(f3), MathUtils.round(f4)) != z) {
                ++v2;
            }
        }
        float f5 = ((float)v2) / f;
        if(((f5 > 0.1f)) && ((f5 < 0.9f))) {
            return 0;
        }
        if((f5 <= 0.1f)) {
            z1 = true;
        }
        return z1 == z ? 1 : -1;
    }

    private static int getCorrectedParameterData(long v, boolean z) throws NotFoundException {
    }

    private int getDimension() {
    }

    private Point getFirstDifferent(Point detector$Point0, boolean z, int v, int v1) {
    }

    private Point getMatrixCenter() {
    }

    private ResultPoint[] getMatrixCornerPoints(ResultPoint[] arr_resultPoint) {
    }

    private static int getRotation(int[] arr_v, int v) throws NotFoundException {
    }

    private boolean isValid(int v, int v1) {
    }

    private boolean isValid(ResultPoint resultPoint0) {
    }

    private boolean isWhiteOrBlackRectangle(Point detector$Point0, Point detector$Point1, Point detector$Point2, Point detector$Point3) {
        Point detector$Point4 = new Point(detector$Point0.getX() - 3, detector$Point0.getY() + 3);
        Point detector$Point5 = new Point(detector$Point1.getX() - 3, detector$Point1.getY() - 3);
        Point detector$Point6 = new Point(detector$Point2.getX() + 3, detector$Point2.getY() - 3);
        Point detector$Point7 = new Point(detector$Point3.getX() + 3, detector$Point3.getY() + 3);
        int v = this.getColor(detector$Point7, detector$Point4);
        if(v == 0) {
            return false;
        }
        if(this.getColor(detector$Point4, detector$Point5) != v) {
            return false;
        }
        return this.getColor(detector$Point5, detector$Point6) != v ? false : this.getColor(detector$Point6, detector$Point7) == v;
    }

    private BitMatrix sampleGrid(BitMatrix bitMatrix0, ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3) throws NotFoundException {
    }

    private int sampleLine(ResultPoint resultPoint0, ResultPoint resultPoint1, int v) {
    }
}

