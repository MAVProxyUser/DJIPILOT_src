package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.RSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.params.RSAKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class JCERSAPrivateKey implements RSAPrivateKey, PKCS12BagAttributeCarrier {
    private static BigInteger ZERO;
    private PKCS12BagAttributeCarrierImpl attrCarrier;
    protected BigInteger modulus;
    protected BigInteger privateExponent;
    static final long serialVersionUID;

    static {
    }

    protected JCERSAPrivateKey() {
    }

    JCERSAPrivateKey(RSAPrivateKey rSAPrivateKey0) {
    }

    JCERSAPrivateKey(RSAPrivateKeySpec rSAPrivateKeySpec0) {
    }

    JCERSAPrivateKey(RSAKeyParameters rSAKeyParameters0) {
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.modulus = rSAKeyParameters0.getModulus();
        this.privateExponent = rSAKeyParameters0.getExponent();
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public String getAlgorithm() {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
    }

    @Override
    public byte[] getEncoded() {
        AlgorithmIdentifier algorithmIdentifier0 = new AlgorithmIdentifier(PKCSObjectIdentifiers.rsaEncryption, DERNull.INSTANCE);
        BigInteger bigInteger0 = this.getPrivateExponent();
        return KeyUtil.getEncodedPrivateKeyInfo(algorithmIdentifier0, new org.bouncycastle.asn1.pkcs.RSAPrivateKey(this.getModulus(), JCERSAPrivateKey.ZERO, bigInteger0, JCERSAPrivateKey.ZERO, JCERSAPrivateKey.ZERO, JCERSAPrivateKey.ZERO, JCERSAPrivateKey.ZERO, JCERSAPrivateKey.ZERO));
    }

    @Override
    public String getFormat() {
    }

    @Override
    public BigInteger getModulus() {
    }

    @Override
    public BigInteger getPrivateExponent() {
    }

    @Override
    public int hashCode() {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

