package org.bouncycastle.asn1.cmp;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.x509.AttributeCertificate;
import org.bouncycastle.asn1.x509.Certificate;

public class CMPCertificate extends ASN1Object implements ASN1Choice {
    private ASN1Object otherCert;
    private int otherTagValue;
    private Certificate x509v3PKCert;

    public CMPCertificate(int v, ASN1Object aSN1Object0) {
    }

    public CMPCertificate(AttributeCertificate attributeCertificate0) {
    }

    public CMPCertificate(Certificate certificate0) {
    }

    public static CMPCertificate getInstance(Object object0) {
        if(object0 != null && !(object0 instanceof CMPCertificate)) {
            if((object0 instanceof byte[])) {
                try {
                    object0 = ASN1Primitive.fromByteArray(((byte[])object0));
                }
                catch(IOException unused_ex) {
                    throw new IllegalArgumentException("Invalid encoding in CMPCertificate");
                }
            }
            if((object0 instanceof ASN1Sequence)) {
                return new CMPCertificate(Certificate.getInstance(object0));
            }
            if((object0 instanceof ASN1TaggedObject)) {
                return new CMPCertificate(((ASN1TaggedObject)object0).getTagNo(), ((ASN1TaggedObject)object0).getObject());
            }
            throw new IllegalArgumentException("Invalid object: " + object0.getClass().getName());
        }
        return (CMPCertificate)object0;
    }

    public ASN1Object getOtherCert() {
        return this.otherCert;
    }

    public int getOtherCertTag() {
        return this.otherTagValue;
    }

    public AttributeCertificate getX509v2AttrCert() {
        return AttributeCertificate.getInstance(this.otherCert);
    }

    public Certificate getX509v3PKCert() {
    }

    public boolean isX509v3PKCert() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

