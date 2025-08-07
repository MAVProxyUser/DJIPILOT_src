package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class AccessDescription extends ASN1Object {
    GeneralName accessLocation;
    ASN1ObjectIdentifier accessMethod;
    public static final ASN1ObjectIdentifier id_ad_caIssuers;
    public static final ASN1ObjectIdentifier id_ad_ocsp;

    static {
    }

    public AccessDescription(ASN1ObjectIdentifier aSN1ObjectIdentifier0, GeneralName generalName0) {
    }

    private AccessDescription(ASN1Sequence aSN1Sequence0) {
    }

    public GeneralName getAccessLocation() {
    }

    public ASN1ObjectIdentifier getAccessMethod() {
        return this.accessMethod;
    }

    public static AccessDescription getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

