package org.bouncycastle.i18n;

public class LocalizedException extends Exception {
    private Throwable cause;
    protected ErrorBundle message;

    public LocalizedException(ErrorBundle errorBundle0) {
    }

    public LocalizedException(ErrorBundle errorBundle0, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }

    public ErrorBundle getErrorMessage() {
    }
}

