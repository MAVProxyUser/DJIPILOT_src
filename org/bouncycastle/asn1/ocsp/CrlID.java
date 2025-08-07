package org.bouncycastle.asn1.ocsp;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class CrlID extends ASN1Object {
    private ASN1Integer crlNum;
    private ASN1GeneralizedTime crlTime;
    private DERIA5String crlUrl;

    private CrlID(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Integer getCrlNum() {
    }

    public ASN1GeneralizedTime getCrlTime() {
        return this.crlTime;
    }

    public DERIA5String getCrlUrl() {
    }

    public static CrlID getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        DERIA5String dERIA5String0 = this.crlUrl;
        if(dERIA5String0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 0, dERIA5String0));
        }
        ASN1Integer aSN1Integer0 = this.crlNum;
        if(aSN1Integer0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 1, aSN1Integer0));
        }
        ASN1GeneralizedTime aSN1GeneralizedTime0 = this.crlTime;
        if(aSN1GeneralizedTime0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, 2, aSN1GeneralizedTime0));
        }
        return new DERSequence(aSN1EncodableVector0);
    }
}

