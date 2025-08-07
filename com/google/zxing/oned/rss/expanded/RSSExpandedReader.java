package com.google.zxing.oned.rss.expanded;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import com.google.zxing.oned.rss.AbstractRSSReader;
import com.google.zxing.oned.rss.DataCharacter;
import com.google.zxing.oned.rss.FinderPattern;
import java.util.List;
import java.util.Map;

public final class RSSExpandedReader extends AbstractRSSReader {
    private static final int[] EVEN_TOTAL_SUBSET;
    private static final int[][] FINDER_PATTERNS;
    private static final int[][] FINDER_PATTERN_SEQUENCES;
    private static final int FINDER_PAT_A;
    private static final int FINDER_PAT_B;
    private static final int FINDER_PAT_C;
    private static final int FINDER_PAT_D;
    private static final int FINDER_PAT_E;
    private static final int FINDER_PAT_F;
    private static final int[] GSUM;
    private static final int MAX_PAIRS;
    private static final int[] SYMBOL_WIDEST;
    private static final int[][] WEIGHTS;
    private final List pairs;
    private final List rows;
    private final int[] startEnd;
    private boolean startFromEven;

    static {
    }

    private void adjustOddEvenCounts(int v) throws NotFoundException {
    }

    private boolean checkChecksum() {
    }

    private List checkRows(List list0, int v) throws NotFoundException {
    }

    private List checkRows(boolean z) {
    }

    static Result constructResult(List list0) throws NotFoundException, FormatException {
    }

    DataCharacter decodeDataCharacter(BitArray bitArray0, FinderPattern finderPattern0, boolean z, boolean z1) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException, FormatException {
    }

    List decodeRow2pairs(int v, BitArray bitArray0) throws NotFoundException {
    }

    private void findNextPair(BitArray bitArray0, List list0, int v) throws NotFoundException {
        int[] arr_v = this.getDecodeFinderCounters();
        arr_v[0] = 0;
        arr_v[1] = 0;
        arr_v[2] = 0;
        arr_v[3] = 0;
        int v1 = bitArray0.getSize();
        if(v < 0) {
            v = list0.isEmpty() ? 0 : ((ExpandedPair)list0.get(list0.size() - 1)).getFinderPattern().getStartEnd()[1];
        }
        int v2 = list0.size() % 2 == 0 ? 0 : 1;
        if(this.startFromEven) {
            v2 ^= 1;
        }
        int v3 = 0;
        while(v < v1) {
            v3 = bitArray0.get(v) ^ 1;
            if(v3 == 0) {
                break;
            }
            ++v;
        }
        int v4 = v;
        int v5 = 0;
        while(v < v1) {
            if(bitArray0.get(v) == v3) {
                if(v5 == 3) {
                    if(v2 != 0) {
                        RSSExpandedReader.reverseCounters(arr_v);
                    }
                    if(RSSExpandedReader.isFinderPattern(arr_v)) {
                        this.startEnd[0] = v4;
                        this.startEnd[1] = v;
                        return;
                    }
                    if(v2 != 0) {
                        RSSExpandedReader.reverseCounters(arr_v);
                    }
                    v4 += arr_v[0] + arr_v[1];
                    arr_v[0] = arr_v[2];
                    arr_v[1] = arr_v[3];
                    arr_v[2] = 0;
                    arr_v[3] = 0;
                    v5 = 2;
                }
                else {
                    ++v5;
                }
                arr_v[v5] = 1;
                v3 ^= 1;
            }
            else {
                ++arr_v[v5];
            }
            ++v;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int getNextSecondBar(BitArray bitArray0, int v) {
    }

    List getRows() {
    }

    private static boolean isNotA1left(FinderPattern finderPattern0, boolean z, boolean z1) {
    }

    private static boolean isPartialRow(Iterable iterable0, Iterable iterable1) {
    }

    private static boolean isValidSequence(List list0) {
    }

    private FinderPattern parseFoundFinderPattern(BitArray bitArray0, int v, boolean z) {
        int v5;
        int v4;
        int v3;
        if(z) {
            int v1;
            for(v1 = this.startEnd[0] - 1; v1 >= 0 && !bitArray0.get(v1); --v1) {
            }
            int v2 = this.startEnd[0] - (v1 + 1);
            v3 = this.startEnd[1];
            v4 = v1 + 1;
            v5 = v2;
        }
        else {
            int v6 = this.startEnd[0];
            int v7 = bitArray0.getNextUnset(this.startEnd[1] + 1);
            v5 = v7 - this.startEnd[1];
            v3 = v7;
            v4 = v6;
        }
        int[] arr_v = this.getDecodeFinderCounters();
        System.arraycopy(arr_v, 0, arr_v, 1, arr_v.length - 1);
        arr_v[0] = v5;
        try {
            return new FinderPattern(RSSExpandedReader.parseFinderValue(arr_v, RSSExpandedReader.FINDER_PATTERNS), new int[]{v4, v3}, v4, v3, v);
        }
        catch(NotFoundException unused_ex) {
            return null;
        }
    }

    private static void removePartialRows(List list0, List list1) {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public void reset() {
    }

    ExpandedPair retrieveNextPair(BitArray bitArray0, List list0, int v) throws NotFoundException {
    }

    private static void reverseCounters(int[] arr_v) {
    }

    private void storeRow(int v, boolean z) {
        boolean z1 = false;
        int v1 = 0;
        boolean z2 = false;
        while(v1 < this.rows.size()) {
            ExpandedRow expandedRow0 = (ExpandedRow)this.rows.get(v1);
            if(expandedRow0.getRowNumber() > v) {
                z1 = expandedRow0.isEquivalent(this.pairs);
                break;
            }
            z2 = expandedRow0.isEquivalent(this.pairs);
            ++v1;
        }
        if(!z1 && !z2) {
            if(RSSExpandedReader.isPartialRow(this.pairs, this.rows)) {
                return;
            }
            ExpandedRow expandedRow1 = new ExpandedRow(this.pairs, v, z);
            this.rows.add(v1, expandedRow1);
            RSSExpandedReader.removePartialRows(this.pairs, this.rows);
        }
    }
}

