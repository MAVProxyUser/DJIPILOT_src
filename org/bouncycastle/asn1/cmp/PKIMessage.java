package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERTaggedObject;

public class PKIMessage extends ASN1Object {
    private PKIBody body;
    private ASN1Sequence extraCerts;
    private PKIHeader header;
    private DERBitString protection;

    private PKIMessage(ASN1Sequence aSN1Sequence0) {
    }

    public PKIMessage(PKIHeader pKIHeader0, PKIBody pKIBody0) {
    }

    public PKIMessage(PKIHeader pKIHeader0, PKIBody pKIBody0, DERBitString dERBitString0) {
    }

    public PKIMessage(PKIHeader pKIHeader0, PKIBody pKIBody0, DERBitString dERBitString0, CMPCertificate[] arr_cMPCertificate) {
        this.header = pKIHeader0;
        this.body = pKIBody0;
        this.protection = dERBitString0;
        if(arr_cMPCertificate != null) {
            ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
            for(int v = 0; v < arr_cMPCertificate.length; ++v) {
                aSN1EncodableVector0.add(arr_cMPCertificate[v]);
            }
            this.extraCerts = new DERSequence(aSN1EncodableVector0);
        }
    }

    private void addOptional(ASN1EncodableVector aSN1EncodableVector0, int v, ASN1Encodable aSN1Encodable0) {
        if(aSN1Encodable0 != null) {
            aSN1EncodableVector0.add(new DERTaggedObject(true, v, aSN1Encodable0));
        }
    }

    public PKIBody getBody() {
        return this.body;
    }

    public CMPCertificate[] getExtraCerts() {
        ASN1Sequence aSN1Sequence0 = this.extraCerts;
        if(aSN1Sequence0 == null) {
            return null;
        }
        CMPCertificate[] arr_cMPCertificate = new CMPCertificate[aSN1Sequence0.size()];
        for(int v = 0; v < arr_cMPCertificate.length; ++v) {
            arr_cMPCertificate[v] = CMPCertificate.getInstance(this.extraCerts.getObjectAt(v));
        }
        return arr_cMPCertificate;
    }

    public PKIHeader getHeader() {
    }

    public static PKIMessage getInstance(Object object0) {
    }

    public DERBitString getProtection() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

