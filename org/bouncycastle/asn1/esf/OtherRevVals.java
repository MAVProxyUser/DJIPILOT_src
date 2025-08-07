package org.bouncycastle.asn1.esf;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class OtherRevVals extends ASN1Object {
    private ASN1ObjectIdentifier otherRevValType;
    private ASN1Encodable otherRevVals;

    public OtherRevVals(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private OtherRevVals(ASN1Sequence aSN1Sequence0) {
        if(aSN1Sequence0.size() == 2) {
            this.otherRevValType = (ASN1ObjectIdentifier)aSN1Sequence0.getObjectAt(0);
            try {
                this.otherRevVals = ASN1Primitive.fromByteArray(aSN1Sequence0.getObjectAt(1).toASN1Primitive().getEncoded("DER"));
                return;
            }
            catch(IOException unused_ex) {
                throw new IllegalStateException();
            }
        }
        throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence0.size());
    }

    public static OtherRevVals getInstance(Object object0) {
    }

    public ASN1ObjectIdentifier getOtherRevValType() {
    }

    public ASN1Encodable getOtherRevVals() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

