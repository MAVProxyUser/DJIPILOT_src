package org.bouncycastle.asn1.x9;

import java.util.Enumeration;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.anssi.ANSSINamedCurves;
import org.bouncycastle.asn1.nist.NISTNamedCurves;
import org.bouncycastle.asn1.sec.SECNamedCurves;
import org.bouncycastle.asn1.teletrust.TeleTrusTNamedCurves;

public class ECNamedCurveTable {
    private static void addEnumeration(Vector vector0, Enumeration enumeration0) {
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
        ASN1ObjectIdentifier aSN1ObjectIdentifier0 = X962NamedCurves.getOID(s);
        if(aSN1ObjectIdentifier0 == null) {
            aSN1ObjectIdentifier0 = SECNamedCurves.getOID(s);
        }
        if(aSN1ObjectIdentifier0 == null) {
            aSN1ObjectIdentifier0 = NISTNamedCurves.getOID(s);
        }
        if(aSN1ObjectIdentifier0 == null) {
            aSN1ObjectIdentifier0 = TeleTrusTNamedCurves.getOID(s);
        }
        return aSN1ObjectIdentifier0 == null ? ANSSINamedCurves.getOID(s) : aSN1ObjectIdentifier0;
    }
}

