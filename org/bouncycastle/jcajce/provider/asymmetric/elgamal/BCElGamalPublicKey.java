package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.oiw.ElGamalParameter;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.jce.interfaces.ElGamalPublicKey;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;
import org.bouncycastle.jce.spec.ElGamalPublicKeySpec;

public class BCElGamalPublicKey implements DHPublicKey, ElGamalPublicKey {
    private transient ElGamalParameterSpec elSpec;
    static final long serialVersionUID;
    private BigInteger y;

    BCElGamalPublicKey(BigInteger bigInteger0, ElGamalParameterSpec elGamalParameterSpec0) {
    }

    BCElGamalPublicKey(DHPublicKey dHPublicKey0) {
    }

    BCElGamalPublicKey(DHPublicKeySpec dHPublicKeySpec0) {
    }

    BCElGamalPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
        ASN1Integer aSN1Integer0;
        ElGamalParameter elGamalParameter0 = ElGamalParameter.getInstance(subjectPublicKeyInfo0.getAlgorithm().getParameters());
        try {
            aSN1Integer0 = (ASN1Integer)subjectPublicKeyInfo0.parsePublicKey();
        }
        catch(IOException unused_ex) {
            throw new IllegalArgumentException("invalid info structure in DSA public key");
        }
        this.y = aSN1Integer0.getValue();
        this.elSpec = new ElGamalParameterSpec(elGamalParameter0.getP(), elGamalParameter0.getG());
    }

    BCElGamalPublicKey(ElGamalPublicKeyParameters elGamalPublicKeyParameters0) {
    }

    BCElGamalPublicKey(ElGamalPublicKey elGamalPublicKey0) {
    }

    BCElGamalPublicKey(ElGamalPublicKeySpec elGamalPublicKeySpec0) {
        this.y = elGamalPublicKeySpec0.getY();
        this.elSpec = new ElGamalParameterSpec(elGamalPublicKeySpec0.getParams().getP(), elGamalPublicKeySpec0.getParams().getG());
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public String getAlgorithm() {
        return "ElGamal";
    }

    @Override
    public byte[] getEncoded() {
    }

    @Override
    public String getFormat() {
    }

    @Override  // org.bouncycastle.jce.interfaces.ElGamalKey
    public ElGamalParameterSpec getParameters() {
    }

    @Override  // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return new DHParameterSpec(this.elSpec.getP(), this.elSpec.getG());
    }

    @Override  // javax.crypto.interfaces.DHPublicKey, org.bouncycastle.jce.interfaces.ElGamalPublicKey
    public BigInteger getY() {
    }

    @Override
    public int hashCode() {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

