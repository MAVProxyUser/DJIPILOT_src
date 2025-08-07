package dji.thirdparty.rx.exceptions;

public final class UnsubscribeFailedException extends RuntimeException {
    private static final long serialVersionUID;

    public UnsubscribeFailedException(String s, Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new NullPointerException();
        }
        super(s, throwable0);
    }

    public UnsubscribeFailedException(Throwable throwable0) {
    }
}

