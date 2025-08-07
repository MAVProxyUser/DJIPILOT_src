package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;

public class McElieceParameters implements CipherParameters {
    public static final int DEFAULT_M;
    public static final int DEFAULT_T;
    private Digest digest;
    private int fieldPoly;
    private int m;
    private int n;
    private int t;

    public McElieceParameters() {
    }

    public McElieceParameters(int v) {
    }

    public McElieceParameters(int v, int v1) {
    }

    public McElieceParameters(int v, int v1, int v2) {
    }

    public McElieceParameters(int v, int v1, int v2, Digest digest0) {
    }

    public McElieceParameters(int v, int v1, Digest digest0) {
    }

    public McElieceParameters(int v, Digest digest0) {
    }

    public McElieceParameters(Digest digest0) {
    }

    public int getFieldPoly() {
    }

    public int getM() {
        return this.m;
    }

    public int getN() {
    }

    public int getT() {
        return this.t;
    }
}

