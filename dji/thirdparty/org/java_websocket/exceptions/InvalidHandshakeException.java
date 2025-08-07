package dji.thirdparty.org.java_websocket.exceptions;

public class InvalidHandshakeException extends InvalidDataException {
    private static final long serialVersionUID;

    public InvalidHandshakeException() {
    }

    public InvalidHandshakeException(String s) {
        super(1002, s);
    }

    public InvalidHandshakeException(String s, Throwable throwable0) {
    }

    public InvalidHandshakeException(Throwable throwable0) {
    }
}

