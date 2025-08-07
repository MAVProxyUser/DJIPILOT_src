package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.jce.spec.ECPrivateKeySpec;

public class KeyFactorySpi extends BaseKeyFactorySpi implements AsymmetricKeyInfoConverter {
    public static class EC extends KeyFactorySpi {
    }

    public static class ECDH extends KeyFactorySpi {
    }

    public static class ECDHC extends KeyFactorySpi {
    }

    public static class ECDSA extends KeyFactorySpi {
    }

    public static class ECGOST3410 extends KeyFactorySpi {
        public ECGOST3410() {
            super("ECGOST3410", BouncyCastleProvider.CONFIGURATION);
        }
    }

    public static class ECMQV extends KeyFactorySpi {
    }

    String algorithm;
    ProviderConfiguration configuration;

    KeyFactorySpi(String s, ProviderConfiguration providerConfiguration0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public PrivateKey engineGeneratePrivate(KeySpec keySpec0) throws InvalidKeySpecException {
        if((keySpec0 instanceof ECPrivateKeySpec)) {
            return new BCECPrivateKey(this.algorithm, ((ECPrivateKeySpec)keySpec0), this.configuration);
        }
        return (keySpec0 instanceof java.security.spec.ECPrivateKeySpec) ? new BCECPrivateKey(this.algorithm, ((java.security.spec.ECPrivateKeySpec)keySpec0), this.configuration) : super.engineGeneratePrivate(keySpec0);
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public PublicKey engineGeneratePublic(KeySpec keySpec0) throws InvalidKeySpecException {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.util.BaseKeyFactorySpi
    public KeySpec engineGetKeySpec(Key key0, Class class0) throws InvalidKeySpecException {
    }

    @Override
    protected Key engineTranslateKey(Key key0) throws InvalidKeyException {
        if((key0 instanceof ECPublicKey)) {
            return new BCECPublicKey(((ECPublicKey)key0), this.configuration);
        }
        if((key0 instanceof ECPrivateKey)) {
            return new BCECPrivateKey(((ECPrivateKey)key0), this.configuration);
        }
        throw new InvalidKeyException("key type unknown");
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PrivateKey generatePrivate(PrivateKeyInfo privateKeyInfo0) throws IOException {
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = privateKeyInfo0.getPrivateKeyAlgorithm().getAlgorithm();
        if(aSN1ObjectIdentifier0.equals(X9ObjectIdentifiers.id_ecPublicKey)) {
            return new BCECPrivateKey(this.algorithm, privateKeyInfo0, this.configuration);
        }
        throw new IOException("algorithm identifier " + aSN1ObjectIdentifier0 + " in key not recognised");
    }

    @Override  // org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter
    public PublicKey generatePublic(SubjectPublicKeyInfo subjectPublicKeyInfo0) throws IOException {
    }
}

