package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class CertRepMessage extends ASN1Object {
    private ASN1Sequence caPubs;
    private ASN1Sequence response;

    private CertRepMessage(ASN1Sequence aSN1Sequence0) {
    }

    public CertRepMessage(CMPCertificate[] arr_cMPCertificate, CertResponse[] arr_certResponse) {
    }

    public CMPCertificate[] getCaPubs() {
    }

    public static CertRepMessage getInstance(Object object0) {
    }

    public CertResponse[] getResponse() {
        CertResponse[] arr_certResponse = new CertResponse[this.response.size()];
        for(int v = 0; v != arr_certResponse.length; ++v) {
            arr_certResponse[v] = CertResponse.getInstance(this.response.getObjectAt(v));
        }
        return arr_certResponse;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

