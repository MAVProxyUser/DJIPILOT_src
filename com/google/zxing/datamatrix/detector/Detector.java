package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.common.detector.WhiteRectangleDetector;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Map;

public final class Detector {
    static final class ResultPointsAndTransitions {
        private final ResultPoint from;
        private final ResultPoint to;
        private final int transitions;

        private ResultPointsAndTransitions(ResultPoint resultPoint0, ResultPoint resultPoint1, int v) {
        }

        ResultPointsAndTransitions(ResultPoint resultPoint0, ResultPoint resultPoint1, int v, com.google.zxing.datamatrix.detector.Detector.1 detector$10) {
        }

        ResultPoint getFrom() {
        }

        ResultPoint getTo() {
            return this.to;
        }

        int getTransitions() {
        }

        @Override
        public String toString() {
        }
    }

    static final class ResultPointsAndTransitionsComparator implements Serializable, Comparator {
        private ResultPointsAndTransitionsComparator() {
        }

        ResultPointsAndTransitionsComparator(com.google.zxing.datamatrix.detector.Detector.1 detector$10) {
        }

        public int compare(ResultPointsAndTransitions detector$ResultPointsAndTransitions0, ResultPointsAndTransitions detector$ResultPointsAndTransitions1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private final BitMatrix image;
    private final WhiteRectangleDetector rectangleDetector;

    public Detector(BitMatrix bitMatrix0) throws NotFoundException {
        this.image = bitMatrix0;
        this.rectangleDetector = new WhiteRectangleDetector(bitMatrix0);
    }

    private ResultPoint correctTopRight(ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3, int v) {
    }

    private ResultPoint correctTopRightRectangular(ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3, int v, int v1) {
    }

    public DetectorResult detect() throws NotFoundException {
    }

    private static int distance(ResultPoint resultPoint0, ResultPoint resultPoint1) {
    }

    private static void increment(Map map0, ResultPoint resultPoint0) {
        Integer integer0 = (Integer)map0.get(resultPoint0);
        map0.put(resultPoint0, Integer.valueOf((integer0 == null ? 1 : 1 + ((int)integer0))));
    }

    private boolean isValid(ResultPoint resultPoint0) {
        return ((resultPoint0.getX() >= 0.0f)) && ((resultPoint0.getX() < ((float)this.image.getWidth()))) && ((resultPoint0.getY() > 0.0f)) && ((resultPoint0.getY() < ((float)this.image.getHeight())));
    }

    private static BitMatrix sampleGrid(BitMatrix bitMatrix0, ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3, int v, int v1) throws NotFoundException {
    }

    private ResultPointsAndTransitions transitionsBetween(ResultPoint resultPoint0, ResultPoint resultPoint1) {
    }

    class com.google.zxing.datamatrix.detector.Detector.1 {
    }

}

