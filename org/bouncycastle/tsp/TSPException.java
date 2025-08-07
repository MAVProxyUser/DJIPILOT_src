package org.bouncycastle.tsp;

public class TSPException extends Exception {
    Throwable underlyingException;

    public TSPException(String s) {
    }

    public TSPException(String s, Throwable throwable0) {
        super(s);
        this.underlyingException = throwable0;
    }

    @Override
    public Throwable getCause() {
    }

    public Exception getUnderlyingException() {
        return (Exception)this.underlyingException;
    }
}

