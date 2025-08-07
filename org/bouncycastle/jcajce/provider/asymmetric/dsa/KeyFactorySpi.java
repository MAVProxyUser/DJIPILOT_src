package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.DSAPrivateKey;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPrivateKeySpec;
import java.security.spec.DSAPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;

public class KeyFactorySpi extends BaseKeyFactorySpi {
    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {

        class org.bouncycastle.jcajce.provider.asymmetric.dsa.KeyFactorySpi.1 extends InvalidKeySpecException {
            final Exception val$e;

            org.bouncycastle.jcajce.provider.asymmetric.dsa.KeyFactorySpi.1(KeyFactorySpi keyFactorySpi0, String s, Exception exception0) {
            }

            @Override
            public Throwable getCause() {
            }
        }

    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
        if((class0.isAssignableFrom(DSAPublicKeySpec.class)) && ((key0 instanceof DSAPublicKey))) {
            return new DSAPublicKeySpec(((DSAPublicKey)key0).getY(), ((DSAPublicKey)key0).getParams().getP(), ((DSAPublicKey)key0).getParams().getQ(), ((DSAPublicKey)key0).getParams().getG());
        }
        return (class0.isAssignableFrom(DSAPrivateKeySpec.class)) && ((key0 instanceof DSAPrivateKey)) ? new DSAPrivateKeySpec(((DSAPrivateKey)key0).getX(), ((DSAPrivateKey)key0).getParams().getP(), ((DSAPrivateKey)key0).getParams().getQ(), ((DSAPrivateKey)key0).getParams().getG()) : super.engineGetKeySpec(key0, class0);
    }

    @Override
    protected Key engineTranslateKey(Key key0) throws InvalidKeyException {
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws IOException {
    }
}

