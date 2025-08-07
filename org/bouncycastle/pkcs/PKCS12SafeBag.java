package org.bouncycastle.pkcs;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.Attribute;
import org.bouncycastle.asn1.pkcs.SafeBag;

public class PKCS12SafeBag {
    public static final ASN1ObjectIdentifier friendlyNameAttribute;
    public static final ASN1ObjectIdentifier localKeyIdAttribute;
    private SafeBag safeBag;

    static {
    }

    public PKCS12SafeBag(SafeBag safeBag0) {
    }

    public Attribute[] getAttributes() {
    }

    public Object getBagValue() {
    }

    public ASN1ObjectIdentifier getType() {
    }

    public SafeBag toASN1Structure() {
    }
}

