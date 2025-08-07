package org.bouncycastle.asn1.est;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;

public class CsrAttrs extends ASN1Object {
    private final AttrOrOID[] attrOrOIDs;

    private CsrAttrs(ASN1Sequence aSN1Sequence0) {
    }

    public CsrAttrs(AttrOrOID attrOrOID0) {
    }

    public CsrAttrs(AttrOrOID[] arr_attrOrOID) {
        this.attrOrOIDs = Utils.clone(arr_attrOrOID);
    }

    public AttrOrOID[] getAttrOrOIDs() {
    }

    public static CsrAttrs getInstance(Object object0) {
        if((object0 instanceof CsrAttrs)) {
            return (CsrAttrs)object0;
        }
        return object0 == null ? null : new CsrAttrs(ASN1Sequence.getInstance(object0));
    }

    public static CsrAttrs getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public int size() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return new DERSequence(this.attrOrOIDs);
    }
}

