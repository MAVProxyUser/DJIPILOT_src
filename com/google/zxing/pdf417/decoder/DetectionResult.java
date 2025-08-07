package com.google.zxing.pdf417.decoder;

final class DetectionResult {
    private static final int ADJUST_ROW_NUMBER_SKIP;
    private final int barcodeColumnCount;
    private final BarcodeMetadata barcodeMetadata;
    private BoundingBox boundingBox;
    private final DetectionResultColumn[] detectionResultColumns;

    DetectionResult(BarcodeMetadata barcodeMetadata0, BoundingBox boundingBox0) {
    }

    private void adjustIndicatorColumnRowNumbers(DetectionResultColumn detectionResultColumn0) {
        if(detectionResultColumn0 != null) {
            ((DetectionResultRowIndicatorColumn)detectionResultColumn0).adjustCompleteIndicatorColumnRowNumbers(this.barcodeMetadata);
        }
    }

    private static boolean adjustRowNumber(Codeword codeword0, Codeword codeword1) {
    }

    private static int adjustRowNumberIfValid(int v, int v1, Codeword codeword0) {
    }

    private int adjustRowNumbers() {
    }

    private void adjustRowNumbers(int v, int v1, Codeword[] arr_codeword) {
        Codeword codeword0 = arr_codeword[v1];
        Codeword[] arr_codeword1 = this.detectionResultColumns[v - 1].getCodewords();
        Codeword[] arr_codeword2 = this.detectionResultColumns[v + 1] == null ? arr_codeword1 : this.detectionResultColumns[v + 1].getCodewords();
        Codeword[] arr_codeword3 = new Codeword[14];
        arr_codeword3[2] = arr_codeword1[v1];
        arr_codeword3[3] = arr_codeword2[v1];
        if(v1 > 0) {
            arr_codeword3[0] = arr_codeword[v1 - 1];
            arr_codeword3[4] = arr_codeword1[v1 - 1];
            arr_codeword3[5] = arr_codeword2[v1 - 1];
        }
        if(v1 > 1) {
            arr_codeword3[8] = arr_codeword[v1 - 2];
            arr_codeword3[10] = arr_codeword1[v1 - 2];
            arr_codeword3[11] = arr_codeword2[v1 - 2];
        }
        if(v1 < arr_codeword.length - 1) {
            arr_codeword3[1] = arr_codeword[v1 + 1];
            arr_codeword3[6] = arr_codeword1[v1 + 1];
            arr_codeword3[7] = arr_codeword2[v1 + 1];
        }
        if(v1 < arr_codeword.length - 2) {
            arr_codeword3[9] = arr_codeword[v1 + 2];
            arr_codeword3[12] = arr_codeword1[v1 + 2];
            arr_codeword3[13] = arr_codeword2[v1 + 2];
        }
        for(int v2 = 0; v2 < 14; ++v2) {
            if(DetectionResult.adjustRowNumber(codeword0, arr_codeword3[v2])) {
                return;
            }
        }
    }

    private int adjustRowNumbersByRow() {
    }

    private void adjustRowNumbersFromBothRI() {
    }

    private int adjustRowNumbersFromLRI() {
    }

    private int adjustRowNumbersFromRRI() {
    }

    int getBarcodeColumnCount() {
    }

    int getBarcodeECLevel() {
    }

    int getBarcodeRowCount() {
    }

    BoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    DetectionResultColumn getDetectionResultColumn(int v) {
        return this.detectionResultColumns[v];
    }

    DetectionResultColumn[] getDetectionResultColumns() {
    }

    void setBoundingBox(BoundingBox boundingBox0) {
    }

    void setDetectionResultColumn(int v, DetectionResultColumn detectionResultColumn0) {
    }

    @Override
    public String toString() {
    }
}

