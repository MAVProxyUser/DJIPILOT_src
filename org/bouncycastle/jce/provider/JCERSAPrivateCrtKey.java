package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.pkcs.RSAPrivateKey;
import org.bouncycastle.crypto.params.RSAPrivateCrtKeyParameters;

public class JCERSAPrivateCrtKey extends JCERSAPrivateKey implements RSAPrivateCrtKey {
    private BigInteger crtCoefficient;
    private BigInteger primeExponentP;
    private BigInteger primeExponentQ;
    private BigInteger primeP;
    private BigInteger primeQ;
    private BigInteger publicExponent;
    static final long serialVersionUID;

    JCERSAPrivateCrtKey(RSAPrivateCrtKey rSAPrivateCrtKey0) {
    }

    JCERSAPrivateCrtKey(RSAPrivateCrtKeySpec rSAPrivateCrtKeySpec0) {
    }

    JCERSAPrivateCrtKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    JCERSAPrivateCrtKey(RSAPrivateKey rSAPrivateKey0) {
    }

    JCERSAPrivateCrtKey(RSAPrivateCrtKeyParameters rSAPrivateCrtKeyParameters0) {
    }

    @Override  // org.bouncycastle.jce.provider.JCERSAPrivateKey
    public boolean equals(Object object0) {
    }

    @Override
    public BigInteger getCrtCoefficient() {
    }

    @Override  // org.bouncycastle.jce.provider.JCERSAPrivateKey
    public byte[] getEncoded() {
    }

    @Override  // org.bouncycastle.jce.provider.JCERSAPrivateKey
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
        return this.primeP;
    }

    @Override
    public BigInteger getPrimeQ() {
    }

    @Override
    public BigInteger getPublicExponent() {
    }

    @Override  // org.bouncycastle.jce.provider.JCERSAPrivateKey
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

