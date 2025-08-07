package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class ResponseBytes extends ASN1Object {
    ASN1OctetString response;
    ASN1ObjectIdentifier responseType;

    public ResponseBytes(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1OctetString aSN1OctetString0) {
    }

    public ResponseBytes(ASN1Sequence aSN1Sequence0) {
        this.responseType = (ASN1ObjectIdentifier)aSN1Sequence0.getObjectAt(0);
        this.response = (ASN1OctetString)aSN1Sequence0.getObjectAt(1);
    }

    public static ResponseBytes getInstance(Object object0) {
    }

    public static ResponseBytes getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1OctetString getResponse() {
    }

    public ASN1ObjectIdentifier getResponseType() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

