package io.reactivex.exceptions;

public final class MissingBackpressureException extends RuntimeException {
    private static final long serialVersionUID;

    public MissingBackpressureException() {
    }

    public MissingBackpressureException(String s) {
        super(s);
    }
}

