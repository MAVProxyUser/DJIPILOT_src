package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.crypto.CipherParameters;

public class DHParameters implements CipherParameters {
    private static final int DEFAULT_MINIMUM_LENGTH;
    private BigInteger g;
    private BigInteger j;
    private int l;
    private int m;
    private BigInteger p;
    private BigInteger q;
    private DHValidationParameters validation;

    public DHParameters(BigInteger bigInteger0, BigInteger bigInteger1) {
        this(bigInteger0, bigInteger1, null, 0);
    }

    public DHParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2) {
    }

    public DHParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, int v) {
    }

    public DHParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, int v, int v1) {
    }

    public DHParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, int v, int v1, BigInteger bigInteger3, DHValidationParameters dHValidationParameters0) {
    }

    public DHParameters(BigInteger bigInteger0, BigInteger bigInteger1, BigInteger bigInteger2, BigInteger bigInteger3, DHValidationParameters dHValidationParameters0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static int getDefaultMParam(int v) {
    }

    public BigInteger getG() {
    }

    public BigInteger getJ() {
    }

    public int getL() {
    }

    public int getM() {
    }

    public BigInteger getP() {
    }

    public BigInteger getQ() {
    }

    public DHValidationParameters getValidationParameters() {
    }

    @Override
    public int hashCode() {
    }
}

