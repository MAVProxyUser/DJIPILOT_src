package com.google.zxing.oned;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

public abstract class OneDReader implements Reader {
    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0) throws NotFoundException, FormatException {
        return this.decode(binaryBitmap0, null);
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException, FormatException {
    }

    public abstract Result decodeRow(int arg1, BitArray arg2, Map arg3) throws NotFoundException, ChecksumException, FormatException;

    private Result doDecode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException {
    }

    public static float patternMatchVariance(int[] arr_v, int[] arr_v1, float f) {
    }

    protected static void recordPattern(BitArray bitArray0, int v, int[] arr_v) throws NotFoundException {
    }

    protected static void recordPatternInReverse(BitArray bitArray0, int v, int[] arr_v) throws NotFoundException {
    }

    @Override  // com.google.zxing.Reader
    public void reset() {
    }
}

