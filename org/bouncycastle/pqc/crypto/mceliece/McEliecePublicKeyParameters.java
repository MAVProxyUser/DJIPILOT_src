package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.pqc.math.linearalgebra.GF2Matrix;

public class McEliecePublicKeyParameters extends McElieceKeyParameters {
    private GF2Matrix g;
    private int n;
    private int t;

    public McEliecePublicKeyParameters(int v, int v1, GF2Matrix gF2Matrix0) {
    }

    public GF2Matrix getG() {
    }

    public int getK() {
        return this.g.getNumRows();
    }

    public int getN() {
    }

    public int getT() {
    }
}

