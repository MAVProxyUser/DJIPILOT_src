package com.google.zxing.common;

import java.util.Arrays;

public final class BitMatrix implements Cloneable {
    private final int[] bits;
    private final int height;
    private final int rowSize;
    private final int width;

    public BitMatrix(int v) {
    }

    public BitMatrix(int v, int v1) {
    }

    private BitMatrix(int v, int v1, int v2, int[] arr_v) {
    }

    private String buildToString(String s, String s1, String s2) {
    }

    public void clear() {
    }

    public BitMatrix clone() {
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof BitMatrix) ? false : this.width == ((BitMatrix)object0).width && this.height == ((BitMatrix)object0).height && this.rowSize == ((BitMatrix)object0).rowSize && (Arrays.equals(this.bits, ((BitMatrix)object0).bits));
    }

    public void flip(int v, int v1) {
        int v2 = v1 * this.rowSize + v / 0x20;
        this.bits[v2] ^= 1 << (v & 0x1F);
    }

    public boolean get(int v, int v1) {
    }

    public int[] getBottomRightOnBit() {
    }

    public int[] getEnclosingRectangle() {
    }

    public int getHeight() {
    }

    public BitArray getRow(int v, BitArray bitArray0) {
    }

    public int getRowSize() {
    }

    public int[] getTopLeftOnBit() {
        int v;
        for(v = 0; v < this.bits.length && this.bits[v] == 0; ++v) {
        }
        int[] arr_v = this.bits;
        if(v == arr_v.length) {
            return null;
        }
        int v1 = v / this.rowSize;
        int v2 = v % this.rowSize << 5;
        int v3 = arr_v[v];
        int v4;
        for(v4 = 0; v3 << 0x1F - v4 == 0; ++v4) {
        }
        return new int[]{v2 + v4, v1};
    }

    public int getWidth() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.bits);
        return (((this.width * 0x1F + this.width) * 0x1F + this.height) * 0x1F + this.rowSize) * 0x1F + v;
    }

    public static BitMatrix parse(String s, String s1, String s2) {
    }

    public static BitMatrix parse(boolean[][] arr2_z) {
    }

    public void rotate180() {
    }

    public void set(int v, int v1) {
    }

    public void setRegion(int v, int v1, int v2, int v3) {
    }

    public void setRow(int v, BitArray bitArray0) {
    }

    @Override
    public String toString() {
    }

    public String toString(String s, String s1) {
    }

    @Deprecated
    public String toString(String s, String s1, String s2) {
        return this.buildToString(s, s1, s2);
    }

    public void unset(int v, int v1) {
        int v2 = v1 * this.rowSize + v / 0x20;
        this.bits[v2] &= ~(1 << (v & 0x1F));
    }

    public void xor(BitMatrix bitMatrix0) {
    }
}

