package org.bouncycastle.openssl;

public class EncryptionException extends PEMException {
    private Throwable cause;

    public EncryptionException(String s) {
    }

    public EncryptionException(String s, Throwable throwable0) {
        super(s);
        this.cause = throwable0;
    }

    @Override  // org.bouncycastle.openssl.PEMException
    public Throwable getCause() {
        return this.cause;
    }
}

