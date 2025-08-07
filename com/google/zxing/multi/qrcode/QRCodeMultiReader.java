package com.google.zxing.multi.qrcode;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.multi.MultipleBarcodeReader;
import com.google.zxing.qrcode.QRCodeReader;
import java.io.Serializable;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public final class QRCodeMultiReader extends QRCodeReader implements MultipleBarcodeReader {
    static final class SAComparator implements Serializable, Comparator {
        private SAComparator() {
        }

        SAComparator(com.google.zxing.multi.qrcode.QRCodeMultiReader.1 qRCodeMultiReader$10) {
        }

        public int compare(Result result0, Result result1) {
            return Integer.compare(((Integer)result0.getResultMetadata().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue(), ((Integer)result1.getResultMetadata().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue());
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static final Result[] EMPTY_RESULT_ARRAY;
    private static final ResultPoint[] NO_POINTS;

    static {
    }

    @Override  // com.google.zxing.multi.MultipleBarcodeReader
    public Result[] decodeMultiple(BinaryBitmap binaryBitmap0) throws NotFoundException {
    }

    @Override  // com.google.zxing.multi.MultipleBarcodeReader
    public Result[] decodeMultiple(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException {
    }

    private static List processStructuredAppend(List list0) {
    }

    class com.google.zxing.multi.qrcode.QRCodeMultiReader.1 {
    }

}

