package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class GCMParameters extends ASN1Object {
    private int icvLen;
    private byte[] nonce;

    private GCMParameters(ASN1Sequence aSN1Sequence0) {
        this.nonce = ASN1OctetString.getInstance(aSN1Sequence0.getObjectAt(0)).getOctets();
        this.icvLen = aSN1Sequence0.size() == 2 ? ASN1Integer.getInstance(aSN1Sequence0.getObjectAt(1)).getValue().intValue() : 12;
    }

    public GCMParameters(byte[] arr_b, int v) {
    }

    public int getIcvLen() {
    }

    public static GCMParameters getInstance(Object object0) {
    }

    public byte[] getNonce() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

