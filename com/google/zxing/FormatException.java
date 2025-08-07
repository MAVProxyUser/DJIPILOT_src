package com.google.zxing;

public final class FormatException extends ReaderException {
    private static final FormatException INSTANCE;

    static {
    }

    private FormatException() {
    }

    private FormatException(Throwable throwable0) {
        super(throwable0);
    }

    public static FormatException getFormatInstance() {
    }

    public static FormatException getFormatInstance(Throwable throwable0) {
        return FormatException.isStackTrace ? new FormatException(throwable0) : FormatException.INSTANCE;
    }
}

