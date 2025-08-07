package com.google.android.exoplayer.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class ParsableByteArray {
    public byte[] data;
    private int limit;
    private int position;

    public ParsableByteArray() {
    }

    public ParsableByteArray(int v) {
    }

    public ParsableByteArray(byte[] arr_b) {
    }

    public ParsableByteArray(byte[] arr_b, int v) {
    }

    public int bytesLeft() {
        return this.limit - this.position;
    }

    public int capacity() {
    }

    public int getPosition() {
    }

    public int limit() {
    }

    public void readBytes(ParsableBitArray parsableBitArray0, int v) {
    }

    public void readBytes(ByteBuffer byteBuffer0, int v) {
    }

    public void readBytes(byte[] arr_b, int v, int v1) {
    }

    public int readInt() {
    }

    public String readLine() {
    }

    public int readLittleEndianInt() {
    }

    public int readLittleEndianInt24() {
        int v = this.position;
        this.position = v + 1;
        int v1 = this.position;
        this.position = v1 + 1;
        int v2 = this.position;
        this.position = v2 + 1;
        return (this.data[v2] & 0xFF) << 16 | (this.data[v] & 0xFF | (this.data[v1] & 0xFF) << 8);
    }

    public long readLittleEndianLong() {
        int v = this.position;
        this.position = v + 1;
        int v1 = this.position;
        this.position = v1 + 1;
        int v2 = this.position;
        this.position = v2 + 1;
        int v3 = this.position;
        this.position = v3 + 1;
        int v4 = this.position;
        this.position = v4 + 1;
        int v5 = this.position;
        this.position = v5 + 1;
        int v6 = this.position;
        this.position = v6 + 1;
        int v7 = this.position;
        this.position = v7 + 1;
        return ((long)this.data[v]) & 0xFFL | (((long)this.data[v1]) & 0xFFL) << 8 | (((long)this.data[v2]) & 0xFFL) << 16 | (((long)this.data[v3]) & 0xFFL) << 24 | (((long)this.data[v4]) & 0xFFL) << 0x20 | (((long)this.data[v5]) & 0xFFL) << 40 | (((long)this.data[v6]) & 0xFFL) << 0x30 | (0xFFL & ((long)this.data[v7])) << 56;
    }

    public short readLittleEndianShort() {
    }

    public long readLittleEndianUnsignedInt() {
    }

    public int readLittleEndianUnsignedInt24() {
    }

    public int readLittleEndianUnsignedIntToInt() {
    }

    public int readLittleEndianUnsignedShort() {
    }

    public long readLong() {
        int v = this.position;
        this.position = v + 1;
        int v1 = this.position;
        this.position = v1 + 1;
        int v2 = this.position;
        this.position = v2 + 1;
        int v3 = this.position;
        this.position = v3 + 1;
        int v4 = this.position;
        this.position = v4 + 1;
        int v5 = this.position;
        this.position = v5 + 1;
        int v6 = this.position;
        this.position = v6 + 1;
        int v7 = this.position;
        this.position = v7 + 1;
        return (((long)this.data[v]) & 0xFFL) << 56 | (((long)this.data[v1]) & 0xFFL) << 0x30 | (((long)this.data[v2]) & 0xFFL) << 40 | (((long)this.data[v3]) & 0xFFL) << 0x20 | (((long)this.data[v4]) & 0xFFL) << 24 | (((long)this.data[v5]) & 0xFFL) << 16 | (((long)this.data[v6]) & 0xFFL) << 8 | 0xFFL & ((long)this.data[v7]);
    }

    public short readShort() {
        int v = this.position;
        this.position = v + 1;
        int v1 = this.position;
        this.position = v1 + 1;
        return (short)(this.data[v1] & 0xFF | (this.data[v] & 0xFF) << 8);
    }

    public String readString(int v) {
    }

    public String readString(int v, Charset charset0) {
    }

    public int readSynchSafeInt() {
    }

    public int readUnsignedByte() {
    }

    public int readUnsignedFixedPoint1616() {
        int v = this.position;
        this.position = v + 1;
        int v1 = this.position;
        this.position = v1 + 1;
        this.position += 2;
        return this.data[v1] & 0xFF | (this.data[v] & 0xFF) << 8;
    }

    public long readUnsignedInt() {
    }

    public int readUnsignedInt24() {
    }

    public int readUnsignedIntToInt() {
    }

    public long readUnsignedLongToLong() {
        long v = this.readLong();
        if(v >= 0L) {
            return v;
        }
        throw new IllegalStateException("Top bit not zero: " + v);
    }

    public int readUnsignedShort() {
    }

    public void reset() {
        this.position = 0;
        this.limit = 0;
    }

    public void reset(byte[] arr_b, int v) {
    }

    public void setLimit(int v) {
    }

    public void setPosition(int v) {
        Assertions.checkArgument(v >= 0 && v <= this.limit);
        this.position = v;
    }

    public void skipBytes(int v) {
    }
}

