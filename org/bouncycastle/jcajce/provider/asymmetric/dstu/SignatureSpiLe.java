package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import java.security.SignatureException;

public class SignatureSpiLe extends SignatureSpi {
    @Override  // org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi
    protected byte[] engineSign() throws SignatureException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.dstu.SignatureSpi
    protected boolean engineVerify(byte[] arr_b) throws SignatureException {
    }

    void reverseBytes(byte[] arr_b) {
    }
}

