package com.google.zxing.oned;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

public final class ITFReader extends OneDReader {
    private static final int[] DEFAULT_ALLOWED_LENGTHS;
    private static final int[] END_PATTERN_REVERSED;
    private static final float MAX_AVG_VARIANCE;
    private static final float MAX_INDIVIDUAL_VARIANCE;
    private static final int N;
    static final int[][] PATTERNS;
    private static final int[] START_PATTERN;
    private static final int W;
    private int narrowLineWidth;

    static {
        ITFReader.DEFAULT_ALLOWED_LENGTHS = new int[]{6, 8, 10, 12, 14};
        ITFReader.START_PATTERN = new int[]{1, 1, 1, 1};
        ITFReader.END_PATTERN_REVERSED = new int[]{1, 1, 3};
        ITFReader.PATTERNS = new int[][]{new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};
    }

    private static int decodeDigit(int[] arr_v) throws NotFoundException {
    }

    private int[] decodeEnd(BitArray bitArray0) throws NotFoundException {
    }

    private static void decodeMiddle(BitArray bitArray0, int v, int v1, StringBuilder stringBuilder0) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws FormatException, NotFoundException {
    }

    private int[] decodeStart(BitArray bitArray0) throws NotFoundException {
        int[] arr_v = ITFReader.findGuardPattern(bitArray0, ITFReader.skipWhiteSpace(bitArray0), ITFReader.START_PATTERN);
        this.narrowLineWidth = (arr_v[1] - arr_v[0]) / 4;
        this.validateQuietZone(bitArray0, arr_v[0]);
        return arr_v;
    }

    private static int[] findGuardPattern(BitArray bitArray0, int v, int[] arr_v) throws NotFoundException {
    }

    private static int skipWhiteSpace(BitArray bitArray0) throws NotFoundException {
    }

    private void validateQuietZone(BitArray bitArray0, int v) throws NotFoundException {
    }
}

