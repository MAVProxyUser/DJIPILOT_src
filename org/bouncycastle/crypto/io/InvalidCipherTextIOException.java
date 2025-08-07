package org.bouncycastle.crypto.io;

public class InvalidCipherTextIOException extends CipherIOException {
    private static final long serialVersionUID;

    public InvalidCipherTextIOException(String s, Throwable throwable0) {
        super(s, throwable0);
    }
}

