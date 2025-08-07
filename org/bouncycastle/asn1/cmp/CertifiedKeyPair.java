package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.crmf.EncryptedValue;
import org.bouncycastle.asn1.crmf.PKIPublicationInfo;

public class CertifiedKeyPair extends ASN1Object {
    private CertOrEncCert certOrEncCert;
    private EncryptedValue privateKey;
    private PKIPublicationInfo publicationInfo;

    private CertifiedKeyPair(ASN1Sequence aSN1Sequence0) {
    }

    public CertifiedKeyPair(CertOrEncCert certOrEncCert0) {
    }

    public CertifiedKeyPair(CertOrEncCert certOrEncCert0, EncryptedValue encryptedValue0, PKIPublicationInfo pKIPublicationInfo0) {
    }

    public CertOrEncCert getCertOrEncCert() {
    }

    public static CertifiedKeyPair getInstance(Object object0) {
    }

    public EncryptedValue getPrivateKey() {
    }

    public PKIPublicationInfo getPublicationInfo() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

