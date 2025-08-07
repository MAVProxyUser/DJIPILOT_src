package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.DHDomainParameters;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;

public class JCEDHPublicKey implements DHPublicKey {
    private DHParameterSpec dhSpec;
    private SubjectPublicKeyInfo info;
    static final long serialVersionUID;
    private BigInteger y;

    JCEDHPublicKey(BigInteger bigInteger0, DHParameterSpec dHParameterSpec0) {
    }

    JCEDHPublicKey(DHPublicKey dHPublicKey0) {
    }

    JCEDHPublicKey(DHPublicKeySpec dHPublicKeySpec0) {
    }

    JCEDHPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        DHParameterSpec dHParameterSpec0;
        ASN1Integer aSN1Integer0;
        this.info = subjectPublicKeyInfo0;
        try {
            aSN1Integer0 = (ASN1Integer)subjectPublicKeyInfo0.parsePublicKey();
        }
        catch(IOException unused_ex) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
        this.y = aSN1Integer0.getValue();
        ASN1Sequence aSN1Sequence0 = ASN1Sequence.getInstance(subjectPublicKeyInfo0.getAlgorithmId().getParameters());
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = subjectPublicKeyInfo0.getAlgorithmId().getAlgorithm();
        if(!aSN1ObjectIdentifier0.equals(PKCSObjectIdentifiers.dhKeyAgreement) && !this.isPKCSParam(aSN1Sequence0)) {
            if(aSN1ObjectIdentifier0.equals(X9ObjectIdentifiers.dhpublicnumber)) {
                DHDomainParameters dHDomainParameters0 = DHDomainParameters.getInstance(aSN1Sequence0);
                dHParameterSpec0 = new DHParameterSpec(dHDomainParameters0.getP().getValue(), dHDomainParameters0.getG().getValue());
                goto label_20;
            }
            throw new IllegalArgumentException("unknown algorithm type: " + aSN1ObjectIdentifier0);
        }
        else {
            DHParameter dHParameter0 = DHParameter.getInstance(aSN1Sequence0);
            dHParameterSpec0 = dHParameter0.getL() == null ? new DHParameterSpec(dHParameter0.getP(), dHParameter0.getG()) : new DHParameterSpec(dHParameter0.getP(), dHParameter0.getG(), dHParameter0.getL().intValue());
        }
    label_20:
        this.dhSpec = dHParameterSpec0;
    }

    JCEDHPublicKey(DHPublicKeyParameters dHPublicKeyParameters0) {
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

    @Override  // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
    }

    @Override  // javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return this.y;
    }

    private boolean isPKCSParam(ASN1Sequence aSN1Sequence0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

