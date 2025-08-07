package com.google.zxing.pdf417.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.pdf417.decoder.ec.ErrorCorrection;
import java.util.Formatter;

public final class PDF417ScanningDecoder {
    private static final int CODEWORD_SKEW_SIZE;
    private static final int MAX_EC_CODEWORDS;
    private static final int MAX_ERRORS;
    private static final ErrorCorrection errorCorrection;

    static {
        PDF417ScanningDecoder.errorCorrection = new ErrorCorrection();
    }

    private static BoundingBox adjustBoundingBox(DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn0) throws NotFoundException {
    }

    private static void adjustCodewordCount(DetectionResult detectionResult0, BarcodeValue[][] arr2_barcodeValue) throws NotFoundException {
        BarcodeValue barcodeValue0 = arr2_barcodeValue[0][1];
        int[] arr_v = barcodeValue0.getValue();
        int v = detectionResult0.getBarcodeColumnCount() * detectionResult0.getBarcodeRowCount() - (2 << detectionResult0.getBarcodeECLevel());
        if(arr_v.length == 0) {
            if(v > 0 && v <= 0x3A0) {
                barcodeValue0.setValue(v);
                return;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        if(arr_v[0] != v) {
            barcodeValue0.setValue(v);
        }
    }

    private static int adjustCodewordStartColumn(BitMatrix bitMatrix0, int v, int v1, boolean z, int v2, int v3) {
    }

    private static boolean checkCodewordSkew(int v, int v1, int v2) {
        return v1 - 2 <= v && v <= v2 + 2;
    }

    private static int correctErrors(int[] arr_v, int[] arr_v1, int v) throws ChecksumException {
    }

    private static BarcodeValue[][] createBarcodeMatrix(DetectionResult detectionResult0) {
    }

    private static DecoderResult createDecoderResult(DetectionResult detectionResult0) throws FormatException, ChecksumException, NotFoundException {
    }

    private static DecoderResult createDecoderResultFromAmbiguousValues(int v, int[] arr_v, int[] arr_v1, int[] arr_v2, int[][] arr2_v) throws FormatException, ChecksumException {
    }

    public static DecoderResult decode(BitMatrix bitMatrix0, ResultPoint resultPoint0, ResultPoint resultPoint1, ResultPoint resultPoint2, ResultPoint resultPoint3, int v, int v1) throws NotFoundException, FormatException, ChecksumException {
    }

    private static DecoderResult decodeCodewords(int[] arr_v, int v, int[] arr_v1) throws FormatException, ChecksumException {
        if(arr_v.length != 0) {
            int v1 = 1 << v + 1;
            int v2 = PDF417ScanningDecoder.correctErrors(arr_v, arr_v1, v1);
            PDF417ScanningDecoder.verifyCodewordCount(arr_v, v1);
            DecoderResult decoderResult0 = DecodedBitStreamParser.decode(arr_v, String.valueOf(v));
            decoderResult0.setErrorsCorrected(Integer.valueOf(v2));
            decoderResult0.setErasures(Integer.valueOf(arr_v1.length));
            return decoderResult0;
        }
        throw FormatException.getFormatInstance();
    }

    private static Codeword detectCodeword(BitMatrix bitMatrix0, int v, int v1, boolean z, int v2, int v3, int v4, int v5) {
    }

    private static BarcodeMetadata getBarcodeMetadata(DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn0, DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn1) {
    }

    private static int[] getBitCountForCodeword(int v) {
    }

    private static int getCodewordBucketNumber(int v) {
    }

    private static int getCodewordBucketNumber(int[] arr_v) {
    }

    private static int getMax(int[] arr_v) {
    }

    private static int[] getModuleBitCount(BitMatrix bitMatrix0, int v, int v1, boolean z, int v2, int v3) {
    }

    private static int getNumberOfECCodeWords(int v) {
    }

    private static DetectionResultRowIndicatorColumn getRowIndicatorColumn(BitMatrix bitMatrix0, BoundingBox boundingBox0, ResultPoint resultPoint0, boolean z, int v, int v1) {
        DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn0 = new DetectionResultRowIndicatorColumn(boundingBox0, z);
        for(int v2 = 0; v2 < 2; ++v2) {
            int v3 = (int)resultPoint0.getX();
            for(int v4 = (int)resultPoint0.getY(); v4 <= boundingBox0.getMaxY() && v4 >= boundingBox0.getMinY(); v4 += (v2 == 0 ? 1 : -1)) {
                Codeword codeword0 = PDF417ScanningDecoder.detectCodeword(bitMatrix0, 0, bitMatrix0.getWidth(), z, v3, v4, v, v1);
                if(codeword0 != null) {
                    detectionResultRowIndicatorColumn0.setCodeword(v4, codeword0);
                    v3 = z ? codeword0.getStartX() : codeword0.getEndX();
                }
            }
        }
        return detectionResultRowIndicatorColumn0;
    }

    private static int getStartColumn(DetectionResult detectionResult0, int v, int v1, boolean z) {
        int v2 = z ? 1 : -1;
        Codeword codeword0 = null;
        int v3 = v - v2;
        if(PDF417ScanningDecoder.isValidBarcodeColumn(detectionResult0, v3)) {
            codeword0 = detectionResult0.getDetectionResultColumn(v3).getCodeword(v1);
        }
        if(codeword0 != null) {
            return z ? codeword0.getEndX() : codeword0.getStartX();
        }
        Codeword codeword1 = detectionResult0.getDetectionResultColumn(v).getCodewordNearby(v1);
        if(codeword1 != null) {
            return z ? codeword1.getStartX() : codeword1.getEndX();
        }
        if(PDF417ScanningDecoder.isValidBarcodeColumn(detectionResult0, v3)) {
            codeword1 = detectionResult0.getDetectionResultColumn(v3).getCodewordNearby(v1);
        }
        if(codeword1 != null) {
            return z ? codeword1.getEndX() : codeword1.getStartX();
        }
        for(int v4 = 0; true; ++v4) {
            v -= v2;
            if(!PDF417ScanningDecoder.isValidBarcodeColumn(detectionResult0, v)) {
                break;
            }
            Codeword[] arr_codeword = detectionResult0.getDetectionResultColumn(v).getCodewords();
            for(int v5 = 0; v5 < arr_codeword.length; ++v5) {
                Codeword codeword2 = arr_codeword[v5];
                if(codeword2 != null) {
                    return z ? codeword2.getEndX() + v2 * v4 * (codeword2.getEndX() - codeword2.getStartX()) : codeword2.getStartX() + v2 * v4 * (codeword2.getEndX() - codeword2.getStartX());
                }
            }
        }
        BoundingBox boundingBox0 = detectionResult0.getBoundingBox();
        return z ? boundingBox0.getMinX() : boundingBox0.getMaxX();
    }

    private static boolean isValidBarcodeColumn(DetectionResult detectionResult0, int v) {
        return v >= 0 && v <= detectionResult0.getBarcodeColumnCount() + 1;
    }

    private static DetectionResult merge(DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn0, DetectionResultRowIndicatorColumn detectionResultRowIndicatorColumn1) throws NotFoundException {
    }

    public static String toString(BarcodeValue[][] arr2_barcodeValue) {
        Formatter formatter0 = new Formatter();
        try {
            for(int v = 0; v < arr2_barcodeValue.length; ++v) {
                formatter0.format("Row %2d: ", v);
                for(int v1 = 0; v1 < arr2_barcodeValue[v].length; ++v1) {
                    BarcodeValue barcodeValue0 = arr2_barcodeValue[v][v1];
                    if(barcodeValue0.getValue().length == 0) {
                        formatter0.format("        ", null);
                    }
                    else {
                        formatter0.format("%4d(%2d)", ((int)barcodeValue0.getValue()[0]), barcodeValue0.getConfidence(barcodeValue0.getValue()[0]));
                    }
                }
                formatter0.format("%n");
            }
        }
        catch(Throwable throwable0) {
            try {
                throw throwable0;
            }
            catch(Throwable throwable1) {
                try {
                    formatter0.close();
                }
                catch(Throwable throwable2) {
                    throwable0.addSuppressed(throwable2);
                }
                throw throwable1;
            }
        }
        formatter0.close();
        return formatter0.toString();
    }

    private static void verifyCodewordCount(int[] arr_v, int v) throws FormatException {
    }
}

