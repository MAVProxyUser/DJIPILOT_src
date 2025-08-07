package com.google.zxing.pdf417.encoder;

public final class BarcodeMatrix {
    private int currentRow;
    private final int height;
    private final BarcodeRow[] matrix;
    private final int width;

    BarcodeMatrix(int v, int v1) {
        this.matrix = new BarcodeRow[v];
        for(int v2 = 0; v2 < this.matrix.length; ++v2) {
            this.matrix[v2] = new BarcodeRow((v1 + 4) * 17 + 1);
        }
        this.width = v1 * 17;
        this.height = v;
        this.currentRow = -1;
    }

    BarcodeRow getCurrentRow() {
    }

    public byte[][] getMatrix() {
        return this.getScaledMatrix(1, 1);
    }

    public byte[][] getScaledMatrix(int v, int v1) {
    }

    void set(int v, int v1, byte b) {
    }

    void startRow() {
    }
}

