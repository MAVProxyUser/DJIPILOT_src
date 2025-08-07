package com.google.zxing;

public final class InvertedLuminanceSource extends LuminanceSource {
    private final LuminanceSource delegate;

    public InvertedLuminanceSource(LuminanceSource luminanceSource0) {
    }

    @Override  // com.google.zxing.LuminanceSource
    public LuminanceSource crop(int v, int v1, int v2, int v3) {
    }

    @Override  // com.google.zxing.LuminanceSource
    public byte[] getMatrix() {
    }

    @Override  // com.google.zxing.LuminanceSource
    public byte[] getRow(int v, byte[] arr_b) {
    }

    @Override  // com.google.zxing.LuminanceSource
    public LuminanceSource invert() {
    }

    @Override  // com.google.zxing.LuminanceSource
    public boolean isCropSupported() {
    }

    @Override  // com.google.zxing.LuminanceSource
    public boolean isRotateSupported() {
    }

    @Override  // com.google.zxing.LuminanceSource
    public LuminanceSource rotateCounterClockwise() {
    }

    @Override  // com.google.zxing.LuminanceSource
    public LuminanceSource rotateCounterClockwise45() {
        return new InvertedLuminanceSource(this.delegate.rotateCounterClockwise45());
    }
}

