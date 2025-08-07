package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAPrivateKeySpec;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.DSAPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class JDKDSAPrivateKey implements DSAPrivateKey, PKCS12BagAttributeCarrier {
    private PKCS12BagAttributeCarrierImpl attrCarrier;
    DSAParams dsaSpec;
    private static final long serialVersionUID;
    BigInteger x;

    protected JDKDSAPrivateKey() {
    }

    JDKDSAPrivateKey(DSAPrivateKey dSAPrivateKey0) {
    }

    JDKDSAPrivateKey(DSAPrivateKeySpec dSAPrivateKeySpec0) {
    }

    JDKDSAPrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    JDKDSAPrivateKey(DSAPrivateKeyParameters dSAPrivateKeyParameters0) {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof DSAPrivateKey) ? false : (this.getX().equals(((DSAPrivateKey)object0).getX())) && (this.getParams().getG().equals(((DSAPrivateKey)object0).getParams().getG())) && (this.getParams().getP().equals(((DSAPrivateKey)object0).getParams().getP())) && (this.getParams().getQ().equals(((DSAPrivateKey)object0).getParams().getQ()));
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
        return "PKCS#8";
    }

    @Override
    public DSAParams getParams() {
    }

    @Override
    public BigInteger getX() {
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
        objectOutputStream0.writeObject(this.x);
        objectOutputStream0.writeObject(this.dsaSpec.getP());
        objectOutputStream0.writeObject(this.dsaSpec.getQ());
        objectOutputStream0.writeObject(this.dsaSpec.getG());
        this.attrCarrier.writeObject(objectOutputStream0);
    }
}

