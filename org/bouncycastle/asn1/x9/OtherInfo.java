package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class OtherInfo extends ASN1Object {
    private KeySpecificInfo keyInfo;
    private ASN1OctetString partyAInfo;
    private ASN1OctetString suppPubInfo;

    private OtherInfo(ASN1Sequence aSN1Sequence0) {
    }

    public OtherInfo(KeySpecificInfo keySpecificInfo0, ASN1OctetString aSN1OctetString0, ASN1OctetString aSN1OctetString1) {
    }

    public static OtherInfo getInstance(Object object0) {
    }

    public KeySpecificInfo getKeyInfo() {
    }

    public ASN1OctetString getPartyAInfo() {
        return this.partyAInfo;
    }

    public ASN1OctetString getSuppPubInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

