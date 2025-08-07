package com.google.android.exoplayer.util;

public final class ParsableBitArray {
    private int bitOffset;
    private int byteLimit;
    private int byteOffset;
    public byte[] data;

    public ParsableBitArray() {
    }

    public ParsableBitArray(byte[] arr_b) {
    }

    public ParsableBitArray(byte[] arr_b, int v) {
    }

    private void assertValidOffset() {
    }

    public int bitsLeft() {
    }

    public boolean canReadExpGolombCodedNum() {
    }

    public int getPosition() {
        return this.byteOffset * 8 + this.bitOffset;
    }

    public boolean readBit() {
    }

    public int readBits(int v) {
        int v8;
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v / 8; ++v1) {
            int v3 = this.bitOffset;
            int v4 = v3 == 0 ? this.data[this.byteOffset] : (this.data[this.byteOffset + 1] & 0xFF) >>> 8 - v3 | (this.data[this.byteOffset] & 0xFF) << v3;
            v += -8;
            v2 |= (0xFF & v4) << v;
            ++this.byteOffset;
        }
        if(v > 0) {
            int v5 = this.bitOffset + v;
            int v6 = (byte)(0xFF >> 8 - v);
            if(v5 > 8) {
                int v7 = this.byteOffset;
                v8 = v6 & ((this.data[v7 + 1] & 0xFF) >> 16 - v5 | (this.data[v7] & 0xFF) << v5 - 8) | v2;
                this.byteOffset = v7 + 1;
            }
            else {
                int v9 = this.byteOffset;
                v8 = v6 & (this.data[v9] & 0xFF) >> 8 - v5 | v2;
                if(v5 == 8) {
                    this.byteOffset = v9 + 1;
                }
            }
            v2 = v8;
            this.bitOffset = v5 % 8;
        }
        this.assertValidOffset();
        return v2;
    }

    private int readExpGolombCodeNum() {
    }

    public int readSignedExpGolombCodedInt() {
        int v = this.readExpGolombCodeNum();
        return v % 2 == 0 ? -1 * ((v + 1) / 2) : (v + 1) / 2;
    }

    public int readUnsignedExpGolombCodedInt() {
    }

    public void reset(byte[] arr_b) {
    }

    public void reset(byte[] arr_b, int v) {
    }

    public void setPosition(int v) {
    }

    public void skipBits(int v) {
    }
}

