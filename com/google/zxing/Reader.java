package com.google.zxing;

import java.util.Map;

public interface Reader {
    Result decode(BinaryBitmap arg1) throws NotFoundException, ChecksumException, FormatException;

    Result decode(BinaryBitmap arg1, Map arg2) throws NotFoundException, ChecksumException, FormatException;

    void reset();
}

