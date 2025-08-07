package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

public class Permutation {
    private int[] perm;

    public Permutation(int v) {
        if(v > 0) {
            this.perm = new int[v];
            for(int v1 = v - 1; v1 >= 0; --v1) {
                this.perm[v1] = v1;
            }
            return;
        }
        throw new IllegalArgumentException("invalid length");
    }

    public Permutation(int v, SecureRandom secureRandom0) {
        if(v > 0) {
            this.perm = new int[v];
            int[] arr_v = new int[v];
            for(int v2 = 0; v2 < v; ++v2) {
                arr_v[v2] = v2;
            }
            int v3 = v;
            for(int v1 = 0; v1 < v; ++v1) {
                int v4 = RandUtils.nextInt(secureRandom0, v3);
                --v3;
                this.perm[v1] = arr_v[v4];
                arr_v[v4] = arr_v[v3];
            }
            return;
        }
        throw new IllegalArgumentException("invalid length");
    }

    public Permutation(byte[] arr_b) {
    }

    public Permutation(int[] arr_v) {
    }

    public Permutation computeInverse() {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public byte[] getEncoded() {
        int v = this.perm.length;
        int v1 = IntegerFunctions.ceilLog256(v - 1);
        byte[] arr_b = new byte[v * v1 + 4];
        LittleEndianConversions.I2OSP(v, arr_b, 0);
        for(int v2 = 0; v2 < v; ++v2) {
            LittleEndianConversions.I2OSP(this.perm[v2], arr_b, v2 * v1 + 4, v1);
        }
        return arr_b;
    }

    public int[] getVector() {
    }

    @Override
    public int hashCode() {
    }

    private boolean isPermutation(int[] arr_v) {
    }

    public Permutation rightMultiply(Permutation permutation0) {
    }

    @Override
    public String toString() {
    }
}

