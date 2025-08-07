package org.bouncycastle.asn1.nist;

import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.x9.X9ECParameters;

public class NISTNamedCurves {
    static final Hashtable names;
    static final Hashtable objIds;

    static {
    }

    static void defineCurve(String s, ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        NISTNamedCurves.objIds.put(s, aSN1ObjectIdentifier0);
        NISTNamedCurves.names.put(aSN1ObjectIdentifier0, s);
    }

    public static X9ECParameters getByName(String s) {
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        return SECNamedCurves.getByOID(aSN1ObjectIdentifier0);
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static Enumeration getNames() {
    }

    public static ASN1ObjectIdentifier getOID(String s) {
    }
}

