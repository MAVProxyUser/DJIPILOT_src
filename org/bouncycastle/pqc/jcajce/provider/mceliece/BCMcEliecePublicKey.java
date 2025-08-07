package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.PublicKey;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.mceliece.McEliecePublicKeyParameters;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

public class BCMcEliecePublicKey implements PublicKey {
    private McEliecePublicKeyParameters params;
    private static final long serialVersionUID;

    public BCMcEliecePublicKey(McEliecePublicKeyParameters mcEliecePublicKeyParameters0) {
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

    public GF2Matrix getG() {
    }

    public int getK() {
    }

    AsymmetricKeyParameter getKeyParams() {
    }

    public int getN() {
        return this.params.getN();
    }

    public int getT() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
        return "McEliecePublicKey:\n length of the code         : " + this.params.getN() + "\n" + " error correction capability: " + this.params.getT() + "\n" + " generator matrix           : " + this.params.getG();
    }
}

