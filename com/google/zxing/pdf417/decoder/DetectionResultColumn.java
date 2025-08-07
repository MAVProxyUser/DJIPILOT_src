package com.google.zxing.pdf417.decoder;

class DetectionResultColumn {
    private static final int MAX_NEARBY_DISTANCE;
    private final BoundingBox boundingBox;
    private final Codeword[] codewords;

    DetectionResultColumn(BoundingBox boundingBox0) {
    }

    final BoundingBox getBoundingBox() {
    }

    final Codeword getCodeword(int v) {
    }

    final Codeword getCodewordNearby(int v) {
    }

    final Codeword[] getCodewords() {
    }

    final int imageRowToCodewordIndex(int v) {
    }

    final void setCodeword(int v, Codeword codeword0) {
    }

    @Override
    public String toString() {
    }
}

