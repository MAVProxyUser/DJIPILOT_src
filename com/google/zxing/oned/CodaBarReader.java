package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

public final class CodaBarReader extends OneDReader {
    static final char[] ALPHABET;
    private static final String ALPHABET_STRING;
    static final int[] CHARACTER_ENCODINGS;
    private static final float MAX_ACCEPTABLE;
    private static final int MIN_CHARACTER_LENGTH;
    private static final float PADDING;
    private static final char[] STARTEND_ENCODING;
    private int counterLength;
    private int[] counters;
    private final StringBuilder decodeRowResult;

    static {
    }

    static boolean arrayContains(char[] arr_c, char c) {
    }

    private void counterAppend(int v) {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException {
    }

    private int findStartPattern() throws NotFoundException {
    }

    private void setCounters(BitArray bitArray0) throws NotFoundException {
    }

    private int toNarrowWidePattern(int v) {
    }

    private void validatePattern(int v) throws NotFoundException {
        int[] arr_v = {0, 0, 0, 0};
        int[] arr_v1 = {0, 0, 0, 0};
        int v1 = this.decodeRowResult.length() - 1;
        int v2 = 0;
        int v3 = v;
        for(int v4 = 0; true; ++v4) {
            int v5 = CodaBarReader.CHARACTER_ENCODINGS[this.decodeRowResult.charAt(v4)];
            for(int v6 = 6; v6 >= 0; --v6) {
                int v7 = (v6 & 1) + ((v5 & 1) << 1);
                arr_v[v7] += this.counters[v3 + v6];
                ++arr_v1[v7];
                v5 >>= 1;
            }
            if(v4 >= v1) {
                break;
            }
            v3 += 8;
        }
        float[] arr_f = new float[4];
        float[] arr_f1 = new float[4];
        for(int v8 = 0; v8 < 2; ++v8) {
            arr_f1[v8] = 0.0f;
            arr_f1[v8 + 2] = (((float)arr_v[v8]) / ((float)arr_v1[v8]) + ((float)arr_v[v8 + 2]) / ((float)arr_v1[v8 + 2])) / 2.0f;
            arr_f[v8] = arr_f1[v8 + 2];
            arr_f[v8 + 2] = (((float)arr_v[v8 + 2]) * 2.0f + 1.5f) / ((float)arr_v1[v8 + 2]);
        }
        while(true) {
            int v9 = CodaBarReader.CHARACTER_ENCODINGS[this.decodeRowResult.charAt(v2)];
            int v10 = 6;
            while(v10 >= 0) {
                int v11 = (v10 & 1) + ((v9 & 1) << 1);
                float f = (float)this.counters[v + v10];
                if(f >= arr_f1[v11] && f <= arr_f[v11]) {
                    v9 >>= 1;
                    --v10;
                    continue;
                }
                throw NotFoundException.getNotFoundInstance();
            }
            if(v2 >= v1) {
                return;
            }
            v += 8;
            ++v2;
        }
    }
}

