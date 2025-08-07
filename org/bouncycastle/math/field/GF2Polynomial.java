package org.bouncycastle.math.field;

import org.bouncycastle.util.Arrays;

class GF2Polynomial implements Polynomial {
    protected final int[] exponents;

    GF2Polynomial(int[] arr_v) {
        this.exponents = Arrays.clone(arr_v);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.math.field.Polynomial
    public int getDegree() {
    }

    @Override  // org.bouncycastle.math.field.Polynomial
    public int[] getExponentsPresent() {
        return Arrays.clone(this.exponents);
    }

    @Override
    public int hashCode() {
    }
}

