package com.google.zxing.datamatrix;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.decoder.Decoder;
import java.util.Map;

public final class DataMatrixReader implements Reader {
    private static final ResultPoint[] NO_POINTS;
    private final Decoder decoder;

    static {
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0) throws NotFoundException, ChecksumException, FormatException {
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException, ChecksumException, FormatException {
    }

    private static BitMatrix extractPureBits(BitMatrix bitMatrix0) throws NotFoundException {
    }

    private static int moduleSize(int[] arr_v, BitMatrix bitMatrix0) throws NotFoundException {
    }

    @Override  // com.google.zxing.Reader
    public void reset() {
    }
}

