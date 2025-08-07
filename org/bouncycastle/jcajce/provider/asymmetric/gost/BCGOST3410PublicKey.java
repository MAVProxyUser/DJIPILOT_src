package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.GOST3410PublicKeyParameters;
import org.bouncycastle.jce.interfaces.GOST3410Params;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import org.bouncycastle.jce.spec.GOST3410ParameterSpec;
import org.bouncycastle.jce.spec.GOST3410PublicKeySpec;

public class BCGOST3410PublicKey implements GOST3410PublicKey {
    private transient GOST3410Params gost3410Spec;
    static final long serialVersionUID;
    private BigInteger y;

    BCGOST3410PublicKey(BigInteger bigInteger0, GOST3410ParameterSpec gOST3410ParameterSpec0) {
        this.y = bigInteger0;
        this.gost3410Spec = gOST3410ParameterSpec0;
    }

    BCGOST3410PublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    BCGOST3410PublicKey(GOST3410PublicKeyParameters gOST3410PublicKeyParameters0, GOST3410ParameterSpec gOST3410ParameterSpec0) {
    }

    BCGOST3410PublicKey(GOST3410PublicKey gOST3410PublicKey0) {
    }

    BCGOST3410PublicKey(GOST3410PublicKeySpec gOST3410PublicKeySpec0) {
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

    @Override  // org.bouncycastle.jce.interfaces.GOST3410Key
    public GOST3410Params getParameters() {
        return this.gost3410Spec;
    }

    @Override  // org.bouncycastle.jce.interfaces.GOST3410PublicKey
    public BigInteger getY() {
        return this.y;
    }

    @Override
    public int hashCode() {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    @Override
    public String toString() {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
        String s;
        objectOutputStream0.defaultWriteObject();
        if(this.gost3410Spec.getPublicKeyParamSetOID() == null) {
            objectOutputStream0.writeObject(null);
            objectOutputStream0.writeObject(this.gost3410Spec.getPublicKeyParameters().getP());
            objectOutputStream0.writeObject(this.gost3410Spec.getPublicKeyParameters().getQ());
            s = this.gost3410Spec.getPublicKeyParameters().getA();
        }
        else {
            s = this.gost3410Spec.getPublicKeyParamSetOID();
        }
        objectOutputStream0.writeObject(s);
        objectOutputStream0.writeObject(this.gost3410Spec.getDigestParamSetOID());
        objectOutputStream0.writeObject(this.gost3410Spec.getEncryptionParamSetOID());
    }
}

