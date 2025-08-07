package com.google.zxing.oned.rss;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.detector.MathUtils;
import com.google.zxing.oned.OneDReader;

public abstract class AbstractRSSReader extends OneDReader {
    private static final float MAX_AVG_VARIANCE;
    private static final float MAX_FINDER_PATTERN_RATIO;
    private static final float MAX_INDIVIDUAL_VARIANCE;
    private static final float MIN_FINDER_PATTERN_RATIO;
    private final int[] dataCharacterCounters;
    private final int[] decodeFinderCounters;
    private final int[] evenCounts;
    private final float[] evenRoundingErrors;
    private final int[] oddCounts;
    private final float[] oddRoundingErrors;

    @Deprecated
    protected static int count(int[] arr_v) {
        return MathUtils.sum(arr_v);
    }

    protected static void decrement(int[] arr_v, float[] arr_f) {
    }

    protected final int[] getDataCharacterCounters() {
    }

    protected final int[] getDecodeFinderCounters() {
        return this.decodeFinderCounters;
    }

    protected final int[] getEvenCounts() {
    }

    protected final float[] getEvenRoundingErrors() {
    }

    protected final int[] getOddCounts() {
    }

    protected final float[] getOddRoundingErrors() {
    }

    protected static void increment(int[] arr_v, float[] arr_f) {
    }

    protected static boolean isFinderPattern(int[] arr_v) {
    }

    protected static int parseFinderValue(int[] arr_v, int[][] arr2_v) throws NotFoundException {
        for(int v = 0; v < arr2_v.length; ++v) {
            if((AbstractRSSReader.patternMatchVariance(arr_v, arr2_v[v], 0.45f) < 0.2f)) {
                return v;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }
}

