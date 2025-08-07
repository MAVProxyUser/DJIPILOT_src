package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.asn1.x509.GeneralName;

public class DVCSErrorNotice extends ASN1Object {
    private GeneralName transactionIdentifier;
    private PKIStatusInfo transactionStatus;

    private DVCSErrorNotice(ASN1Sequence aSN1Sequence0) {
    }

    public DVCSErrorNotice(PKIStatusInfo pKIStatusInfo0) {
    }

    public DVCSErrorNotice(PKIStatusInfo pKIStatusInfo0, GeneralName generalName0) {
    }

    public static DVCSErrorNotice getInstance(Object object0) {
    }

    public static DVCSErrorNotice getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public GeneralName getTransactionIdentifier() {
    }

    public PKIStatusInfo getTransactionStatus() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

