package org.bouncycastle.asn1.icao;

import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.x509.Certificate;

public class CscaMasterList extends ASN1Object {
    private Certificate[] certList;
    private ASN1Integer version;

    private CscaMasterList(ASN1Sequence aSN1Sequence0) {
    }

    public CscaMasterList(Certificate[] arr_certificate) {
    }

    private Certificate[] copyCertList(Certificate[] arr_certificate) {
    }

    public Certificate[] getCertStructs() {
    }

    public static CscaMasterList getInstance(Object object0) {
        if((object0 instanceof CscaMasterList)) {
            return (CscaMasterList)object0;
        }
        return object0 == null ? null : new CscaMasterList(ASN1Sequence.getInstance(object0));
    }

    public int getVersion() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        aSN1EncodableVector0.add(this.version);
        ASN1EncodableVector aSN1EncodableVector1 = new ASN1EncodableVector();
        for(int v = 0; true; ++v) {
            Certificate[] arr_certificate = this.certList;
            if(v >= arr_certificate.length) {
                break;
            }
            aSN1EncodableVector1.add(arr_certificate[v]);
        }
        aSN1EncodableVector0.add(new DERSet(aSN1EncodableVector1));
        return new DERSequence(aSN1EncodableVector0);
    }
}

