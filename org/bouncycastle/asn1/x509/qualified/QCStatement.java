package org.bouncycastle.asn1.x509.qualified;

import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;

public class QCStatement extends ASN1Object implements ETSIQCObjectIdentifiers, RFC3739QCObjectIdentifiers {
    ASN1ObjectIdentifier qcStatementId;
    ASN1Encodable qcStatementInfo;

    public QCStatement(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        this.qcStatementId = aSN1ObjectIdentifier0;
        this.qcStatementInfo = null;
    }

    public QCStatement(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ASN1Encodable aSN1Encodable0) {
    }

    private QCStatement(ASN1Sequence aSN1Sequence0) {
    }

    public static QCStatement getInstance(Object object0) {
        if((object0 instanceof QCStatement)) {
            return (QCStatement)object0;
        }
        return object0 == null ? null : new QCStatement(ASN1Sequence.getInstance(object0));
    }

    public ASN1ObjectIdentifier getStatementId() {
    }

    public ASN1Encodable getStatementInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

