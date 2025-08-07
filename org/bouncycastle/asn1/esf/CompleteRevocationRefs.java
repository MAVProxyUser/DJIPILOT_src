package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CompleteRevocationRefs extends ASN1Object {
    private ASN1Sequence crlOcspRefs;

    private CompleteRevocationRefs(ASN1Sequence aSN1Sequence0) {
    }

    public CompleteRevocationRefs(CrlOcspRef[] arr_crlOcspRef) {
    }

    public CrlOcspRef[] getCrlOcspRefs() {
        CrlOcspRef[] arr_crlOcspRef = new CrlOcspRef[this.crlOcspRefs.size()];
        for(int v = 0; v < arr_crlOcspRef.length; ++v) {
            arr_crlOcspRef[v] = CrlOcspRef.getInstance(this.crlOcspRefs.getObjectAt(v));
        }
        return arr_crlOcspRef;
    }

    public static CompleteRevocationRefs getInstance(Object object0) {
        if((object0 instanceof CompleteRevocationRefs)) {
            return (CompleteRevocationRefs)object0;
        }
        return object0 == null ? null : new CompleteRevocationRefs(ASN1Sequence.getInstance(object0));
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

