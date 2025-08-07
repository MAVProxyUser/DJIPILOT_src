package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.crypto.params.ElGamalPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.ElGamalPrivateKey;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;
import org.bouncycastle.jce.spec.ElGamalPrivateKeySpec;

public class JCEElGamalPrivateKey implements DHPrivateKey, ElGamalPrivateKey, PKCS12BagAttributeCarrier {
    private PKCS12BagAttributeCarrierImpl attrCarrier;
    ElGamalParameterSpec elSpec;
    static final long serialVersionUID;
    BigInteger x;

    protected JCEElGamalPrivateKey() {
    }

    JCEElGamalPrivateKey(DHPrivateKey dHPrivateKey0) {
    }

    JCEElGamalPrivateKey(DHPrivateKeySpec dHPrivateKeySpec0) {
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.x = dHPrivateKeySpec0.getX();
        this.elSpec = new ElGamalParameterSpec(dHPrivateKeySpec0.getP(), dHPrivateKeySpec0.getG());
    }

    JCEElGamalPrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
    }

    JCEElGamalPrivateKey(ElGamalPrivateKeyParameters elGamalPrivateKeyParameters0) {
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        this.x = elGamalPrivateKeyParameters0.getX();
        this.elSpec = new ElGamalParameterSpec(elGamalPrivateKeyParameters0.getParameters().getP(), elGamalPrivateKeyParameters0.getParameters().getG());
    }

    JCEElGamalPrivateKey(ElGamalPrivateKey elGamalPrivateKey0) {
    }

    JCEElGamalPrivateKey(ElGamalPrivateKeySpec elGamalPrivateKeySpec0) {
    }

    @Override
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public ASN1Encodable getBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ElGamalKey
    public ElGamalParameterSpec getParameters() {
        return this.elSpec;
    }

    @Override  // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
    }

    @Override  // javax.crypto.interfaces.DHPrivateKey, org.bouncycastle.jce.interfaces.ElGamalPrivateKey
    public BigInteger getX() {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
        this.x = (BigInteger)objectInputStream0.readObject();
        this.elSpec = new ElGamalParameterSpec(((BigInteger)objectInputStream0.readObject()), ((BigInteger)objectInputStream0.readObject()));
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
        objectOutputStream0.writeObject(this.getX());
        objectOutputStream0.writeObject(this.elSpec.getP());
        objectOutputStream0.writeObject(this.elSpec.getG());
    }
}

