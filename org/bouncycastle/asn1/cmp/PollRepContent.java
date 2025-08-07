package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class PollRepContent extends ASN1Object {
    private ASN1Integer[] certReqId;
    private ASN1Integer[] checkAfter;
    private PKIFreeText[] reason;

    public PollRepContent(ASN1Integer aSN1Integer0, ASN1Integer aSN1Integer1) {
    }

    public PollRepContent(ASN1Integer aSN1Integer0, ASN1Integer aSN1Integer1, PKIFreeText pKIFreeText0) {
    }

    private PollRepContent(ASN1Sequence aSN1Sequence0) {
    }

    public ASN1Integer getCertReqId(int v) {
    }

    public ASN1Integer getCheckAfter(int v) {
    }

    public static PollRepContent getInstance(Object object0) {
    }

    public PKIFreeText getReason(int v) {
    }

    public int size() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

