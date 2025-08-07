package org.bouncycastle.asn1.cms;

import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1Set;

public class EncryptedData extends ASN1Object {
    private EncryptedContentInfo encryptedContentInfo;
    private ASN1Set unprotectedAttrs;
    private ASN1Integer version;

    private EncryptedData(ASN1Sequence aSN1Sequence0) {
    }

    public EncryptedData(EncryptedContentInfo encryptedContentInfo0) {
    }

    public EncryptedData(EncryptedContentInfo encryptedContentInfo0, ASN1Set aSN1Set0) {
        this.version = new ASN1Integer((aSN1Set0 == null ? 0L : 2L));
        this.encryptedContentInfo = encryptedContentInfo0;
        this.unprotectedAttrs = aSN1Set0;
    }

    public EncryptedContentInfo getEncryptedContentInfo() {
    }

    public static EncryptedData getInstance(Object object0) {
    }

    public ASN1Set getUnprotectedAttrs() {
        return this.unprotectedAttrs;
    }

    public ASN1Integer getVersion() {
        return this.version;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

