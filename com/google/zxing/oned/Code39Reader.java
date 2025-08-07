package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import java.util.Arrays;
import java.util.Map;

public final class Code39Reader extends OneDReader {
    static final String ALPHABET_STRING;
    static final int ASTERISK_ENCODING;
    static final int[] CHARACTER_ENCODINGS;
    private final int[] counters;
    private final StringBuilder decodeRowResult;
    private final boolean extendedMode;
    private final boolean usingCheckDigit;

    static {
    }

    public Code39Reader() {
    }

    public Code39Reader(boolean z) {
        this(z, false);
    }

    public Code39Reader(boolean z, boolean z1) {
    }

    private static String decodeExtended(CharSequence charSequence0) throws FormatException {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException, ChecksumException, FormatException {
        int[] arr_v = this.counters;
        Arrays.fill(arr_v, 0);
        StringBuilder stringBuilder0 = this.decodeRowResult;
        stringBuilder0.setLength(0);
        int[] arr_v1 = Code39Reader.findAsteriskPattern(bitArray0, arr_v);
        int v1 = bitArray0.getNextSet(arr_v1[1]);
        int v2 = bitArray0.getSize();
        while(true) {
            Code39Reader.recordPattern(bitArray0, v1, arr_v);
            int v3 = Code39Reader.toNarrowWidePattern(arr_v);
            if(v3 < 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            int v4 = Code39Reader.patternToChar(v3);
            stringBuilder0.append(((char)v4));
            int v5 = v1;
            for(int v6 = 0; v6 < arr_v.length; ++v6) {
                v5 += arr_v[v6];
            }
            int v7 = bitArray0.getNextSet(v5);
            if(v4 == 42) {
                stringBuilder0.setLength(stringBuilder0.length() - 1);
                int v9 = 0;
                for(int v8 = 0; v8 < arr_v.length; ++v8) {
                    v9 += arr_v[v8];
                }
                if(v7 != v2 && v7 - v1 - v9 << 1 < v9) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if(this.usingCheckDigit) {
                    int v10 = stringBuilder0.length() - 1;
                    int v12 = 0;
                    for(int v11 = 0; v11 < v10; ++v11) {
                        v12 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(this.decodeRowResult.charAt(v11));
                    }
                    if(stringBuilder0.charAt(v10) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(v12 % 43)) {
                        stringBuilder0.setLength(v10);
                        goto label_41;
                    }
                    throw ChecksumException.getChecksumInstance();
                }
            label_41:
                if(stringBuilder0.length() != 0) {
                    return this.extendedMode ? new Result(Code39Reader.decodeExtended(stringBuilder0), null, new ResultPoint[]{new ResultPoint(((float)(arr_v1[1] + arr_v1[0])) / 2.0f, ((float)v)), new ResultPoint(((float)v1) + ((float)v9) / 2.0f, ((float)v))}, BarcodeFormat.CODE_39) : new Result(stringBuilder0.toString(), null, new ResultPoint[]{new ResultPoint(((float)(arr_v1[1] + arr_v1[0])) / 2.0f, ((float)v)), new ResultPoint(((float)v1) + ((float)v9) / 2.0f, ((float)v))}, BarcodeFormat.CODE_39);
                }
                throw NotFoundException.getNotFoundInstance();
            }
            v1 = v7;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    private static int[] findAsteriskPattern(BitArray bitArray0, int[] arr_v) throws NotFoundException {
    }

    private static char patternToChar(int v) throws NotFoundException {
    }

    private static int toNarrowWidePattern(int[] arr_v) {
    }
}

