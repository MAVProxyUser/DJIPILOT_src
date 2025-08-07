package org.bouncycastle.util.encoders;

public class EncoderException extends IllegalStateException {
    private Throwable cause;

    EncoderException(String s, Throwable throwable0) {
        super(s);
        this.cause = throwable0;
    }

    @Override
    public Throwable getCause() {
    }
}

