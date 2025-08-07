package com.google.zxing;

public final class NotFoundException extends ReaderException {
    private static final NotFoundException INSTANCE;

    static {
        NotFoundException notFoundException0 = new NotFoundException();
        NotFoundException.INSTANCE = notFoundException0;
        notFoundException0.setStackTrace(NotFoundException.NO_TRACE);
    }

    public static NotFoundException getNotFoundInstance() {
    }
}

