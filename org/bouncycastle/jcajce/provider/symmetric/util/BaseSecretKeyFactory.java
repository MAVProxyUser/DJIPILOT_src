package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactorySpi;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class BaseSecretKeyFactory extends SecretKeyFactorySpi implements PBE {
    protected String algName;
    protected ASN1ObjectIdentifier algOid;

    protected BaseSecretKeyFactory(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // javax.crypto.SecretKeyFactorySpi
    protected SecretKey engineGenerateSecret(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override  // javax.crypto.SecretKeyFactorySpi
    protected KeySpec engineGetKeySpec(SecretKey secretKey0, Class class0) throws InvalidKeySpecException {
        if(class0 != null) {
            if(secretKey0 != null) {
                if(SecretKeySpec.class.isAssignableFrom(class0)) {
                    return new SecretKeySpec(secretKey0.getEncoded(), this.algName);
                }
                try {
                    return (KeySpec)class0.getConstructor(byte[].class).newInstance(secretKey0.getEncoded());
                }
                catch(Exception exception0) {
                    throw new InvalidKeySpecException(exception0.toString());
                }
            }
            throw new InvalidKeySpecException("key parameter is null");
        }
        throw new InvalidKeySpecException("keySpec parameter is null");
    }

    @Override  // javax.crypto.SecretKeyFactorySpi
    protected SecretKey engineTranslateKey(SecretKey secretKey0) throws InvalidKeyException {
    }
}

