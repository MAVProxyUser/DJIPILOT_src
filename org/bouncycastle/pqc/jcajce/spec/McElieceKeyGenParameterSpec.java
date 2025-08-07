package org.bouncycastle.pqc.jcajce.spec;

import java.security.InvalidParameterException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialRingGF2;

public class McElieceKeyGenParameterSpec implements AlgorithmParameterSpec {
    public static final int DEFAULT_M;
    public static final int DEFAULT_T;
    private int fieldPoly;
    private int m;
    private int n;
    private int t;

    public McElieceKeyGenParameterSpec() {
    }

    public McElieceKeyGenParameterSpec(int v) {
        int v1;
        if(v >= 1) {
            this.m = 0;
            this.n = 1;
            while(true) {
                v1 = this.n;
                if(v1 >= v) {
                    break;
                }
                this.n = v1 << 1;
                ++this.m;
            }
            this.t = v1 >>> 1;
            int v2 = this.m;
            this.t /= v2;
            this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(v2);
            return;
        }
        throw new IllegalArgumentException("key size must be positive");
    }

    public McElieceKeyGenParameterSpec(int v, int v1) throws InvalidParameterException {
    }

    public McElieceKeyGenParameterSpec(int v, int v1, int v2) {
    }

    public int getFieldPoly() {
    }

    public int getM() {
    }

    public int getN() {
    }

    public int getT() {
    }
}

