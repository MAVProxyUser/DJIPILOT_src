package dji.thirdparty.rx.exceptions;

public final class OnCompletedFailedException extends RuntimeException {
    private static final long serialVersionUID;

    public OnCompletedFailedException(String s, Throwable throwable0) {
    }

    public OnCompletedFailedException(Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new NullPointerException();
        }
        super(throwable0);
    }
}

