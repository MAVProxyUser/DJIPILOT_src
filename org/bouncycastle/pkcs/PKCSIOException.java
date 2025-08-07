package org.bouncycastle.pkcs;

import java.io.IOException;

public class PKCSIOException extends IOException {
    private Throwable cause;

    public PKCSIOException(String s) {
        super(s);
    }

    public PKCSIOException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

