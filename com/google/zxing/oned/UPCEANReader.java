package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

public abstract class UPCEANReader extends OneDReader {
    static final int[] END_PATTERN;
    static final int[][] L_AND_G_PATTERNS;
    static final int[][] L_PATTERNS;
    private static final float MAX_AVG_VARIANCE;
    private static final float MAX_INDIVIDUAL_VARIANCE;
    static final int[] MIDDLE_PATTERN;
    static final int[] START_END_PATTERN;
    private final StringBuilder decodeRowStringBuffer;
    private final EANManufacturerOrgSupport eanManSupport;
    private final UPCEANExtensionSupport extensionReader;

    static {
        UPCEANReader.START_END_PATTERN = new int[]{1, 1, 1};
        UPCEANReader.MIDDLE_PATTERN = new int[]{1, 1, 1, 1, 1};
        UPCEANReader.END_PATTERN = new int[]{1, 1, 1, 1, 1, 1};
        UPCEANReader.L_PATTERNS = new int[][]{new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        UPCEANReader.L_AND_G_PATTERNS = new int[20][];
        System.arraycopy(UPCEANReader.L_PATTERNS, 0, UPCEANReader.L_AND_G_PATTERNS, 0, 10);
        for(int v = 10; v < 20; ++v) {
            int[] arr_v = UPCEANReader.L_PATTERNS[v - 10];
            int[] arr_v1 = new int[arr_v.length];
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                arr_v1[v1] = arr_v[arr_v.length - v1 - 1];
            }
            UPCEANReader.L_AND_G_PATTERNS[v] = arr_v1;
        }
    }

    boolean checkChecksum(String s) throws FormatException {
        return UPCEANReader.checkStandardUPCEANChecksum(s);
    }

    static boolean checkStandardUPCEANChecksum(CharSequence charSequence0) throws FormatException {
        int v = charSequence0.length();
        if(v == 0) {
            return false;
        }
        int v1 = Character.digit(charSequence0.charAt(v - 1), 10);
        return UPCEANReader.getStandardUPCEANChecksum(charSequence0.subSequence(0, v - 1)) == v1;
    }

    static int decodeDigit(BitArray bitArray0, int[] arr_v, int v, int[][] arr2_v) throws NotFoundException {
    }

    int[] decodeEnd(BitArray bitArray0, int v) throws NotFoundException {
    }

    protected abstract int decodeMiddle(BitArray arg1, int[] arg2, StringBuilder arg3) throws NotFoundException;

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException, ChecksumException, FormatException {
        return this.decodeRow(v, bitArray0, UPCEANReader.findStartGuardPattern(bitArray0), map0);
    }

    public Result decodeRow(int v, BitArray bitArray0, int[] arr_v, Map map0) throws NotFoundException, ChecksumException, FormatException {
    }

    static int[] findGuardPattern(BitArray bitArray0, int v, boolean z, int[] arr_v) throws NotFoundException {
    }

    private static int[] findGuardPattern(BitArray bitArray0, int v, boolean z, int[] arr_v, int[] arr_v1) throws NotFoundException {
    }

    static int[] findStartGuardPattern(BitArray bitArray0) throws NotFoundException {
    }

    abstract BarcodeFormat getBarcodeFormat();

    static int getStandardUPCEANChecksum(CharSequence charSequence0) throws FormatException {
    }
}

