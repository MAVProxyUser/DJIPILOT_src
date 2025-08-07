package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.field.FiniteField;

public class ECNamedCurveSpec extends ECParameterSpec {
    private String name;

    public ECNamedCurveSpec(String s, EllipticCurve ellipticCurve0, ECPoint eCPoint0, BigInteger bigInteger0) {
        super(ellipticCurve0, eCPoint0, bigInteger0, 1);
        this.name = s;
    }

    public ECNamedCurveSpec(String s, EllipticCurve ellipticCurve0, ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public ECNamedCurveSpec(String s, ECCurve eCCurve0, org.bouncycastle.math.ec.ECPoint eCPoint0, BigInteger bigInteger0) {
    }

    public ECNamedCurveSpec(String s, ECCurve eCCurve0, org.bouncycastle.math.ec.ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1) {
    }

    public ECNamedCurveSpec(String s, ECCurve eCCurve0, org.bouncycastle.math.ec.ECPoint eCPoint0, BigInteger bigInteger0, BigInteger bigInteger1, byte[] arr_b) {
    }

    private static EllipticCurve convertCurve(ECCurve eCCurve0, byte[] arr_b) {
    }

    private static ECField convertField(FiniteField finiteField0) {
    }

    private static ECPoint convertPoint(org.bouncycastle.math.ec.ECPoint eCPoint0) {
    }

    public String getName() {
        return this.name;
    }
}

