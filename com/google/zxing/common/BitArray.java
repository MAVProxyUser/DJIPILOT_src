package com.google.zxing.common;

public final class BitArray implements Cloneable {
    private int[] bits;
    private int size;

    public BitArray() {
    }

    public BitArray(int v) {
    }

    BitArray(int[] arr_v, int v) {
    }

    public void appendBit(boolean z) {
    }

    public void appendBitArray(BitArray bitArray0) {
    }

    public void appendBits(int v, int v1) {
        if(v1 >= 0 && v1 <= 0x20) {
            this.ensureCapacity(this.size + v1);
            while(v1 > 0) {
                this.appendBit((v >> v1 - 1 & 1) == 1);
                --v1;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public void clear() {
        for(int v = 0; v < this.bits.length; ++v) {
            this.bits[v] = 0;
        }
    }

    public BitArray clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    private void ensureCapacity(int v) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void flip(int v) {
    }

    public boolean get(int v) {
    }

    public int[] getBitArray() {
    }

    public int getNextSet(int v) {
    }

    public int getNextUnset(int v) {
        int v1 = this.size;
        if(v >= v1) {
            return v1;
        }
        int v2 = v / 0x20;
        int v3;
        for(v3 = ~((1 << (v & 0x1F)) - 1) & ~this.bits[v2]; v3 == 0; v3 = ~arr_v[v2]) {
            ++v2;
            int[] arr_v = this.bits;
            if(v2 == arr_v.length) {
                return this.size;
            }
        }
        int v4 = (v2 << 5) + Integer.numberOfTrailingZeros(v3);
        return v4 <= this.size ? v4 : this.size;
    }

    public int getSize() {
        return this.size;
    }

    public int getSizeInBytes() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isRange(int v, int v1, boolean z) {
    }

    private static int[] makeArray(int v) {
    }

    public void reverse() {
    }

    public void set(int v) {
    }

    public void setBulk(int v, int v1) {
    }

    public void setRange(int v, int v1) {
    }

    public void toBytes(int v, byte[] arr_b, int v1, int v2) {
    }

    @Override
    public String toString() {
    }

    public void xor(BitArray bitArray0) {
    }
}

