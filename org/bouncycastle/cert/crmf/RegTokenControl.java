package org.bouncycastle.cert.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERUTF8String;

public class RegTokenControl implements Control {
    private final DERUTF8String token;
    private static final ASN1ObjectIdentifier type;

    static {
    }

    public RegTokenControl(String s) {
    }

    public RegTokenControl(DERUTF8String dERUTF8String0) {
    }

    @Override  // org.bouncycastle.cert.crmf.Control
    public ASN1ObjectIdentifier getType() {
    }

    @Override  // org.bouncycastle.cert.crmf.Control
    public ASN1Encodable getValue() {
    }
}

