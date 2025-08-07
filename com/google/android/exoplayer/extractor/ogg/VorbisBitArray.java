package com.google.android.exoplayer.extractor.ogg;

final class VorbisBitArray {
    private int bitOffset;
    private int byteOffset;
    public final byte[] data;
    private int limit;

    public VorbisBitArray(byte[] arr_b) {
    }

    public VorbisBitArray(byte[] arr_b, int v) {
    }

    public int bitsLeft() {
        int v = this.getPosition();
        return this.limit - v;
    }

    public int getPosition() {
    }

    public int limit() {
    }

    public boolean readBit() {
    }

    public int readBits(int v) {
    }

    public void reset() {
    }

    public void setPosition(int v) {
    }

    public void skipBits(int v) {
    }
}

