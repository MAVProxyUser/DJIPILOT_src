package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPublicKey;
import java.security.spec.DSAPublicKeySpec;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.DSAPublicKeyParameters;

public class BCDSAPublicKey implements DSAPublicKey {
    private static BigInteger ZERO;
    private transient DSAParams dsaSpec;
    private transient DSAPublicKeyParameters lwKeyParams;
    private static final long serialVersionUID;
    private BigInteger y;

    static {
    }

    BCDSAPublicKey(DSAPublicKey dSAPublicKey0) {
    }

    BCDSAPublicKey(DSAPublicKeySpec dSAPublicKeySpec0) {
    }

    public BCDSAPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    BCDSAPublicKey(DSAPublicKeyParameters dSAPublicKeyParameters0) {
    }

    DSAPublicKeyParameters engineGetKeyParameters() {
    }

    @Override
    public boolean equals(Object object0) {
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
    }

    private boolean isNotNull(ASN1Encodable aSN1Encodable0) {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override
    public String toString() {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
        BigInteger bigInteger0;
        objectOutputStream0.defaultWriteObject();
        DSAParams dSAParams0 = this.dsaSpec;
        if(dSAParams0 == null) {
            bigInteger0 = BCDSAPublicKey.ZERO;
        }
        else {
            objectOutputStream0.writeObject(dSAParams0.getP());
            objectOutputStream0.writeObject(this.dsaSpec.getQ());
            bigInteger0 = this.dsaSpec.getG();
        }
        objectOutputStream0.writeObject(bigInteger0);
    }
}

