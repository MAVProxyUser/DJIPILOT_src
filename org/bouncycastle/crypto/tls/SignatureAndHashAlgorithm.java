package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class SignatureAndHashAlgorithm {
    protected short hash;
    protected short signature;

    public SignatureAndHashAlgorithm(short v, short v1) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public short getHash() {
        return this.hash;
    }

    public short getSignature() {
    }

    @Override
    public int hashCode() {
    }

    public static SignatureAndHashAlgorithm parse(InputStream inputStream0) throws IOException {
    }
}

