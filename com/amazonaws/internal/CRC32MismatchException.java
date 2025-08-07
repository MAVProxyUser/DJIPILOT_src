package com.amazonaws.internal;

import java.io.IOException;

public class CRC32MismatchException extends IOException {
    private static final long serialVersionUID;

    public CRC32MismatchException(String s) {
    }

    public CRC32MismatchException(String s, Throwable throwable0) {
        super(s, throwable0);
    }
}

