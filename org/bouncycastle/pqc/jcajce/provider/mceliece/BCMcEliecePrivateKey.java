package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.PrivateKey;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.mceliece.McEliecePrivateKeyParameters;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;
import org.bouncycastle.pqc.math.linearalgebra.GF2mField;
import org.bouncycastle.pqc.math.linearalgebra.Permutation;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialGF2mSmallM;

public class BCMcEliecePrivateKey implements PrivateKey, CipherParameters {
    private McEliecePrivateKeyParameters params;
    private static final long serialVersionUID;

    public BCMcEliecePrivateKey(McEliecePrivateKeyParameters mcEliecePrivateKeyParameters0) {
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

    public GF2mField getField() {
    }

    @Override
    public String getFormat() {
    }

    public PolynomialGF2mSmallM getGoppaPoly() {
    }

    public GF2Matrix getH() {
    }

    public int getK() {
    }

    AsymmetricKeyParameter getKeyParams() {
    }

    public int getN() {
    }

    public Permutation getP1() {
    }

    public Permutation getP2() {
    }

    public PolynomialGF2mSmallM[] getQInv() {
    }

    public GF2Matrix getSInv() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

