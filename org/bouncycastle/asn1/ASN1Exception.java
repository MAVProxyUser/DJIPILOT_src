package org.bouncycastle.asn1;

import java.io.IOException;

public class ASN1Exception extends IOException {
    private Throwable cause;

    ASN1Exception(String s) {
    }

    ASN1Exception(String s, Throwable throwable0) {
        super(s);
        this.cause = throwable0;
    }

    @Override
    public Throwable getCause() {
    }
}

