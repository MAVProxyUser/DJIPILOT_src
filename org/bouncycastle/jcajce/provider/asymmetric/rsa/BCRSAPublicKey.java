package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.RSAKeyParameters;

public class BCRSAPublicKey implements RSAPublicKey {
    private static final AlgorithmIdentifier DEFAULT_ALGORITHM_IDENTIFIER;
    private transient AlgorithmIdentifier algorithmIdentifier;
    private BigInteger modulus;
    private BigInteger publicExponent;
    static final long serialVersionUID;

    static {
        BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER = new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE);
    }

    BCRSAPublicKey(RSAPublicKey rSAPublicKey0) {
        this.algorithmIdentifier = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAPublicKey0.getModulus();
        this.publicExponent = rSAPublicKey0.getPublicExponent();
    }

    BCRSAPublicKey(RSAPublicKeySpec rSAPublicKeySpec0) {
    }

    BCRSAPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    BCRSAPublicKey(RSAKeyParameters rSAKeyParameters0) {
        this.algorithmIdentifier = BCRSAPublicKey.DEFAULT_ALGORITHM_IDENTIFIER;
        this.modulus = rSAKeyParameters0.getModulus();
        this.publicExponent = rSAKeyParameters0.getExponent();
    }

    @Override
    public boolean equals(Object object0) {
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
        return this.getModulus().hashCode() ^ this.getPublicExponent().hashCode();
    }

    private void populateFromPublicKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override
    public String toString() {
        return "RSA Public Key\n            modulus: " + this.getModulus().toString(16) + "\n" + "    public exponent: " + this.getPublicExponent().toString(16) + "\n";
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

