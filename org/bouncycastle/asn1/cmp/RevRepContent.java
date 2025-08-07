package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.crmf.CertId;
import org.bouncycastle.asn1.x509.CertificateList;

public class RevRepContent extends ASN1Object {
    private ASN1Sequence crls;
    private ASN1Sequence revCerts;
    private ASN1Sequence status;

    private RevRepContent(ASN1Sequence aSN1Sequence0) {
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, ASN1Encodable aSN1Encodable0) {
    }

    public CertificateList[] getCrls() {
        ASN1Sequence aSN1Sequence0 = this.crls;
        if(aSN1Sequence0 == null) {
            return null;
        }
        CertificateList[] arr_certificateList = new CertificateList[aSN1Sequence0.size()];
        for(int v = 0; v != arr_certificateList.length; ++v) {
            arr_certificateList[v] = CertificateList.getInstance(this.crls.getObjectAt(v));
        }
        return arr_certificateList;
    }

    public static RevRepContent getInstance(Object object0) {
    }

    public CertId[] getRevCerts() {
    }

    public PKIStatusInfo[] getStatus() {
        PKIStatusInfo[] arr_pKIStatusInfo = new PKIStatusInfo[this.status.size()];
        for(int v = 0; v != arr_pKIStatusInfo.length; ++v) {
            arr_pKIStatusInfo[v] = PKIStatusInfo.getInstance(this.status.getObjectAt(v));
        }
        return arr_pKIStatusInfo;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

