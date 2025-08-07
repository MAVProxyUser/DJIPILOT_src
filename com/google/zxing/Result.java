package com.google.zxing;

import java.util.Map;

public final class Result {
    private final BarcodeFormat format;
    private final int numBits;
    private final byte[] rawBytes;
    private Map resultMetadata;
    private ResultPoint[] resultPoints;
    private final String text;
    private final long timestamp;

    public Result(String s, byte[] arr_b, int v, ResultPoint[] arr_resultPoint, BarcodeFormat barcodeFormat0, long v1) {
    }

    public Result(String s, byte[] arr_b, ResultPoint[] arr_resultPoint, BarcodeFormat barcodeFormat0) {
        this(s, arr_b, arr_resultPoint, barcodeFormat0, System.currentTimeMillis());
    }

    public Result(String s, byte[] arr_b, ResultPoint[] arr_resultPoint, BarcodeFormat barcodeFormat0, long v) {
    }

    public void addResultPoints(ResultPoint[] arr_resultPoint) {
    }

    public BarcodeFormat getBarcodeFormat() {
    }

    public int getNumBits() {
        return this.numBits;
    }

    public byte[] getRawBytes() {
        return this.rawBytes;
    }

    public Map getResultMetadata() {
    }

    public ResultPoint[] getResultPoints() {
        return this.resultPoints;
    }

    public String getText() {
    }

    public long getTimestamp() {
    }

    public void putAllMetadata(Map map0) {
    }

    public void putMetadata(ResultMetadataType resultMetadataType0, Object object0) {
    }

    @Override
    public String toString() {
        return this.text;
    }
}

