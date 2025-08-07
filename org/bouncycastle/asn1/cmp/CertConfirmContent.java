package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CertConfirmContent extends ASN1Object {
    private ASN1Sequence content;

    private CertConfirmContent(ASN1Sequence aSN1Sequence0) {
        this.content = aSN1Sequence0;
    }

    public static CertConfirmContent getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    public CertStatus[] toCertStatusArray() {
        CertStatus[] arr_certStatus = new CertStatus[this.content.size()];
        for(int v = 0; v != arr_certStatus.length; ++v) {
            arr_certStatus[v] = CertStatus.getInstance(this.content.getObjectAt(v));
        }
        return arr_certStatus;
    }
}

