package org.bouncycastle.asn1.x509;

import java.util.Vector;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class NoticeReference extends ASN1Object {
    private ASN1Sequence noticeNumbers;
    private DisplayText organization;

    public NoticeReference(String s, Vector vector0) {
    }

    public NoticeReference(String s, ASN1EncodableVector aSN1EncodableVector0) {
    }

    private NoticeReference(ASN1Sequence aSN1Sequence0) {
    }

    public NoticeReference(DisplayText displayText0, ASN1EncodableVector aSN1EncodableVector0) {
    }

    private static ASN1EncodableVector convertVector(Vector vector0) {
    }

    public static NoticeReference getInstance(Object object0) {
    }

    public ASN1Integer[] getNoticeNumbers() {
    }

    public DisplayText getOrganization() {
        return this.organization;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

