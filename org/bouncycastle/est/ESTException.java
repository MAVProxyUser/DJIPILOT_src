package org.bouncycastle.est;

import java.io.IOException;
import java.io.InputStream;

public class ESTException extends IOException {
    private static final long MAX_ERROR_BODY;
    private InputStream body;
    private Throwable cause;
    private int statusCode;

    public ESTException(String s) {
    }

    public ESTException(String s, Throwable throwable0) {
    }

    public ESTException(String s, Throwable throwable0, int v, InputStream inputStream0) {
    }

    public InputStream getBody() {
    }

    @Override
    public Throwable getCause() {
    }

    @Override
    public String getMessage() {
        return super.getMessage() + " HTTP Status Code: " + this.statusCode;
    }

    public int getStatusCode() {
    }
}

