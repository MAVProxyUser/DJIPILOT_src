package org.bouncycastle.openssl;

import java.io.IOException;

public class PEMException extends IOException {
    Exception underlying;

    public PEMException(String s) {
    }

    public PEMException(String s, Exception exception0) {
    }

    @Override
    public Throwable getCause() {
    }

    public Exception getUnderlyingException() {
    }
}

