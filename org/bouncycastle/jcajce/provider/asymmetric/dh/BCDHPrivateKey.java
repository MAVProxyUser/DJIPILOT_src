package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x9.DomainParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class BCDHPrivateKey implements DHPrivateKey, PKCS12BagAttributeCarrier {
    private transient PKCS12BagAttributeCarrierImpl attrCarrier;
    private transient DHParameterSpec dhSpec;
    private transient PrivateKeyInfo info;
    static final long serialVersionUID;
    private BigInteger x;

    protected BCDHPrivateKey() {
    }

    BCDHPrivateKey(DHPrivateKey dHPrivateKey0) {
    }

    BCDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec0) {
    }

    public BCDHPrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
        DHParameterSpec dHParameterSpec0;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        ASN1Sequence aSN1Sequence0 = ASN1Sequence.getInstance(privateKeyInfo0.getPrivateKeyAlgorithm().getParameters());
        ASN1Integer aSN1Integer0 = (ASN1Integer)privateKeyInfo0.parsePrivateKey();
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = privateKeyInfo0.getPrivateKeyAlgorithm().getAlgorithm();
        this.info = privateKeyInfo0;
        this.x = aSN1Integer0.getValue();
        if(!aSN1ObjectIdentifier0.equals(PKCSObjectIdentifiers.dhKeyAgreement)) {
            goto label_14;
        }
        DHParameter dHParameter0 = DHParameter.getInstance(aSN1Sequence0);
        if(dHParameter0.getL() == null) {
            dHParameterSpec0 = new DHParameterSpec(dHParameter0.getP(), dHParameter0.getG());
            goto label_17;
        label_14:
            if(!aSN1ObjectIdentifier0.equals(X9ObjectIdentifiers.dhpublicnumber)) {
                throw new IllegalArgumentException("unknown algorithm type: " + aSN1ObjectIdentifier0);
            }
            DomainParameters domainParameters0 = DomainParameters.getInstance(aSN1Sequence0);
            dHParameterSpec0 = new DHParameterSpec(domainParameters0.getP(), domainParameters0.getG());
        }
        else {
            dHParameterSpec0 = new DHParameterSpec(dHParameter0.getP(), dHParameter0.getG(), dHParameter0.getL().intValue());
        }
    label_17:
        this.dhSpec = dHParameterSpec0;
    }

    BCDHPrivateKey(DHPrivateKeyParameters dHPrivateKeyParameters0) {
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
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    @Override  // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
    }

    @Override  // javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.x;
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

