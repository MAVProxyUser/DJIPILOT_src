package com.google.zxing;

public final class PlanarYUVLuminanceSource extends LuminanceSource {
    private static final int THUMBNAIL_SCALE_FACTOR;
    private final int dataHeight;
    private final int dataWidth;
    private final int left;
    private final int top;
    private final byte[] yuvData;

    public PlanarYUVLuminanceSource(byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, boolean z) {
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

    public int getThumbnailHeight() {
    }

    public int getThumbnailWidth() {
    }

    @Override  // com.google.zxing.LuminanceSource
    public boolean isCropSupported() {
        return true;
    }

    public int[] renderThumbnail() {
    }

    private void reverseHorizontal(int v, int v1) {
    }
}

