package org.bouncycastle.asn1.gm;

import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x9.X9ECParameters;
import org.bouncycastle.asn1.x9.X9ECParametersHolder;
import org.bouncycastle.math.ec.ECCurve;

public class GMNamedCurves {
    static final Hashtable curves;
    static final Hashtable names;
    static final Hashtable objIds;
    static X9ECParametersHolder sm2p256v1;
    static X9ECParametersHolder wapip192v1;

    static {
        GMNamedCurves.sm2p256v1 = new X9ECParametersHolder() {
            @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
            public X9ECParameters createParameters() {
            }
        };
        GMNamedCurves.wapip192v1 = new X9ECParametersHolder() {
            {
                super();
            }

            @Override  // org.bouncycastle.asn1.x9.X9ECParametersHolder
            public X9ECParameters createParameters() {
            }
        };
        GMNamedCurves.objIds = new Hashtable();
        GMNamedCurves.curves = new Hashtable();
        GMNamedCurves.names = new Hashtable();
        GMNamedCurves.defineCurve("wapip192v1", GMObjectIdentifiers.wapip192v1, GMNamedCurves.wapip192v1);
        GMNamedCurves.defineCurve("sm2p256v1", GMObjectIdentifiers.sm2p256v1, GMNamedCurves.sm2p256v1);
    }

    static BigInteger access$000(String s) {
    }

    static ECCurve access$100(ECCurve eCCurve0) {
    }

    private static ECCurve configureCurve(ECCurve eCCurve0) {
    }

    static void defineCurve(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0, X9ECParametersHolder x9ECParametersHolder0) {
    }

    private static BigInteger fromHex(String s) {
    }

    public static X9ECParameters getByName(String s) {
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = GMNamedCurves.getOID(s);
        return aSN1ObjectIdentifier0 == null ? null : GMNamedCurves.getByOID(aSN1ObjectIdentifier0);
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        X9ECParametersHolder x9ECParametersHolder0 = (X9ECParametersHolder)GMNamedCurves.curves.get(aSN1ObjectIdentifier0);
        return x9ECParametersHolder0 == null ? null : x9ECParametersHolder0.getParameters();
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static Enumeration getNames() {
    }

    public static ASN1ObjectIdentifier getOID(String s) {
    }
}

