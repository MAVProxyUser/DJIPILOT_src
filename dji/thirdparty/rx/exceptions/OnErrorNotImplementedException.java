package dji.thirdparty.rx.exceptions;

public class OnErrorNotImplementedException extends RuntimeException {
    private static final long serialVersionUID;

    public OnErrorNotImplementedException(String s, Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new NullPointerException();
        }
        super(s, throwable0);
    }

    public OnErrorNotImplementedException(Throwable throwable0) {
    }
}

