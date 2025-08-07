package dji.thirdparty.rx.exceptions;

public class MissingBackpressureException extends Exception {
    private static final long serialVersionUID;

    public MissingBackpressureException() {
    }

    public MissingBackpressureException(String s) {
        super(s);
    }
}

