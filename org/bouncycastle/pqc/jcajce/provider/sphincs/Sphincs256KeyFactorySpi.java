package org.bouncycastle.pqc.jcajce.provider.sphincs;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;

public class Sphincs256KeyFactorySpi extends KeyFactorySpi implements AsymmetricKeyInfoConverter {
    @Override
    public PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override
    public PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {
        if((keySpec0 instanceof X509EncodedKeySpec)) {
            byte[] arr_b = ((X509EncodedKeySpec)keySpec0).getEncoded();
            try {
                return this.generatePublic(SubjectPublicKeyInfo.getInstance(arr_b));
            }
            catch(Exception exception0) {
                throw new InvalidKeySpecException(exception0.toString());
            }
        }
        throw new InvalidKeySpecException("Unknown key specification: " + keySpec0 + ".");
    }

    @Override
    public final KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
    }

    @Override
    public final Key engineTranslateKey(Key key0) throws InvalidKeyException {
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws IOException {
    }
}

