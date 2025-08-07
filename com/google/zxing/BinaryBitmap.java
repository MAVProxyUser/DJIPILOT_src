package com.google.zxing;

import com.google.zxing.common.BitArray;
import com.google.zxing.common.BitMatrix;

public final class BinaryBitmap {
    private final Binarizer binarizer;
    private BitMatrix matrix;

    public BinaryBitmap(Binarizer binarizer0) {
    }

    public BinaryBitmap crop(int v, int v1, int v2, int v3) {
    }

    public BitMatrix getBlackMatrix() throws NotFoundException {
    }

    public BitArray getBlackRow(int v, BitArray bitArray0) throws NotFoundException {
    }

    public int getHeight() {
        return this.binarizer.getHeight();
    }

    public int getWidth() {
        return this.binarizer.getWidth();
    }

    public boolean isCropSupported() {
    }

    public boolean isRotateSupported() {
    }

    public BinaryBitmap rotateCounterClockwise() {
    }

    public BinaryBitmap rotateCounterClockwise45() {
    }

    @Override
    public String toString() {
    }
}

