package org.bouncycastle.jcajce.provider.asymmetric.ecgost;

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
import org.bouncycastle.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class BCECGOST3410PrivateKey implements ECPrivateKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier {
    private String algorithm;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient GOST3410PublicKeyAlgParameters gostParams;
    private transient DERBitString publicKey;
    static final long serialVersionUID;
    private boolean withCompression;

    protected BCECGOST3410PrivateKey() {
    }

    public BCECGOST3410PrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0) {
    }

    public BCECGOST3410PrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, BCECGOST3410PublicKey bCECGOST3410PublicKey0, ECParameterSpec eCParameterSpec0) {
    }

    public BCECGOST3410PrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, BCECGOST3410PublicKey bCECGOST3410PublicKey0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0) {
    }

    public BCECGOST3410PrivateKey(ECPrivateKey eCPrivateKey0) {
    }

    public BCECGOST3410PrivateKey(ECPrivateKeySpec eCPrivateKeySpec0) {
    }

    BCECGOST3410PrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    public BCECGOST3410PrivateKey(BCECGOST3410PrivateKey bCECGOST3410PrivateKey0) {
    }

    public BCECGOST3410PrivateKey(org.bouncycastle.jce.spec.ECPrivateKeySpec eCPrivateKeySpec0) {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof BCECGOST3410PrivateKey) ? false : (this.getD().equals(((BCECGOST3410PrivateKey)object0).getD())) && (this.engineGetSpec().equals(((BCECGOST3410PrivateKey)object0).engineGetSpec()));
    }

    private void extractBytes(byte[] arr_b, int v, BigInteger bigInteger0) {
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
        return this.ecSpec;
    }

    private DERBitString getPublicKeyDetails(BCECGOST3410PublicKey bCECGOST3410PublicKey0) {
    }

    @Override
    public BigInteger getS() {
    }

    @Override
    public int hashCode() {
        return this.getD().hashCode() ^ this.engineGetSpec().hashCode();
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
        this.withCompression = "UNCOMPRESSED".equalsIgnoreCase(s) ^ 1;
    }

    @Override
    public String toString() {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

