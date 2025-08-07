package org.bouncycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;
import java.util.Vector;

public abstract class GF2nField {
    protected GF2Polynomial fieldPolynomial;
    protected Vector fields;
    protected int mDegree;
    protected Vector matrices;
    protected final SecureRandom random;

    protected GF2nField(SecureRandom secureRandom0) {
    }

    protected abstract void computeCOBMatrix(GF2nField arg1);

    protected abstract void computeFieldPolynomial();

    public final GF2nElement convert(GF2nElement gF2nElement0, GF2nField gF2nField0) throws RuntimeException {
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 != null && ((object0 instanceof GF2nField))) {
            if(((GF2nField)object0).mDegree != this.mDegree) {
                return false;
            }
            if(!this.fieldPolynomial.equals(((GF2nField)object0).fieldPolynomial)) {
                return false;
            }
            return ((this instanceof GF2nPolynomialField)) && !(((GF2nField)object0) instanceof GF2nPolynomialField) ? false : !(this instanceof GF2nONBField) || ((((GF2nField)object0) instanceof GF2nONBField));
        }
        return false;
    }

    public final int getDegree() {
        return this.mDegree;
    }

    public final GF2Polynomial getFieldPolynomial() {
    }

    protected abstract GF2nElement getRandomRoot(GF2Polynomial arg1);

    @Override
    public int hashCode() {
        return this.mDegree + this.fieldPolynomial.hashCode();
    }

    protected final GF2Polynomial[] invertMatrix(GF2Polynomial[] arr_gF2Polynomial) {
    }
}

