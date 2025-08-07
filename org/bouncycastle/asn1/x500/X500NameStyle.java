package org.bouncycastle.asn1.x500;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public interface X500NameStyle {
    boolean areEqual(X500Name arg1, X500Name arg2);

    ASN1ObjectIdentifier attrNameToOID(String arg1);

    int calculateHashCode(X500Name arg1);

    RDN[] fromString(String arg1);

    String[] oidToAttrNames(ASN1ObjectIdentifier arg1);

    String oidToDisplayName(ASN1ObjectIdentifier arg1);

    ASN1Encodable stringToValue(ASN1ObjectIdentifier arg1, String arg2);

    String toString(X500Name arg1);
}

