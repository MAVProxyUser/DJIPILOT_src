package org.bouncycastle.jcajce.provider.asymmetric.dstu;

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
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class BCDSTU4145PrivateKey implements ECPrivateKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier {
    private String algorithm;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient DERBitString publicKey;
    static final long serialVersionUID;
    private boolean withCompression;

    protected BCDSTU4145PrivateKey() {
    }

    public BCDSTU4145PrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0) {
    }

    public BCDSTU4145PrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, BCDSTU4145PublicKey bCDSTU4145PublicKey0, ECParameterSpec eCParameterSpec0) {
    }

    public BCDSTU4145PrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, BCDSTU4145PublicKey bCDSTU4145PublicKey0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0) {
    }

    public BCDSTU4145PrivateKey(ECPrivateKey eCPrivateKey0) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.d = eCPrivateKey0.getS();
        this.algorithm = eCPrivateKey0.getAlgorithm();
        this.ecSpec = eCPrivateKey0.getParams();
    }

    public BCDSTU4145PrivateKey(ECPrivateKeySpec eCPrivateKeySpec0) {
    }

    BCDSTU4145PrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    public BCDSTU4145PrivateKey(BCDSTU4145PrivateKey bCDSTU4145PrivateKey0) {
        this.algorithm = "DSTU4145";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.d = bCDSTU4145PrivateKey0.d;
        this.ecSpec = bCDSTU4145PrivateKey0.ecSpec;
        this.withCompression = bCDSTU4145PrivateKey0.withCompression;
        this.attrCarrier = bCDSTU4145PrivateKey0.attrCarrier;
        this.publicKey = bCDSTU4145PrivateKey0.publicKey;
    }

    public BCDSTU4145PrivateKey(org.bouncycastle.jce.spec.ECPrivateKeySpec eCPrivateKeySpec0) {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof BCDSTU4145PrivateKey) ? false : (this.getD().equals(((BCDSTU4145PrivateKey)object0).getD())) && (this.engineGetSpec().equals(((BCDSTU4145PrivateKey)object0).engineGetSpec()));
    }

    @Override
    public String getAlgorithm() {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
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
        return this.ecSpec == null ? null : EC5Util.convertSpec(this.ecSpec, this.withCompression);
    }

    @Override
    public ECParameterSpec getParams() {
    }

    private DERBitString getPublicKeyDetails(BCDSTU4145PublicKey bCDSTU4145PublicKey0) {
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

