package com.google.zxing;

import com.google.zxing.common.BitMatrix;
import java.util.Map;

public interface Writer {
    BitMatrix encode(String arg1, BarcodeFormat arg2, int arg3, int arg4) throws WriterException;

    BitMatrix encode(String arg1, BarcodeFormat arg2, int arg3, int arg4, Map arg5) throws WriterException;
}

