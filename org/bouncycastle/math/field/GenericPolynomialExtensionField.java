package org.bouncycastle.math.field;

import java.math.BigInteger;

class GenericPolynomialExtensionField implements PolynomialExtensionField {
    protected final Polynomial minimalPolynomial;
    protected final FiniteField subfield;

    GenericPolynomialExtensionField(FiniteField finiteField0, Polynomial polynomial0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // org.bouncycastle.math.field.FiniteField
    public BigInteger getCharacteristic() {
    }

    @Override  // org.bouncycastle.math.field.ExtensionField
    public int getDegree() {
    }

    @Override  // org.bouncycastle.math.field.FiniteField
    public int getDimension() {
    }

    @Override  // org.bouncycastle.math.field.PolynomialExtensionField
    public Polynomial getMinimalPolynomial() {
    }

    @Override  // org.bouncycastle.math.field.ExtensionField
    public FiniteField getSubfield() {
    }

    @Override
    public int hashCode() {
    }
}

