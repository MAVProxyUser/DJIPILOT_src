package org.bouncycastle.jce;

import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import org.bouncycastle.math.ec.ECCurve.F2m;
import org.bouncycastle.math.ec.ECCurve.Fp;

public class ECPointUtil {
    public static ECPoint decodePoint(EllipticCurve ellipticCurve0, byte[] arr_b) {
        Fp eCCurve$Fp0;
        if((ellipticCurve0.getField() instanceof ECFieldFp)) {
            eCCurve$Fp0 = new Fp(((ECFieldFp)ellipticCurve0.getField()).getP(), ellipticCurve0.getA(), ellipticCurve0.getB());
        }
        else {
            int[] arr_v = ((ECFieldF2m)ellipticCurve0.getField()).getMidTermsOfReductionPolynomial();
            eCCurve$Fp0 = arr_v.length == 3 ? new F2m(((ECFieldF2m)ellipticCurve0.getField()).getM(), arr_v[2], arr_v[1], arr_v[0], ellipticCurve0.getA(), ellipticCurve0.getB()) : new F2m(((ECFieldF2m)ellipticCurve0.getField()).getM(), arr_v[0], ellipticCurve0.getA(), ellipticCurve0.getB());
        }
        org.bouncycastle.math.ec.ECPoint eCPoint0 = eCCurve$Fp0.decodePoint(arr_b);
        return new ECPoint(eCPoint0.getAffineXCoord().toBigInteger(), eCPoint0.getAffineYCoord().toBigInteger());
    }
}

