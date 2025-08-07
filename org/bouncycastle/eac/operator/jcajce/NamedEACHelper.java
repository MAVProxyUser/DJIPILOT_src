package org.bouncycastle.eac.operator.jcajce;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;

class NamedEACHelper extends EACHelper {
    private final String providerName;

    NamedEACHelper(String s) {
    }

    @Override  // org.bouncycastle.eac.operator.jcajce.EACHelper
    protected Signature createSignature(String s) throws NoSuchProviderException, NoSuchAlgorithmException {
    }
}

