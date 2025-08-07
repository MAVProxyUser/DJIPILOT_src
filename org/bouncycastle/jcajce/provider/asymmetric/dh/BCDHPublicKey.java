package org.bouncycastle.jcajce.provider.asymmetric.dh;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.pkcs.DHParameter;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x9.DomainParameters;
import org.bouncycastle.asn1.x9.ValidationParams;
import org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import org.bouncycastle.crypto.params.DHParameters;
import org.bouncycastle.crypto.params.DHPublicKeyParameters;
import org.bouncycastle.crypto.params.DHValidationParameters;
import org.bouncycastle.jcajce.provider.asymmetric.util.KeyUtil;

public class BCDHPublicKey implements DHPublicKey {
    private transient DHPublicKeyParameters dhPublicKey;
    private transient DHParameterSpec dhSpec;
    private transient SubjectPublicKeyInfo info;
    static final long serialVersionUID;
    private BigInteger y;

    BCDHPublicKey(BigInteger bigInteger0, DHParameterSpec dHParameterSpec0) {
    }

    BCDHPublicKey(DHPublicKey dHPublicKey0) {
    }

    BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec0) {
    }

    public BCDHPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        ASN1Integer aSN1Integer0;
        this.info = subjectPublicKeyInfo0;
        try {
            aSN1Integer0 = (ASN1Integer)subjectPublicKeyInfo0.parsePublicKey();
        }
        catch(IOException unused_ex) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
        this.y = aSN1Integer0.getValue();
        ASN1Sequence aSN1Sequence0 = ASN1Sequence.getInstance(subjectPublicKeyInfo0.getAlgorithm().getParameters());
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = subjectPublicKeyInfo0.getAlgorithm().getAlgorithm();
        if(!aSN1ObjectIdentifier0.equals(PKCSObjectIdentifiers.dhKeyAgreement) && !this.isPKCSParam(aSN1Sequence0)) {
            if(aSN1ObjectIdentifier0.equals(X9ObjectIdentifiers.dhpublicnumber)) {
                DomainParameters domainParameters0 = DomainParameters.getInstance(aSN1Sequence0);
                this.dhSpec = new DHParameterSpec(domainParameters0.getP(), domainParameters0.getG());
                ValidationParams validationParams0 = domainParameters0.getValidationParams();
                if(validationParams0 != null) {
                    this.dhPublicKey = new DHPublicKeyParameters(this.y, new DHParameters(domainParameters0.getP(), domainParameters0.getG(), domainParameters0.getQ(), domainParameters0.getJ(), new DHValidationParameters(validationParams0.getSeed(), validationParams0.getPgenCounter().intValue())));
                    return;
                }
                this.dhPublicKey = new DHPublicKeyParameters(this.y, new DHParameters(domainParameters0.getP(), domainParameters0.getG(), domainParameters0.getQ(), domainParameters0.getJ(), null));
                return;
            }
            throw new IllegalArgumentException("unknown algorithm type: " + aSN1ObjectIdentifier0);
        }
        DHParameter dHParameter0 = DHParameter.getInstance(aSN1Sequence0);
        this.dhSpec = dHParameter0.getL() == null ? new DHParameterSpec(dHParameter0.getP(), dHParameter0.getG()) : new DHParameterSpec(dHParameter0.getP(), dHParameter0.getG(), dHParameter0.getL().intValue());
        this.dhPublicKey = new DHPublicKeyParameters(this.y, new DHParameters(this.dhSpec.getP(), this.dhSpec.getG()));
    }

    BCDHPublicKey(DHPublicKeyParameters dHPublicKeyParameters0) {
    }

    public DHPublicKeyParameters engineGetKeyParameters() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public String getAlgorithm() {
    }

    @Override
    public byte[] getEncoded() {
        SubjectPublicKeyInfo subjectPublicKeyInfo0 = this.info;
        if(subjectPublicKeyInfo0 != null) {
            return KeyUtil.getEncodedSubjectPublicKeyInfo(subjectPublicKeyInfo0);
        }
        ASN1Primitive aSN1Primitive0 = new DHParameter(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).toASN1Primitive();
        return KeyUtil.getEncodedSubjectPublicKeyInfo(new AlgorithmIdentifier(PKCSObjectIdentifiers.dhKeyAgreement, aSN1Primitive0), new ASN1Integer(this.y));
    }

    @Override
    public String getFormat() {
    }

    @Override  // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
    }

    @Override  // javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
    }

    @Override
    public int hashCode() {
    }

    private boolean isPKCSParam(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 2) {
            return true;
        }
        if(aSN1Sequence0.size() > 3) {
            return false;
        }
        ASN1Integer aSN1Integer0 = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(2));
        ASN1Integer aSN1Integer1 = ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(0));
        return aSN1Integer0.getValue().compareTo(BigInteger.valueOf(aSN1Integer1.getValue().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

