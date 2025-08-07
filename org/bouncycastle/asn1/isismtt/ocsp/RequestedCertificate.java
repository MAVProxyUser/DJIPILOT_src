package org.bouncycastle.asn1.isismtt.ocsp;

import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x509.Certificate;

public class RequestedCertificate extends ASN1Object implements ASN1Choice {
    private byte[] attributeCert;
    public static final int attributeCertificate;
    private Certificate cert;
    public static final int certificate;
    private byte[] publicKeyCert;
    public static final int publicKeyCertificate;

    public RequestedCertificate(int v, byte[] arr_b) {
        this(new DERTaggedObject(v, new DEROctetString(arr_b)));
    }

    private RequestedCertificate(ASN1TaggedObject aSN1TaggedObject0) {
        switch(aSN1TaggedObject0.getTagNo()) {
            case 0: {
                this.publicKeyCert = ASN1OctetString.getInstance(aSN1TaggedObject0, true).getOctets();
                return;
            }
            case 1: {
                this.attributeCert = ASN1OctetString.getInstance(aSN1TaggedObject0, true).getOctets();
                return;
            }
            default: {
                throw new IllegalArgumentException("unknown tag number: " + aSN1TaggedObject0.getTagNo());
            }
        }
    }

    public RequestedCertificate(Certificate certificate0) {
        this.cert = certificate0;
    }

    public byte[] getCertificateBytes() {
    }

    public static RequestedCertificate getInstance(Object object0) {
    }

    public static RequestedCertificate getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public int getType() {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

