package org.bouncycastle.asn1.icao;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class DataGroupHash extends ASN1Object {
    ASN1OctetString dataGroupHashValue;
    ASN1Integer dataGroupNumber;

    public DataGroupHash(int v, ASN1OctetString aSN1OctetString0) {
        this.dataGroupNumber = new ASN1Integer(((long)v));
        this.dataGroupHashValue = aSN1OctetString0;
    }

    private DataGroupHash(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1OctetString getDataGroupHashValue() {
        return this.dataGroupHashValue;
    }

    public int getDataGroupNumber() {
    }

    public static DataGroupHash getInstance(Object object0) {
        if((object0 instanceof DataGroupHash)) {
            return (DataGroupHash)object0;
        }
        return object0 == null ? null : new DataGroupHash(ASN1Sequence.getInstance(object0));
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

