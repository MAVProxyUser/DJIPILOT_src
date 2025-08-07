package com.google.zxing.oned.rss;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public final class RSS14Reader extends AbstractRSSReader {
    private static final int[][] FINDER_PATTERNS;
    private static final int[] INSIDE_GSUM;
    private static final int[] INSIDE_ODD_TOTAL_SUBSET;
    private static final int[] INSIDE_ODD_WIDEST;
    private static final int[] OUTSIDE_EVEN_TOTAL_SUBSET;
    private static final int[] OUTSIDE_GSUM;
    private static final int[] OUTSIDE_ODD_WIDEST;
    private final List possibleLeftPairs;
    private final List possibleRightPairs;

    static {
    }

    public RSS14Reader() {
        this.possibleLeftPairs = new ArrayList();
        this.possibleRightPairs = new ArrayList();
    }

    private static void addOrTally(Collection collection0, Pair pair0) {
    }

    private void adjustOddEvenCounts(boolean z, int v) throws NotFoundException {
    }

    private static boolean checkChecksum(Pair pair0, Pair pair1) {
    }

    private static Result constructResult(Pair pair0, Pair pair1) {
    }

    private DataCharacter decodeDataCharacter(BitArray bitArray0, FinderPattern finderPattern0, boolean z) throws NotFoundException {
    }

    private Pair decodePair(BitArray bitArray0, boolean z, int v, Map map0) {
        try {
            int[] arr_v = this.findFinderPattern(bitArray0, z);
            FinderPattern finderPattern0 = this.parseFoundFinderPattern(bitArray0, v, z, arr_v);
            ResultPointCallback resultPointCallback0 = map0 == null ? null : ((ResultPointCallback)map0.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK));
            if(resultPointCallback0 != null) {
                float f = ((float)(arr_v[0] + arr_v[1])) / 2.0f;
                if(z) {
                    f = ((float)(bitArray0.getSize() - 1)) - f;
                }
                resultPointCallback0.foundPossibleResultPoint(new ResultPoint(f, ((float)v)));
            }
            DataCharacter dataCharacter0 = this.decodeDataCharacter(bitArray0, finderPattern0, true);
            DataCharacter dataCharacter1 = this.decodeDataCharacter(bitArray0, finderPattern0, false);
            return new Pair(dataCharacter0.getValue() * 0x63D + dataCharacter1.getValue(), dataCharacter0.getChecksumPortion() + dataCharacter1.getChecksumPortion() * 4, finderPattern0);
        }
        catch(NotFoundException unused_ex) {
            return null;
        }
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException {
    }

    private int[] findFinderPattern(BitArray bitArray0, boolean z) throws NotFoundException {
        int[] arr_v = this.getDecodeFinderCounters();
        arr_v[0] = 0;
        arr_v[1] = 0;
        arr_v[2] = 0;
        arr_v[3] = 0;
        int v = bitArray0.getSize();
        int v1 = 0;
        int v2 = 0;
        while(v1 < v) {
            v2 = bitArray0.get(v1) ^ 1;
            if(z == v2) {
                break;
            }
            ++v1;
        }
        int v3 = v1;
        int v4 = 0;
        while(v1 < v) {
            if(bitArray0.get(v1) == v2) {
                if(v4 == 3) {
                    if(RSS14Reader.isFinderPattern(arr_v)) {
                        return new int[]{v3, v1};
                    }
                    v3 += arr_v[0] + arr_v[1];
                    arr_v[0] = arr_v[2];
                    arr_v[1] = arr_v[3];
                    arr_v[2] = 0;
                    arr_v[3] = 0;
                    v4 = 2;
                }
                else {
                    ++v4;
                }
                arr_v[v4] = 1;
                v2 ^= 1;
            }
            else {
                ++arr_v[v4];
            }
            ++v1;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private FinderPattern parseFoundFinderPattern(BitArray bitArray0, int v, boolean z, int[] arr_v) throws NotFoundException {
        boolean z1 = bitArray0.get(arr_v[0]);
        int v1;
        for(v1 = arr_v[0] - 1; v1 >= 0 && z1 != bitArray0.get(v1); --v1) {
        }
        int v2 = arr_v[0] - (v1 + 1);
        int[] arr_v1 = this.getDecodeFinderCounters();
        System.arraycopy(arr_v1, 0, arr_v1, 1, arr_v1.length - 1);
        arr_v1[0] = v2;
        int v3 = RSS14Reader.parseFinderValue(arr_v1, RSS14Reader.FINDER_PATTERNS);
        int v4 = arr_v[1];
        return z ? new FinderPattern(v3, new int[]{v1 + 1, arr_v[1]}, bitArray0.getSize() - 1 - (v1 + 1), bitArray0.getSize() - 1 - v4, v) : new FinderPattern(v3, new int[]{v1 + 1, arr_v[1]}, v1 + 1, v4, v);
    }

    @Override  // com.google.zxing.oned.OneDReader
    public void reset() {
        this.possibleLeftPairs.clear();
        this.possibleRightPairs.clear();
    }
}

