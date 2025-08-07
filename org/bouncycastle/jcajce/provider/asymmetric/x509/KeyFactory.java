package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public class KeyFactory extends KeyFactorySpi {
    @Override
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    protected PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    protected KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
        if((class0.isAssignableFrom(PKCS8EncodedKeySpec.class)) && (key0.getFormat().equals("PKCS#8"))) {
            return new PKCS8EncodedKeySpec(key0.getEncoded());
        }
        if((class0.isAssignableFrom(X509EncodedKeySpec.class)) && (key0.getFormat().equals("X.509"))) {
            return new X509EncodedKeySpec(key0.getEncoded());
        }
        throw new InvalidKeySpecException("not implemented yet " + key0 + " " + class0);
    }

    @Override
    protected Key engineTranslateKey(Key key0) throws InvalidKeyException {
    }
}

