package org.bouncycastle.eac.jcajce;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

class NamedEACHelper implements EACHelper {
    private final String providerName;

    NamedEACHelper(String s) {
    }

    @Override  // org.bouncycastle.eac.jcajce.EACHelper
    public KeyFactory createKeyFactory(String s) throws NoSuchProviderException, NoSuchAlgorithmException {
    }
}

