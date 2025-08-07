package org.bouncycastle.asn1.dvcs;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.DigestInfo;

public class Data extends ASN1Object implements ASN1Choice {
    private ASN1Sequence certs;
    private ASN1OctetString message;
    private DigestInfo messageImprint;

    public Data(ASN1OctetString aSN1OctetString0) {
    }

    private Data(ASN1Sequence aSN1Sequence0) {
    }

    public Data(TargetEtcChain targetEtcChain0) {
    }

    public Data(DigestInfo digestInfo0) {
    }

    public Data(byte[] arr_b) {
    }

    public Data(TargetEtcChain[] arr_targetEtcChain) {
    }

    public TargetEtcChain[] getCerts() {
    }

    public static Data getInstance(Object object0) {
        if((object0 instanceof Data)) {
            return (Data)object0;
        }
        if((object0 instanceof ASN1OctetString)) {
            return new Data(((ASN1OctetString)object0));
        }
        if((object0 instanceof ASN1Sequence)) {
            return new Data(DigestInfo.getInstance(object0));
        }
        if((object0 instanceof ASN1TaggedObject)) {
            return new Data(ASN1Sequence.getInstance(((ASN1TaggedObject)object0), false));
        }
        throw new IllegalArgumentException("Unknown object submitted to getInstance: " + object0.getClass().getName());
    }

    public static Data getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1OctetString getMessage() {
        return this.message;
    }

    public DigestInfo getMessageImprint() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }

    @Override
    public String toString() {
    }
}

