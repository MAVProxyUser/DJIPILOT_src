package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

public final class UPCAReader extends UPCEANReader {
    private final UPCEANReader ean13Reader;

    @Override  // com.google.zxing.oned.OneDReader
    public Result decode(BinaryBitmap binaryBitmap0) throws NotFoundException, FormatException {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException, FormatException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    protected int decodeMiddle(BitArray bitArray0, int[] arr_v, StringBuilder stringBuilder0) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException, FormatException, ChecksumException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    public Result decodeRow(int v, BitArray bitArray0, int[] arr_v, Map map0) throws NotFoundException, FormatException, ChecksumException {
    }

    @Override  // com.google.zxing.oned.UPCEANReader
    BarcodeFormat getBarcodeFormat() {
    }

    private static Result maybeReturnResult(Result result0) throws FormatException {
    }
}

