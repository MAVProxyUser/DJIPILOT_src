package org.bouncycastle.pqc.jcajce.provider.mceliece;

import java.security.PublicKey;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.pqc.crypto.mceliece.McElieceCCA2PublicKeyParameters;
import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

public class BCMcElieceCCA2PublicKey implements PublicKey, CipherParameters {
    private McElieceCCA2PublicKeyParameters params;
    private static final long serialVersionUID;

    public BCMcElieceCCA2PublicKey(McElieceCCA2PublicKeyParameters mcElieceCCA2PublicKeyParameters0) {
        this.params = mcElieceCCA2PublicKeyParameters0;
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
    }

    public int getT() {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

