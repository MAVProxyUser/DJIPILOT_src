package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.crmf.EncryptedValue;

public class CertOrEncCert extends ASN1Object implements ASN1Choice {
    private CMPCertificate certificate;
    private EncryptedValue encryptedCert;

    private CertOrEncCert(ASN1TaggedObject aSN1TaggedObject0) {
        switch(aSN1TaggedObject0.getTagNo()) {
            case 0: {
                this.certificate = CMPCertificate.getInstance(aSN1TaggedObject0.getObject());
                return;
            }
            case 1: {
                this.encryptedCert = EncryptedValue.getInstance(aSN1TaggedObject0.getObject());
                return;
            }
            default: {
                throw new IllegalArgumentException("unknown tag: " + aSN1TaggedObject0.getTagNo());
            }
        }
    }

    public CertOrEncCert(CMPCertificate cMPCertificate0) {
    }

    public CertOrEncCert(EncryptedValue encryptedValue0) {
    }

    public CMPCertificate getCertificate() {
    }

    public EncryptedValue getEncryptedCert() {
    }

    public static CertOrEncCert getInstance(Object object0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

