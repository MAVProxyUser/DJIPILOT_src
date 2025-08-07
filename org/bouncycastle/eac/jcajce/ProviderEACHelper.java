package org.bouncycastle.eac.jcajce;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;

class ProviderEACHelper implements EACHelper {
    private final Provider provider;

    ProviderEACHelper(Provider provider0) {
    }

    @Override  // org.bouncycastle.eac.jcajce.EACHelper
    public KeyFactory createKeyFactory(String s) throws NoSuchAlgorithmException {
    }
}

