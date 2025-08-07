package org.bouncycastle.asn1.x500.style;

import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x500.X500NameStyle;

public abstract class AbstractX500NameStyle implements X500NameStyle {
    @Override  // org.bouncycastle.asn1.x500.X500NameStyle
    public boolean areEqual(X500Name x500Name0, X500Name x500Name1) {
    }

    private int calcHashCode(ASN1Encodable aSN1Encodable0) {
    }

    @Override  // org.bouncycastle.asn1.x500.X500NameStyle
    public int calculateHashCode(X500Name x500Name0) {
    }

    public static Hashtable copyHashTable(Hashtable hashtable0) {
    }

    protected ASN1Encodable encodeStringValue(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    private boolean foundMatch(boolean z, RDN rDN0, RDN[] arr_rDN) {
    }

    protected boolean rdnAreEqual(RDN rDN0, RDN rDN1) {
        return IETFUtils.rDNAreEqual(rDN0, rDN1);
    }

    @Override  // org.bouncycastle.asn1.x500.X500NameStyle
    public ASN1Encodable stringToValue(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }
}

