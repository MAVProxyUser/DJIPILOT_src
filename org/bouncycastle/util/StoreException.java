package org.bouncycastle.util;

public class StoreException extends RuntimeException {
    private Throwable _e;

    public StoreException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
        return this._e;
    }
}

