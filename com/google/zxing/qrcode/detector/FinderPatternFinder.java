package com.google.zxing.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitMatrix;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class FinderPatternFinder {
    static final class CenterComparator implements Serializable, Comparator {
        private final float average;

        private CenterComparator(float f) {
            this.average = f;
        }

        CenterComparator(float f, com.google.zxing.qrcode.detector.FinderPatternFinder.1 finderPatternFinder$10) {
        }

        public int compare(FinderPattern finderPattern0, FinderPattern finderPattern1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
            return this.compare(((FinderPattern)object0), ((FinderPattern)object1));
        }
    }

    static final class FurthestFromAverageComparator implements Serializable, Comparator {
        private final float average;

        private FurthestFromAverageComparator(float f) {
            this.average = f;
        }

        FurthestFromAverageComparator(float f, com.google.zxing.qrcode.detector.FinderPatternFinder.1 finderPatternFinder$10) {
        }

        public int compare(FinderPattern finderPattern0, FinderPattern finderPattern1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static final int CENTER_QUORUM;
    protected static final int MAX_MODULES;
    protected static final int MIN_SKIP;
    private final int[] crossCheckStateCount;
    private boolean hasSkipped;
    private final BitMatrix image;
    private final List possibleCenters;
    private final ResultPointCallback resultPointCallback;

    public FinderPatternFinder(BitMatrix bitMatrix0) {
    }

    public FinderPatternFinder(BitMatrix bitMatrix0, ResultPointCallback resultPointCallback0) {
    }

    private static float centerFromEnd(int[] arr_v, int v) {
        return ((float)(v - arr_v[4] - arr_v[3])) - ((float)arr_v[2]) / 2.0f;
    }

    private boolean crossCheckDiagonal(int v, int v1, int v2, int v3) {
    }

    private float crossCheckHorizontal(int v, int v1, int v2, int v3) {
        BitMatrix bitMatrix0 = this.image;
        int v4 = bitMatrix0.getWidth();
        int[] arr_v = this.getCrossCheckStateCount();
        int v5;
        for(v5 = v; v5 >= 0 && (bitMatrix0.get(v5, v1)); --v5) {
            ++arr_v[2];
        }
        if(v5 < 0) {
            return NaNf;
        }
        while(v5 >= 0 && !bitMatrix0.get(v5, v1) && arr_v[1] <= v2) {
            ++arr_v[1];
            --v5;
        }
        if(v5 >= 0 && arr_v[1] <= v2) {
            while(v5 >= 0 && (bitMatrix0.get(v5, v1)) && arr_v[0] <= v2) {
                ++arr_v[0];
                --v5;
            }
            if(arr_v[0] > v2) {
                return NaNf;
            }
            int v6;
            for(v6 = v + 1; v6 < v4 && (bitMatrix0.get(v6, v1)); ++v6) {
                ++arr_v[2];
            }
            if(v6 == v4) {
                return NaNf;
            }
            while(v6 < v4 && !bitMatrix0.get(v6, v1) && arr_v[3] < v2) {
                ++arr_v[3];
                ++v6;
            }
            if(v6 != v4 && arr_v[3] < v2) {
                while(v6 < v4 && (bitMatrix0.get(v6, v1)) && arr_v[4] < v2) {
                    ++arr_v[4];
                    ++v6;
                }
                if(arr_v[4] >= v2) {
                    return NaNf;
                }
                if(Math.abs(arr_v[0] + arr_v[1] + arr_v[2] + arr_v[3] + arr_v[4] - v3) * 5 >= v3) {
                    return NaNf;
                }
                return FinderPatternFinder.foundPatternCross(arr_v) ? FinderPatternFinder.centerFromEnd(arr_v, v6) : NaNf;
            }
        }
        return NaNf;
    }

    private float crossCheckVertical(int v, int v1, int v2, int v3) {
    }

    final FinderPatternInfo find(Map map0) throws NotFoundException {
    }

    private int findRowSkip() {
    }

    protected static boolean foundPatternCross(int[] arr_v) {
    }

    private int[] getCrossCheckStateCount() {
    }

    protected final BitMatrix getImage() {
        return this.image;
    }

    protected final List getPossibleCenters() {
    }

    protected final boolean handlePossibleCenter(int[] arr_v, int v, int v1, boolean z) {
        int v2 = 0;
        int v3 = arr_v[0] + arr_v[1] + arr_v[2] + arr_v[3] + arr_v[4];
        int v4 = (int)FinderPatternFinder.centerFromEnd(arr_v, v1);
        float f = this.crossCheckVertical(v, v4, arr_v[2], v3);
        if(!Float.isNaN(f)) {
            float f1 = this.crossCheckHorizontal(v4, ((int)f), arr_v[2], v3);
            if(!Float.isNaN(f1) && (!z || (this.crossCheckDiagonal(((int)f), ((int)f1), arr_v[2], v3)))) {
                for(int v5 = 0; v5 < this.possibleCenters.size(); ++v5) {
                    FinderPattern finderPattern0 = (FinderPattern)this.possibleCenters.get(v5);
                    if(finderPattern0.aboutEquals(((float)v3) / 7.0f, f, f1)) {
                        FinderPattern finderPattern1 = finderPattern0.combineEstimate(f, f1, ((float)v3) / 7.0f);
                        this.possibleCenters.set(v5, finderPattern1);
                        v2 = 1;
                        break;
                    }
                }
                if(v2 == 0) {
                    FinderPattern finderPattern2 = new FinderPattern(f1, f, ((float)v3) / 7.0f);
                    this.possibleCenters.add(finderPattern2);
                    ResultPointCallback resultPointCallback0 = this.resultPointCallback;
                    if(resultPointCallback0 != null) {
                        resultPointCallback0.foundPossibleResultPoint(finderPattern2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    private boolean haveMultiplyConfirmedCenters() {
    }

    private FinderPattern[] selectBestPatterns() throws NotFoundException {
    }

    class com.google.zxing.qrcode.detector.FinderPatternFinder.1 {
    }

}

