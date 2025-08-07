package org.bouncycastle.asn1.cryptopro;

import java.util.Enumeration;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.params.ECDomainParameters;

public class ECGOST3410NamedCurves {
    static final Hashtable names;
    static final Hashtable objIds;
    static final Hashtable params;

    static {
    }

    public static ECDomainParameters getByName(String s) {
    }

    public static ECDomainParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public static Enumeration getNames() {
    }

    public static ASN1ObjectIdentifier getOID(String s) {
        return (ASN1ObjectIdentifier)ECGOST3410NamedCurves.objIds.get(s);
    }
}

