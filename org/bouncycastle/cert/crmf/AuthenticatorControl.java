package org.bouncycastle.cert.crmf;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERUTF8String;

public class AuthenticatorControl implements Control {
    private final DERUTF8String token;
    private static final ASN1ObjectIdentifier type;

    static {
    }

    public AuthenticatorControl(String s) {
        this.token = new DERUTF8String(s);
    }

    public AuthenticatorControl(DERUTF8String dERUTF8String0) {
    }

    @Override  // org.bouncycastle.cert.crmf.Control
    public ASN1ObjectIdentifier getType() {
        return AuthenticatorControl.type;
    }

    @Override  // org.bouncycastle.cert.crmf.Control
    public ASN1Encodable getValue() {
        return this.token;
    }
}

