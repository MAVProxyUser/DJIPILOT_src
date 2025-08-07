package org.bouncycastle.asn1.x509;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class UserNotice extends ASN1Object {
    private final DisplayText explicitText;
    private final NoticeReference noticeRef;

    private UserNotice(ASN1Sequence aSN1Sequence0) {
    }

    public UserNotice(NoticeReference noticeReference0, String s) {
    }

    public UserNotice(NoticeReference noticeReference0, DisplayText displayText0) {
    }

    public DisplayText getExplicitText() {
    }

    public static UserNotice getInstance(Object object0) {
        if((object0 instanceof UserNotice)) {
            return (UserNotice)object0;
        }
        return object0 == null ? null : new UserNotice(ASN1Sequence.getInstance(object0));
    }

    public NoticeReference getNoticeRef() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

