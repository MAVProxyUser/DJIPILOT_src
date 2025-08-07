package com.google.zxing;

public final class RGBLuminanceSource extends LuminanceSource {
    private final int dataHeight;
    private final int dataWidth;
    private final int left;
    private final byte[] luminances;
    private final int top;

    public RGBLuminanceSource(int v, int v1, int[] arr_v) {
    }

    private RGBLuminanceSource(byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5) {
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
    public boolean isCropSupported() {
        return true;
    }
}

