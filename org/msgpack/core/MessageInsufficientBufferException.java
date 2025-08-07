package org.msgpack.core;

public class MessageInsufficientBufferException extends MessagePackException {
    public MessageInsufficientBufferException() {
    }

    public MessageInsufficientBufferException(String s) {
        super(s);
    }

    public MessageInsufficientBufferException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public MessageInsufficientBufferException(Throwable throwable0) {
    }
}

