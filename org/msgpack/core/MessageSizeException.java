package org.msgpack.core;

public class MessageSizeException extends MessagePackException {
    private final long size;

    public MessageSizeException(long v) {
    }

    public MessageSizeException(String s, long v) {
    }

    public long getSize() {
        return this.size;
    }
}

