package org.bouncycastle.asn1.cmc;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class OtherStatusInfo extends ASN1Object implements ASN1Choice {
    private final ExtendedFailInfo extendedFailInfo;
    private final CMCFailInfo failInfo;
    private final PendInfo pendInfo;

    OtherStatusInfo(CMCFailInfo cMCFailInfo0) {
    }

    private OtherStatusInfo(CMCFailInfo cMCFailInfo0, PendInfo pendInfo0, ExtendedFailInfo extendedFailInfo0) {
    }

    OtherStatusInfo(ExtendedFailInfo extendedFailInfo0) {
    }

    OtherStatusInfo(PendInfo pendInfo0) {
    }

    public static OtherStatusInfo getInstance(Object object0) {
    }

    public boolean isExtendedFailInfo() {
    }

    public boolean isFailInfo() {
    }

    public boolean isPendingInfo() {
        return this.pendInfo != null;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

