package com.google.zxing.multi;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import java.util.Map;

public final class ByQuadrantReader implements Reader {
    private final Reader delegate;

    public ByQuadrantReader(Reader reader0) {
        this.delegate = reader0;
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0) throws NotFoundException, ChecksumException, FormatException {
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException, ChecksumException, FormatException {
    }

    private static void makeAbsolute(ResultPoint[] arr_resultPoint, int v, int v1) {
    }

    @Override  // com.google.zxing.Reader
    public void reset() {
    }
}

