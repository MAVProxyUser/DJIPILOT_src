package com.google.zxing.maxicode;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.maxicode.decoder.Decoder;
import java.util.Map;

public final class MaxiCodeReader implements Reader {
    private static final int MATRIX_HEIGHT;
    private static final int MATRIX_WIDTH;
    private static final ResultPoint[] NO_POINTS;
    private final Decoder decoder;

    static {
        MaxiCodeReader.NO_POINTS = new ResultPoint[0];
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0) throws NotFoundException, ChecksumException, FormatException {
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException, ChecksumException, FormatException {
    }

    private static BitMatrix extractPureBits(BitMatrix bitMatrix0) throws NotFoundException {
    }

    @Override  // com.google.zxing.Reader
    public void reset() {
    }
}

