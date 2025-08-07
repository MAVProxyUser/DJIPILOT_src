package com.google.zxing;

public abstract class LuminanceSource {
    private final int height;
    private final int width;

    protected LuminanceSource(int v, int v1) {
    }

    public LuminanceSource crop(int v, int v1, int v2, int v3) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    public final int getHeight() {
        return this.height;
    }

    public abstract byte[] getMatrix();

    public abstract byte[] getRow(int arg1, byte[] arg2);

    public final int getWidth() {
    }

    public LuminanceSource invert() {
    }

    public boolean isCropSupported() {
        return false;
    }

    public boolean isRotateSupported() {
    }

    public LuminanceSource rotateCounterClockwise() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public LuminanceSource rotateCounterClockwise45() {
    }

    @Override
    public final String toString() {
    }
}

