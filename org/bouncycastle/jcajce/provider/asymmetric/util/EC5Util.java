package org.bouncycastle.jcajce.provider.asymmetric.util;

import java.security.spec.ECField;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;
import java.util.Map;
import org.bouncycastle.asn1.x9.X962Parameters;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.crypto.params.ECDomainParameters;
import org.bouncycastle.jcajce.provider.config.ProviderConfiguration;
import org.bouncycastle.math.ec.ECCurve;
import org.bouncycastle.math.ec.ECPoint;
import org.bouncycastle.math.field.FiniteField;

public class EC5Util {
    private static Map customCurves;

    static {
    }

    public static EllipticCurve convertCurve(ECCurve eCCurve0, byte[] arr_b) {
        return new EllipticCurve(EC5Util.convertField(eCCurve0.getField()), eCCurve0.getA().toBigInteger(), eCCurve0.getB().toBigInteger(), null);
    }

    public static ECCurve convertCurve(EllipticCurve ellipticCurve0) {
    }

    public static ECField convertField(FiniteField finiteField0) {
    }

    public static ECPoint convertPoint(ECParameterSpec eCParameterSpec0, java.security.spec.ECPoint eCPoint0, boolean z) {
    }

    public static ECPoint convertPoint(ECCurve eCCurve0, java.security.spec.ECPoint eCPoint0, boolean z) {
        return eCCurve0.createPoint(eCPoint0.getAffineX(), eCPoint0.getAffineY());
    }

    public static ECParameterSpec convertSpec(EllipticCurve ellipticCurve0, org.bouncycastle.jce.spec.ECParameterSpec eCParameterSpec0) {
    }

    public static org.bouncycastle.jce.spec.ECParameterSpec convertSpec(ECParameterSpec eCParameterSpec0, boolean z) {
    }

    public static ECParameterSpec convertToSpec(X962Parameters x962Parameters0, ECCurve eCCurve0) {
    }

    public static ECParameterSpec convertToSpec(X9ECParameters x9ECParameters0) {
        java.security.spec.ECPoint eCPoint0 = new java.security.spec.ECPoint(x9ECParameters0.getG().getAffineXCoord().toBigInteger(), x9ECParameters0.getG().getAffineYCoord().toBigInteger());
        return new ECParameterSpec(EC5Util.convertCurve(x9ECParameters0.getCurve(), null), eCPoint0, x9ECParameters0.getN(), x9ECParameters0.getH().intValue());
    }

    public static ECCurve getCurve(ProviderConfiguration providerConfiguration0, X962Parameters x962Parameters0) {
    }

    public static ECDomainParameters getDomainParameters(ProviderConfiguration providerConfiguration0, ECParameterSpec eCParameterSpec0) {
    }
}

