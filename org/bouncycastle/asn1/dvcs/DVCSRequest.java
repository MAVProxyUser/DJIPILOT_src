package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.GeneralName;

public class DVCSRequest extends ASN1Object {
    private Data data;
    private DVCSRequestInformation requestInformation;
    private GeneralName transactionIdentifier;

    private DVCSRequest(ASN1Sequence aSN1Sequence0) {
        this.requestInformation = DVCSRequestInformation.getInstance(aSN1Sequence0.getObjectAt(0));
        this.data = Data.getInstance(aSN1Sequence0.getObjectAt(1));
        if(aSN1Sequence0.size() > 2) {
            this.transactionIdentifier = GeneralName.getInstance(aSN1Sequence0.getObjectAt(2));
        }
    }

    public DVCSRequest(DVCSRequestInformation dVCSRequestInformation0, Data data0) {
    }

    public DVCSRequest(DVCSRequestInformation dVCSRequestInformation0, Data data0, GeneralName generalName0) {
    }

    public Data getData() {
    }

    public static DVCSRequest getInstance(Object object0) {
    }

    public static DVCSRequest getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public DVCSRequestInformation getRequestInformation() {
        return this.requestInformation;
    }

    public GeneralName getTransactionIdentifier() {
        return this.transactionIdentifier;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

