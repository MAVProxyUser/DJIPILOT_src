package net.tsz.afinal.exception;

public class AfinalException extends RuntimeException {
    private static final long serialVersionUID;

    public AfinalException() {
    }

    public AfinalException(String s) {
        super(s);
    }

    public AfinalException(String s, Throwable throwable0) {
    }

    public AfinalException(Throwable throwable0) {
        super(throwable0);
    }
}

