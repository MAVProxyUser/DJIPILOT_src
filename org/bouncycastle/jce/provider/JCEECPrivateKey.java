package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class JCEECPrivateKey implements ECPrivateKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier {
    private String algorithm;
    private PKCS12BagAttributeCarrierImpl attrCarrier;
    private BigInteger d;
    private ECParameterSpec ecSpec;
    private DERBitString publicKey;
    private boolean withCompression;

    protected JCEECPrivateKey() {
    }

    public JCEECPrivateKey(String s, ECPrivateKeySpec eCPrivateKeySpec0) {
    }

    public JCEECPrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0) {
    }

    public JCEECPrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, JCEECPublicKey jCEECPublicKey0, ECParameterSpec eCParameterSpec0) {
    }

    public JCEECPrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, JCEECPublicKey jCEECPublicKey0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0) {
    }

    public JCEECPrivateKey(String s, JCEECPrivateKey jCEECPrivateKey0) {
    }

    public JCEECPrivateKey(String s, org.bouncycastle.jce.spec.ECPrivateKeySpec eCPrivateKeySpec0) {
    }

    public JCEECPrivateKey(ECPrivateKey eCPrivateKey0) {
    }

    JCEECPrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECPrivateKey
    public BigInteger getD() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECKey
    public org.bouncycastle.jce.spec.ECParameterSpec getParameters() {
    }

    @Override
    public ECParameterSpec getParams() {
    }

    private DERBitString getPublicKeyDetails(JCEECPublicKey jCEECPublicKey0) {
        try {
            return SubjectPublicKeyInfo.getInstance(ASN1Primitive.fromByteArray(jCEECPublicKey0.getEncoded())).getPublicKeyData();
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    @Override
    public BigInteger getS() {
    }

    @Override
    public int hashCode() {
    }

    private void populateFromPrivKeyInfo(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.ECPointEncoder
    public void setPointFormat(String s) {
    }

    @Override
    public String toString() {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

