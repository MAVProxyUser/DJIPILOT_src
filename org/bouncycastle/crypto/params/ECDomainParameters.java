package org.bouncycastle.crypto.params;

import java.math.BigInteger;
import org.bouncycastle.math.ec.ECConstants;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;

public class ECDomainParameters implements ECConstants {
    private ECPoint G;
    private ECCurve curve;
    private BigInteger h;
    private BigInteger n;
    private byte[] seed;

    public ECDomainParameters(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    public ECDomainParameters(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public ECDomainParameters(ECCurve eCCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public ECCurve getCurve() {
    }

    public ECPoint getG() {
    }

    public BigInteger getH() {
        return this.h;
    }

    public BigInteger getN() {
    }

    public byte[] getSeed() {
    }

    @Override
    public int hashCode() {
    }
}

