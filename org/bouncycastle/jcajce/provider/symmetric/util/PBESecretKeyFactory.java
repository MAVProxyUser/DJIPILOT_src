package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class PBESecretKeyFactory extends BaseSecretKeyFactory implements PBE {
    private int digest;
    private boolean forCipher;
    private int ivSize;
    private int keySize;
    private int scheme;

    public PBESecretKeyFactory(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z, int v, int v1, int v2, int v3) {
    }

    @Override  // org.bouncycastle.jcajce.provider.symmetric.util.BaseSecretKeyFactory
    protected SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
    }
}

