package com.google.zxing.pdf417;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.multi.MultipleBarcodeReader;
import com.google.zxing.pdf417.decoder.PDF417ScanningDecoder;
import com.google.zxing.pdf417.detector.Detector;
import com.google.zxing.pdf417.detector.PDF417DetectorResult;
import java.util.ArrayList;
import java.util.Map;

public final class PDF417Reader implements Reader, MultipleBarcodeReader {
    private static Result[] decode(BinaryBitmap binaryBitmap0, Map map0, boolean z) throws NotFoundException, FormatException, ChecksumException {
        ArrayList arrayList0 = new ArrayList();
        PDF417DetectorResult pDF417DetectorResult0 = Detector.detect(binaryBitmap0, map0, z);
        for(Object object0: pDF417DetectorResult0.getPoints()) {
            DecoderResult decoderResult0 = PDF417ScanningDecoder.decode(pDF417DetectorResult0.getBits(), ((ResultPoint[])object0)[4], ((ResultPoint[])object0)[5], ((ResultPoint[])object0)[6], ((ResultPoint[])object0)[7], PDF417Reader.getMinCodewordWidth(((ResultPoint[])object0)), PDF417Reader.getMaxCodewordWidth(((ResultPoint[])object0)));
            Result result0 = new Result(decoderResult0.getText(), decoderResult0.getRawBytes(), ((ResultPoint[])object0), BarcodeFormat.PDF_417);
            result0.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, decoderResult0.getECLevel());
            PDF417ResultMetadata pDF417ResultMetadata0 = (PDF417ResultMetadata)decoderResult0.getOther();
            if(pDF417ResultMetadata0 != null) {
                result0.putMetadata(ResultMetadataType.PDF417_EXTRA_METADATA, pDF417ResultMetadata0);
            }
            arrayList0.add(result0);
        }
        return (Result[])arrayList0.toArray(new Result[arrayList0.size()]);
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0) throws NotFoundException, FormatException, ChecksumException {
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException, FormatException, ChecksumException {
    }

    @Override  // com.google.zxing.multi.MultipleBarcodeReader
    public Result[] decodeMultiple(BinaryBitmap binaryBitmap0) throws NotFoundException {
    }

    @Override  // com.google.zxing.multi.MultipleBarcodeReader
    public Result[] decodeMultiple(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException {
    }

    private static int getMaxCodewordWidth(ResultPoint[] arr_resultPoint) {
    }

    private static int getMaxWidth(ResultPoint resultPoint0, ResultPoint resultPoint1) {
    }

    private static int getMinCodewordWidth(ResultPoint[] arr_resultPoint) {
    }

    private static int getMinWidth(ResultPoint resultPoint0, ResultPoint resultPoint1) {
    }

    @Override  // com.google.zxing.Reader
    public void reset() {
    }
}

