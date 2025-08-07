package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPublicKeySpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;

public class JDKDSAPublicKey implements DSAPublicKey {
    private DSAParams dsaSpec;
    private static final long serialVersionUID;
    private BigInteger y;

    JDKDSAPublicKey(BigInteger bigInteger0, DSAParameterSpec dSAParameterSpec0) {
    }

    JDKDSAPublicKey(DSAPublicKey dSAPublicKey0) {
    }

    JDKDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec0) {
    }

    JDKDSAPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    JDKDSAPublicKey(DSAPublicKeyParameters dSAPublicKeyParameters0) {
        this.y = dSAPublicKeyParameters0.getY();
        this.dsaSpec = new DSAParameterSpec(dSAPublicKeyParameters0.getParameters().getP(), dSAPublicKeyParameters0.getParameters().getQ(), dSAPublicKeyParameters0.getParameters().getG());
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof DSAPublicKey)) {
            return false;
        }
        if(this.getY().equals(((DSAPublicKey)object0).getY())) {
            BigInteger bigInteger0 = ((DSAPublicKey)object0).getParams().getG();
            if(this.getParams().getG().equals(bigInteger0)) {
                BigInteger bigInteger1 = ((DSAPublicKey)object0).getParams().getP();
                if(this.getParams().getP().equals(bigInteger1)) {
                    BigInteger bigInteger2 = ((DSAPublicKey)object0).getParams().getQ();
                    return this.getParams().getQ().equals(bigInteger2);
                }
            }
        }
        return false;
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

    @Override
    public DSAParams getParams() {
    }

    @Override
    public BigInteger getY() {
    }

    @Override
    public int hashCode() {
        return this.getY().hashCode() ^ this.getParams().getG().hashCode() ^ this.getParams().getP().hashCode() ^ this.getParams().getQ().hashCode();
    }

    private boolean isNotNull(ASN1Encodable aSN1Encodable0) {
        return aSN1Encodable0 != null && !DERNull.INSTANCE.equals(aSN1Encodable0);
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
        this.y = (BigInteger)objectInputStream0.readObject();
        this.dsaSpec = new DSAParameterSpec(((BigInteger)objectInputStream0.readObject()), ((BigInteger)objectInputStream0.readObject()), ((BigInteger)objectInputStream0.readObject()));
    }

    @Override
    public String toString() {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

