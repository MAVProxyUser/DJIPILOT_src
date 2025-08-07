package org.bouncycastle.asn1.esf;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.DisplayText;
import org.bouncycastle.asn1.x509.NoticeReference;

public class SPUserNotice extends ASN1Object {
    private DisplayText explicitText;
    private NoticeReference noticeRef;

    private SPUserNotice(ASN1Sequence aSN1Sequence0) {
    }

    public SPUserNotice(NoticeReference noticeReference0, DisplayText displayText0) {
    }

    public DisplayText getExplicitText() {
    }

    public static SPUserNotice getInstance(Object object0) {
    }

    public NoticeReference getNoticeRef() {
        return this.noticeRef;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

