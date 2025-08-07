package org.bouncycastle.util.io.pem;

import java.io.IOException;

public class PemGenerationException extends IOException {
    private Throwable cause;

    public PemGenerationException(String s) {
        super(s);
    }

    public PemGenerationException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

