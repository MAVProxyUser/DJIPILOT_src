package com.google.zxing.common;

import java.util.List;

public final class DecoderResult {
    private final List byteSegments;
    private final String ecLevel;
    private Integer erasures;
    private Integer errorsCorrected;
    private int numBits;
    private Object other;
    private final byte[] rawBytes;
    private final int structuredAppendParity;
    private final int structuredAppendSequenceNumber;
    private final String text;

    public DecoderResult(byte[] arr_b, String s, List list0, String s1) {
    }

    public DecoderResult(byte[] arr_b, String s, List list0, String s1, int v, int v1) {
        this.rawBytes = arr_b;
        this.numBits = arr_b == null ? 0 : arr_b.length * 8;
        this.text = s;
        this.byteSegments = list0;
        this.ecLevel = s1;
        this.structuredAppendParity = v1;
        this.structuredAppendSequenceNumber = v;
    }

    public List getByteSegments() {
        return this.byteSegments;
    }

    public String getECLevel() {
    }

    public Integer getErasures() {
    }

    public Integer getErrorsCorrected() {
    }

    public int getNumBits() {
    }

    public Object getOther() {
    }

    public byte[] getRawBytes() {
    }

    public int getStructuredAppendParity() {
    }

    public int getStructuredAppendSequenceNumber() {
    }

    public String getText() {
    }

    public boolean hasStructuredAppend() {
        return this.structuredAppendParity >= 0 && this.structuredAppendSequenceNumber >= 0;
    }

    public void setErasures(Integer integer0) {
        this.erasures = integer0;
    }

    public void setErrorsCorrected(Integer integer0) {
    }

    public void setNumBits(int v) {
    }

    public void setOther(Object object0) {
    }
}

