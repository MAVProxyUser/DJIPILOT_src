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
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PrivateKeyInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x9.DHDomainParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHPrivateKeyParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.PKCS12BagAttributeCarrierImpl;
import org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier;

public class JCEDHPrivateKey implements DHPrivateKey, PKCS12BagAttributeCarrier {
    private PKCS12BagAttributeCarrier attrCarrier;
    private DHParameterSpec dhSpec;
    private PrivateKeyInfo info;
    static final long serialVersionUID;
    BigInteger x;

    protected JCEDHPrivateKey() {
    }

    JCEDHPrivateKey(DHPrivateKey dHPrivateKey0) {
    }

    JCEDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec0) {
    }

    JCEDHPrivateKey(PrivateKeyInfo privateKeyInfo0) throws IOException {
        DHParameterSpec dHParameterSpec0;
        this.attrCarrier = new PKCS12BagAttributeCarrierImpl();
        ASN1Sequence aSN1Sequence0 = ASN1Sequence.getInstance(privateKeyInfo0.getAlgorithmId().getParameters());
        ASN1Integer aSN1Integer0 = ASN1Integer.getInstance(privateKeyInfo0.parsePrivateKey());
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = privateKeyInfo0.getAlgorithmId().getAlgorithm();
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
            DHDomainParameters dHDomainParameters0 = DHDomainParameters.getInstance(aSN1Sequence0);
            dHParameterSpec0 = new DHParameterSpec(dHDomainParameters0.getP().getValue(), dHDomainParameters0.getG().getValue());
        }
        else {
            dHParameterSpec0 = new DHParameterSpec(dHParameter0.getP(), dHParameter0.getG(), dHParameter0.getL().intValue());
        }
    label_17:
        this.dhSpec = dHParameterSpec0;
    }

    JCEDHPrivateKey(DHPrivateKeyParameters dHPrivateKeyParameters0) {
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
        if(this.info == null) {
            goto label_2;
        }
        try {
            return this.info.getEncoded("DER");
        label_2:
            DHParameter dHParameter0 = new DHParameter(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL());
            return new PrivateKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.dhKeyAgreement, dHParameter0), new ASN1Integer(this.getX())).getEncoded("DER");
        }
        catch(IOException unused_ex) {
            return null;
        }
    }

    @Override
    public String getFormat() {
    }

    @Override  // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
    }

    @Override  // javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override  // org.bouncycastle.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

