package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;
import org.bouncycastle.pqc.math.linearalgebra.GF2mField;
import org.bouncycastle.pqc.math.linearalgebra.Permutation;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialGF2mSmallM;

public class McElieceCCA2PrivateKeyParameters extends McElieceCCA2KeyParameters {
    private GF2mField field;
    private PolynomialGF2mSmallM goppaPoly;
    private GF2Matrix h;
    private int k;
    private int n;
    private Permutation p;
    private PolynomialGF2mSmallM[] qInv;

    public McElieceCCA2PrivateKeyParameters(int v, int v1, GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0, GF2Matrix gF2Matrix0, Permutation permutation0, String s) {
    }

    public McElieceCCA2PrivateKeyParameters(int v, int v1, GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0, Permutation permutation0, String s) {
    }

    public GF2mField getField() {
    }

    public PolynomialGF2mSmallM getGoppaPoly() {
    }

    public GF2Matrix getH() {
    }

    public int getK() {
    }

    public int getN() {
        return this.n;
    }

    public Permutation getP() {
    }

    public PolynomialGF2mSmallM[] getQInv() {
    }

    public int getT() {
    }
}

