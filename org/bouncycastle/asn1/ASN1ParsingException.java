package org.bouncycastle.asn1;

public class ASN1ParsingException extends IllegalStateException {
    private Throwable cause;

    public ASN1ParsingException(String s) {
    }

    public ASN1ParsingException(String s, Throwable throwable0) {
    }

    @Override
    public Throwable getCause() {
        return this.cause;
    }
}

