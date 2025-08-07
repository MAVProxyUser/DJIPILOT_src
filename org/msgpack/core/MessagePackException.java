package org.msgpack.core;

public class MessagePackException extends RuntimeException {
    public static final IllegalStateException UNREACHABLE;

    static {
        MessagePackException.UNREACHABLE = new IllegalStateException("Cannot reach here");
    }

    public MessagePackException() {
    }

    public MessagePackException(String s) {
        super(s);
    }

    public MessagePackException(String s, Throwable throwable0) {
    }

    public MessagePackException(Throwable throwable0) {
    }

    public static UnsupportedOperationException UNSUPPORTED(String s) {
        return new UnsupportedOperationException(s);
    }
}

