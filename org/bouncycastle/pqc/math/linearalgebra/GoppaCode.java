package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

public final class GoppaCode {
    public static class MaMaPe {
        private GF2Matrix h;
        private Permutation p;
        private GF2Matrix s;

        public MaMaPe(GF2Matrix gF2Matrix0, GF2Matrix gF2Matrix1, Permutation permutation0) {
        }

        public GF2Matrix getFirstMatrix() {
        }

        public Permutation getPermutation() {
        }

        public GF2Matrix getSecondMatrix() {
            return this.h;
        }
    }

    public static class MatrixSet {
        private GF2Matrix g;
        private int[] setJ;

        public MatrixSet(GF2Matrix gF2Matrix0, int[] arr_v) {
            this.g = gF2Matrix0;
            this.setJ = arr_v;
        }

        public GF2Matrix getG() {
        }

        public int[] getSetJ() {
        }
    }

    public static MaMaPe computeSystematicForm(GF2Matrix gF2Matrix0, SecureRandom secureRandom0) {
    }

    public static GF2Matrix createCanonicalCheckMatrix(GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0) {
    }

    public static GF2Vector syndromeDecode(GF2Vector gF2Vector0, GF2mField gF2mField0, PolynomialGF2mSmallM polynomialGF2mSmallM0, PolynomialGF2mSmallM[] arr_polynomialGF2mSmallM) {
    }
}

