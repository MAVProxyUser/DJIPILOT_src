package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;

public class DVCSResponse extends ASN1Object implements ASN1Choice {
    private DVCSCertInfo dvCertInfo;
    private DVCSErrorNotice dvErrorNote;

    public DVCSResponse(DVCSCertInfo dVCSCertInfo0) {
        this.dvCertInfo = dVCSCertInfo0;
    }

    public DVCSResponse(DVCSErrorNotice dVCSErrorNotice0) {
    }

    public DVCSCertInfo getCertInfo() {
    }

    public DVCSErrorNotice getErrorNotice() {
    }

    public static DVCSResponse getInstance(Object object0) {
    }

    public static DVCSResponse getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

