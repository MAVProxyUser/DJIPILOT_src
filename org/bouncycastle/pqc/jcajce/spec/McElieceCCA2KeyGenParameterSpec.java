package org.bouncycastle.pqc.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.pqc.math.linearalgebra.PolynomialRingGF2;

public class McElieceCCA2KeyGenParameterSpec implements AlgorithmParameterSpec {
    public static final int DEFAULT_M;
    public static final int DEFAULT_T;
    public static final String SHA1;
    public static final String SHA224;
    public static final String SHA256;
    public static final String SHA384;
    public static final String SHA512;
    private final String digest;
    private int fieldPoly;
    private final int m;
    private final int n;
    private final int t;

    public McElieceCCA2KeyGenParameterSpec() {
    }

    public McElieceCCA2KeyGenParameterSpec(int v) {
    }

    public McElieceCCA2KeyGenParameterSpec(int v, int v1) {
    }

    public McElieceCCA2KeyGenParameterSpec(int v, int v1, int v2) {
    }

    public McElieceCCA2KeyGenParameterSpec(int v, int v1, int v2, String s) {
    }

    public McElieceCCA2KeyGenParameterSpec(int v, int v1, String s) {
    }

    public McElieceCCA2KeyGenParameterSpec(int v, String s) {
        int v1 = 1;
        if(v >= 1) {
            int v2;
            for(v2 = 0; v1 < v; ++v2) {
                v1 <<= 1;
            }
            this.t = (v1 >>> 1) / v2;
            this.m = v2;
            this.n = v1;
            this.fieldPoly = PolynomialRingGF2.getIrreduciblePolynomial(v2);
            this.digest = s;
            return;
        }
        throw new IllegalArgumentException("key size must be positive");
    }

    // String Decryptor: 1 succeeded, 0 failed
    public String getDigest() {
        return this.digest;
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

