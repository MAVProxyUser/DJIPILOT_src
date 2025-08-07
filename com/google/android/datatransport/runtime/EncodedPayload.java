package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import java.util.Arrays;

public final class EncodedPayload {
    private final byte[] bytes;
    private final Encoding encoding;

    public EncodedPayload(Encoding encoding0, byte[] arr_b) {
        if(encoding0 != null) {
            if(arr_b != null) {
                this.encoding = encoding0;
                this.bytes = arr_b;
                return;
            }
            throw new NullPointerException("bytes is null");
        }
        throw new NullPointerException("encoding is null");
    }

    @Override
    public boolean equals(Object object0) {
    }

    public byte[] getBytes() {
    }

    public Encoding getEncoding() {
    }

    @Override
    public int hashCode() {
        int v = Arrays.hashCode(this.bytes);
        return (this.encoding.hashCode() ^ 1000003) * 1000003 ^ v;
    }

    @Override
    public String toString() {
    }
}

