package org.bouncycastle.jcajce.provider.asymmetric.ec;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.crypto.params.ECPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.jce.interfaces.ECPointEncoder;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class BCECPrivateKey implements ECPrivateKey, ECPointEncoder, org.bouncycastle.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier {
    private String algorithm;
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;
    private transient ProviderConfiguration configuration;
    private transient BigInteger d;
    private transient ECParameterSpec ecSpec;
    private transient DERBitString publicKey;
    static final long serialVersionUID;
    private boolean withCompression;

    protected BCECPrivateKey() {
    }

    public BCECPrivateKey(String s, ECPrivateKeySpec eCPrivateKeySpec0, ProviderConfiguration providerConfiguration0) {
    }

    BCECPrivateKey(String s, PrivateKeyInfo privateKeyInfo0, ProviderConfiguration providerConfiguration0) throws IOException {
    }

    public BCECPrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, BCECPublicKey bCECPublicKey0, ECParameterSpec eCParameterSpec0, ProviderConfiguration providerConfiguration0) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        ECDomainParameters eCDomainParameters0 = eCPrivateKeyParameters0.getParameters();
        this.algorithm = s;
        this.d = eCPrivateKeyParameters0.getD();
        this.configuration = providerConfiguration0;
        this.ecSpec = eCParameterSpec0 == null ? new ECParameterSpec(EC5Util.convertCurve(eCDomainParameters0.getCurve(), eCDomainParameters0.getSeed()), new ECPoint(eCDomainParameters0.getG().getAffineXCoord().toBigInteger(), eCDomainParameters0.getG().getAffineYCoord().toBigInteger()), eCDomainParameters0.getN(), eCDomainParameters0.getH().intValue()) : eCParameterSpec0;
        this.publicKey = this.getPublicKeyDetails(bCECPublicKey0);
    }

    public BCECPrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, BCECPublicKey bCECPublicKey0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0, ProviderConfiguration providerConfiguration0) {
        this.algorithm = "EC";
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        ECDomainParameters eCDomainParameters0 = eCPrivateKeyParameters0.getParameters();
        this.algorithm = s;
        this.d = eCPrivateKeyParameters0.getD();
        this.configuration = providerConfiguration0;
        this.ecSpec = eCParameterSpec0 == null ? new ECParameterSpec(EC5Util.convertCurve(eCDomainParameters0.getCurve(), eCDomainParameters0.getSeed()), new ECPoint(eCDomainParameters0.getG().getAffineXCoord().toBigInteger(), eCDomainParameters0.getG().getAffineYCoord().toBigInteger()), eCDomainParameters0.getN(), eCDomainParameters0.getH().intValue()) : EC5Util.convertSpec(EC5Util.convertCurve(eCParameterSpec0.getCurve(), eCParameterSpec0.getSeed()), eCParameterSpec0);
        try {
            this.publicKey = this.getPublicKeyDetails(bCECPublicKey0);
        }
        catch(Exception unused_ex) {
            this.publicKey = null;
        }
    }

    public BCECPrivateKey(String s, ECPrivateKeyParameters eCPrivateKeyParameters0, ProviderConfiguration providerConfiguration0) {
    }

    public BCECPrivateKey(String s, BCECPrivateKey bCECPrivateKey0) {
    }

    public BCECPrivateKey(String s, org.bouncycastle.jce.spec.ECPrivateKeySpec eCPrivateKeySpec0, ProviderConfiguration providerConfiguration0) {
    }

    public BCECPrivateKey(ECPrivateKey eCPrivateKey0, ProviderConfiguration providerConfiguration0) {
    }

    org.bouncycastle.jce.spec.ECParameterSpec engineGetSpec() {
        ECParameterSpec eCParameterSpec0 = this.ecSpec;
        return eCParameterSpec0 == null ? this.configuration.getEcImplicitlyCa() : EC5Util.convertSpec(eCParameterSpec0, this.withCompression);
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

    @Override  // org.bouncycastle.jce.interfaces.ECPrivateKey
    public BigInteger getD() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
        return "PKCS#8";
    }

    @Override  // org.bouncycastle.jce.interfaces.ECKey
    public org.bouncycastle.jce.spec.ECParameterSpec getParameters() {
        return this.ecSpec == null ? null : EC5Util.convertSpec(this.ecSpec, this.withCompression);
    }

    @Override
    public ECParameterSpec getParams() {
    }

    private DERBitString getPublicKeyDetails(BCECPublicKey bCECPublicKey0) {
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
        this.withCompression = "UNCOMPRESSED".equalsIgnoreCase(s) ^ 1;
    }

    @Override
    public String toString() {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

