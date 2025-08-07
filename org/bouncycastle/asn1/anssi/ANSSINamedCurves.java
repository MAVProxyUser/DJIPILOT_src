package org.bouncycastle.asn1.anssi;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECParametersHolder;
import org.bouncycastle.math.ec.ECCurve;

public class ANSSINamedCurves {
    static X9ECParametersHolder FRP256v1;
    static final Hashtable curves;
    static final Hashtable names;
    static final Hashtable objIds;

    static {
    }

    static BigInteger access$000(String s) {
    }

    static ECCurve access$100(ECCurve eCCurve0) {
    }

    private static ECCurve configureCurve(ECCurve eCCurve0) {
        return eCCurve0;
    }

    static void defineCurve(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, X9ECParametersHolder x9ECParametersHolder0) {
    }

    private static BigInteger fromHex(String s) {
    }

    public static X9ECParameters getByName(String s) {
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static Enumeration getNames() {
    }

    public static ASN1ObjectIdentifier getOID(String s) {
    }

    final class org.bouncycastle.asn1.anssi.ANSSINamedCurves.1 extends X9ECParametersHolder {
        @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
        public X9ECParameters createParameters() {
        }
    }

}

