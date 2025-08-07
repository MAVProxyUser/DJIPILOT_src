package org.bouncycastle.util.encoders;

public class DecoderException extends IllegalStateException {
    private Throwable cause;

    DecoderException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

