package com.google.zxing.multi;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import java.util.Map;

public interface MultipleBarcodeReader {
    Result[] decodeMultiple(BinaryBitmap arg1) throws NotFoundException;

    Result[] decodeMultiple(BinaryBitmap arg1, Map arg2) throws NotFoundException;
}

