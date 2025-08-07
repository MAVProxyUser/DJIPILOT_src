package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CrlOcspRef extends ASN1Object {
    private CrlListID crlids;
    private OcspListID ocspids;
    private OtherRevRefs otherRev;

    private CrlOcspRef(ASN1Sequence aSN1Sequence0) {
    }

    public CrlOcspRef(CrlListID crlListID0, OcspListID ocspListID0, OtherRevRefs otherRevRefs0) {
    }

    public CrlListID getCrlids() {
    }

    public static CrlOcspRef getInstance(Object object0) {
    }

    public OcspListID getOcspids() {
    }

    public OtherRevRefs getOtherRev() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

