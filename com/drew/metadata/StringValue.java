package com.drew.metadata;

import java.nio.charset.Charset;

public final class StringValue {
    private final byte[] hpl;
    private final Charset hri;

    public StringValue(byte[] arr_b, Charset charset0) {
        this.hpl = arr_b;
        this.hri = charset0;
    }

    public byte[] getBytes() {
    }

    public Charset getCharset() {
        return this.hri;
    }

    @Override
    public String toString() {
    }

    public String toString(Charset charset0) {
    }
}

