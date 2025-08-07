package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERSequence;

public class CrlListID extends ASN1Object {
    private ASN1Sequence crls;

    private CrlListID(ASN1Sequence aSN1Sequence0) {
    }

    public CrlListID(CrlValidatedID[] arr_crlValidatedID) {
        this.crls = new DERSequence(arr_crlValidatedID);
    }

    public CrlValidatedID[] getCrls() {
        CrlValidatedID[] arr_crlValidatedID = new CrlValidatedID[this.crls.size()];
        for(int v = 0; v < arr_crlValidatedID.length; ++v) {
            arr_crlValidatedID[v] = CrlValidatedID.getInstance(this.crls.getObjectAt(v));
        }
        return arr_crlValidatedID;
    }

    public static CrlListID getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

