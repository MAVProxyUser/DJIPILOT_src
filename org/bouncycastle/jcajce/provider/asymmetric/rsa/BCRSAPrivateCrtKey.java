package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;

public class BCRSAPrivateCrtKey extends BCRSAPrivateKey implements RSAPrivateCrtKey {
    private BigInteger crtCoefficient;
    private BigInteger primeExponentP;
    private BigInteger primeExponentQ;
    private BigInteger primeP;
    private BigInteger primeQ;
    private BigInteger publicExponent;
    static final long serialVersionUID;

    BCRSAPrivateCrtKey(RSAPrivateCrtKey rSAPrivateCrtKey0) {
    }

    BCRSAPrivateCrtKey(RSAPrivateCrtKeySpec rSAPrivateCrtKeySpec0) {
    }

    BCRSAPrivateCrtKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
        this(RSAPrivateKey.getInstance(privateKeyInfo0.parsePrivateKey()));
    }

    BCRSAPrivateCrtKey(RSAPrivateKey rSAPrivateKey0) {
    }

    BCRSAPrivateCrtKey(RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters0) {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey
    public boolean equals(Object object0) {
    }

    @Override
    public BigInteger getCrtCoefficient() {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey
    public byte[] getEncoded() {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey
    public String getFormat() {
    }

    @Override
    public BigInteger getPrimeExponentP() {
    }

    @Override
    public BigInteger getPrimeExponentQ() {
        return this.primeExponentQ;
    }

    @Override
    public BigInteger getPrimeP() {
    }

    @Override
    public BigInteger getPrimeQ() {
        return this.primeQ;
    }

    @Override
    public BigInteger getPublicExponent() {
    }

    @Override  // org.bouncycastle.jcajce.provider.asymmetric.rsa.BCRSAPrivateKey
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

