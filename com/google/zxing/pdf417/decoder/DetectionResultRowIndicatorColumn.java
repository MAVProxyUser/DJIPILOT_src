package com.google.zxing.pdf417.decoder;

final class DetectionResultRowIndicatorColumn extends DetectionResultColumn {
    private final boolean isLeft;

    DetectionResultRowIndicatorColumn(BoundingBox boundingBox0, boolean z) {
        super(boundingBox0);
        this.isLeft = z;
    }

    void adjustCompleteIndicatorColumnRowNumbers(BarcodeMetadata barcodeMetadata0) {
    }

    private void adjustIncompleteIndicatorColumnRowNumbers(BarcodeMetadata barcodeMetadata0) {
    }

    BarcodeMetadata getBarcodeMetadata() {
        Codeword[] arr_codeword = this.getCodewords();
        BarcodeValue barcodeValue0 = new BarcodeValue();
        BarcodeValue barcodeValue1 = new BarcodeValue();
        BarcodeValue barcodeValue2 = new BarcodeValue();
        BarcodeValue barcodeValue3 = new BarcodeValue();
        for(int v = 0; v < arr_codeword.length; ++v) {
            Codeword codeword0 = arr_codeword[v];
            if(codeword0 != null) {
                codeword0.setRowNumberAsRowIndicatorColumn();
                int v1 = codeword0.getValue() % 30;
                int v2 = this.isLeft ? codeword0.getRowNumber() : codeword0.getRowNumber() + 2;
                switch(v2 % 3) {
                    case 0: {
                        barcodeValue1.setValue(v1 * 3 + 1);
                        break;
                    }
                    case 1: {
                        barcodeValue3.setValue(v1 / 3);
                        barcodeValue2.setValue(v1 % 3);
                        break;
                    }
                    default: {
                        if(v2 % 3 == 2) {
                            barcodeValue0.setValue(v1 + 1);
                        }
                    }
                }
            }
        }
        if(barcodeValue0.getValue().length != 0 && barcodeValue1.getValue().length != 0 && barcodeValue2.getValue().length != 0 && barcodeValue3.getValue().length != 0 && barcodeValue0.getValue()[0] > 0 && barcodeValue1.getValue()[0] + barcodeValue2.getValue()[0] >= 3 && barcodeValue1.getValue()[0] + barcodeValue2.getValue()[0] <= 90) {
            BarcodeMetadata barcodeMetadata0 = new BarcodeMetadata(barcodeValue0.getValue()[0], barcodeValue1.getValue()[0], barcodeValue2.getValue()[0], barcodeValue3.getValue()[0]);
            this.removeIncorrectCodewords(arr_codeword, barcodeMetadata0);
            return barcodeMetadata0;
        }
        return null;
    }

    int[] getRowHeights() {
        BarcodeMetadata barcodeMetadata0 = this.getBarcodeMetadata();
        if(barcodeMetadata0 == null) {
            return null;
        }
        this.adjustIncompleteIndicatorColumnRowNumbers(barcodeMetadata0);
        int[] arr_v = new int[barcodeMetadata0.getRowCount()];
        Codeword[] arr_codeword = this.getCodewords();
        for(int v = 0; v < arr_codeword.length; ++v) {
            Codeword codeword0 = arr_codeword[v];
            if(codeword0 != null) {
                int v1 = codeword0.getRowNumber();
                if(v1 < arr_v.length) {
                    ++arr_v[v1];
                }
            }
        }
        return arr_v;
    }

    boolean isLeft() {
    }

    private void removeIncorrectCodewords(Codeword[] arr_codeword, BarcodeMetadata barcodeMetadata0) {
    }

    private void setRowNumbers() {
    }

    @Override  // com.google.zxing.pdf417.decoder.DetectionResultColumn
    public String toString() {
    }
}

