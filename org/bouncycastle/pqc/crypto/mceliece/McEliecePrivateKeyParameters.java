package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;
import org.bouncycastle.pqc.math.linearalgebra.GF2mField;
import org.bouncycastle.pqc.math.linearalgebra.Permutation;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialGF2mSmallM;

public class McEliecePrivateKeyParameters extends McElieceKeyParameters {
    private GF2mField field;
    private PolynomialGF2mSmallM goppaPoly;
    private GF2Matrix h;
    private int k;
    private int n;
    private String oid;
    private Permutation p1;
    private Permutation p2;
    private PolynomialGF2mSmallM[] qInv;
    private GF2Matrix sInv;

    public McEliecePrivateKeyParameters(int v, int v1, GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0, Permutation permutation0, Permutation permutation1, GF2Matrix gF2Matrix0) {
    }

    public McEliecePrivateKeyParameters(int v, int v1, byte[] arr_b, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3, byte[] arr_b4, byte[] arr_b5, byte[][] arr2_b) {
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
    }

    public Permutation getP1() {
    }

    public Permutation getP2() {
    }

    public PolynomialGF2mSmallM[] getQInv() {
    }

    public GF2Matrix getSInv() {
        return this.sInv;
    }
}

