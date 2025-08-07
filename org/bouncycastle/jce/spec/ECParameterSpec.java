package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class ECParameterSpec implements AlgorithmParameterSpec {
    private ECPoint G;
    private ECCurve curve;
    private BigInteger h;
    private BigInteger n;
    private byte[] seed;

    public ECParameterSpec(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    public ECParameterSpec(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1) {
        this.curve = eCCurve0;
        this.G = eCPoint0.normalize();
        this.n = bigInteger0;
        this.h = bigInteger1;
        this.seed = null;
    }

    public ECParameterSpec(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ECCurve getCurve() {
    }

    public ECPoint getG() {
    }

    public BigInteger getH() {
    }

    public BigInteger getN() {
    }

    public byte[] getSeed() {
    }

    @Override
    public int hashCode() {
    }
}

