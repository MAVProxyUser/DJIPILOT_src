package org.bouncycastle.math.field;

import java.math.BigInteger;

class PrimeField implements FiniteField {
    protected final BigInteger characteristic;

    PrimeField(BigInteger bigInteger0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.math.field.FiniteField
    public BigInteger getCharacteristic() {
    }

    @Override  // org.bouncycastle.math.field.FiniteField
    public int getDimension() {
        return 1;
    }

    @Override
    public int hashCode() {
        return this.characteristic.hashCode();
    }
}

