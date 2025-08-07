package org.msgpack.core;

import java.math.BigInteger;

public class MessageIntegerOverflowException extends MessageTypeException {
    private final BigInteger bigInteger;

    public MessageIntegerOverflowException(long v) {
    }

    public MessageIntegerOverflowException(String s, BigInteger bigInteger0) {
    }

    public MessageIntegerOverflowException(BigInteger bigInteger0) {
    }

    public BigInteger getBigInteger() {
    }

    @Override
    public String getMessage() {
    }
}

