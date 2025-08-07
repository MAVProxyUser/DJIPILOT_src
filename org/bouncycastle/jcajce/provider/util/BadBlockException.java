package org.bouncycastle.jcajce.provider.util;

import javax.crypto.BadPaddingException;

public class BadBlockException extends BadPaddingException {
    private final Throwable cause;

    public BadBlockException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
    }
}

