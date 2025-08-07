package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class JCERSAPublicKey implements RSAPublicKey {
    private BigInteger modulus;
    private BigInteger publicExponent;
    static final long serialVersionUID;

    JCERSAPublicKey(RSAPublicKey rSAPublicKey0) {
    }

    JCERSAPublicKey(RSAPublicKeySpec rSAPublicKeySpec0) {
    }

    JCERSAPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        try {
            org.bouncycastle.asn1.pkcs.RSAPublicKey rSAPublicKey0 = org.bouncycastle.asn1.pkcs.RSAPublicKey.getInstance(subjectPublicKeyInfo0.parsePublicKey());
            this.modulus = rSAPublicKey0.getModulus();
            this.publicExponent = rSAPublicKey0.getPublicExponent();
            return;
        }
        catch(IOException unused_ex) {
            throw new IllegalArgumentException("invalid info structure in RSA public key");
        }
    }

    JCERSAPublicKey(RSAKeyParameters rSAKeyParameters0) {
        this.modulus = rSAKeyParameters0.getModulus();
        this.publicExponent = rSAKeyParameters0.getExponent();
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return !(object0 instanceof RSAPublicKey) ? false : (this.getModulus().equals(((RSAPublicKey)object0).getModulus())) && (this.getPublicExponent().equals(((RSAPublicKey)object0).getPublicExponent()));
    }

    @Override
    public String getAlgorithm() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    @Override
    public BigInteger getModulus() {
    }

    @Override
    public BigInteger getPublicExponent() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

