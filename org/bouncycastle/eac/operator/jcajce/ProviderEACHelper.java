package org.bouncycastle.eac.operator.jcajce;

import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;

class ProviderEACHelper extends EACHelper {
    private final Provider provider;

    ProviderEACHelper(Provider provider0) {
        this.provider = provider0;
    }

    @Override  // org.bouncycastle.eac.operator.jcajce.EACHelper
    protected Signature createSignature(String s) throws NoSuchAlgorithmException {
    }
}

