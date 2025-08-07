package org.bouncycastle.jce.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.crypto.params.ElGamalPublicKeyParameters;
import org.bouncycastle.jce.interfaces.ElGamalPublicKey;
import org.bouncycastle.jce.spec.ElGamalParameterSpec;
import org.bouncycastle.jce.spec.ElGamalPublicKeySpec;

public class JCEElGamalPublicKey implements DHPublicKey, ElGamalPublicKey {
    private ElGamalParameterSpec elSpec;
    static final long serialVersionUID;
    private BigInteger y;

    JCEElGamalPublicKey(BigInteger bigInteger0, ElGamalParameterSpec elGamalParameterSpec0) {
    }

    JCEElGamalPublicKey(DHPublicKey dHPublicKey0) {
    }

    JCEElGamalPublicKey(DHPublicKeySpec dHPublicKeySpec0) {
        this.y = dHPublicKeySpec0.getY();
        this.elSpec = new ElGamalParameterSpec(dHPublicKeySpec0.getP(), dHPublicKeySpec0.getG());
    }

    JCEElGamalPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo0) {
    }

    JCEElGamalPublicKey(ElGamalPublicKeyParameters elGamalPublicKeyParameters0) {
    }

    JCEElGamalPublicKey(ElGamalPublicKey elGamalPublicKey0) {
    }

    JCEElGamalPublicKey(ElGamalPublicKeySpec elGamalPublicKeySpec0) {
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

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
    }
}

