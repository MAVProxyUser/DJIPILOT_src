package org.bouncycastle.tsp;

import java.io.IOException;

public class TSPIOException extends IOException {
    Throwable underlyingException;

    public TSPIOException(String s) {
    }

    public TSPIOException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }

    public Exception getUnderlyingException() {
        return (Exception)this.underlyingException;
    }
}

