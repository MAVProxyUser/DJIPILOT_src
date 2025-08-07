package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

class DefiniteLengthInputStream extends LimitedInputStream {
    private static final byte[] EMPTY_BYTES;
    private final int _originalLength;
    private int _remaining;

    static {
    }

    DefiniteLengthInputStream(InputStream inputStream0, int v) {
    }

    @Override  // org.bouncycastle.asn1.LimitedInputStream
    int getRemaining() {
    }

    @Override
    public int read() throws IOException {
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) throws IOException {
    }

    byte[] toByteArray() throws IOException {
    }
}

